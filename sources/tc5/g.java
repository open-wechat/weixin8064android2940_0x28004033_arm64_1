package tc5;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes8.dex */
public class g extends sc5.j {
    @Override // sc5.j
    public String b(Context context, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            iBinder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[Catch: all -> 0x0099, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0099, blocks: (B:8:0x0032, B:15:0x0051, B:21:0x0087, B:28:0x0095, B:27:0x0092, B:24:0x008d, B:10:0x0042, B:13:0x0049, B:17:0x0055, B:20:0x0060), top: B:48:0x0032, inners: #0, #2 }] */
    @Override // sc5.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public sc5.f d(android.content.Context r12) {
        /*
            r11 = this;
            android.content.ContentResolver r0 = r12.getContentResolver()
            java.lang.String r1 = "pps_oaid_c"
            java.lang.String r1 = android.provider.Settings.Global.getString(r0, r1)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r3 = "00000000-0000-0000-0000-000000000000"
            r4 = 0
            if (r2 != 0) goto Lab
            int r0 = r1.length()
            r2 = 0
            r5 = 24
            if (r0 >= r5) goto L1e
            goto L99
        L1e:
            java.lang.String r0 = r1.substring(r4, r5)
            byte[] r0 = uc5.b.a(r0)
            java.lang.String r1 = r1.substring(r5)
            byte[] r1 = uc5.b.a(r1)
            android.content.ContentResolver r5 = r12.getContentResolver()
            java.lang.String r6 = "content://com.huawei.hwid.pps.apiprovider/oaid_scp/get"
            android.net.Uri r6 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L99
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L99
            if (r5 == 0) goto L96
            boolean r6 = r5.moveToNext()     // Catch: java.lang.Throwable -> L8c
            if (r6 != 0) goto L49
            goto L96
        L49:
            java.lang.String r6 = "op_wk"
            int r6 = r5.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L8c
            if (r6 >= 0) goto L55
        L51:
            r5.close()     // Catch: java.lang.Throwable -> L99
            goto L99
        L55:
            java.lang.String r6 = r5.getString(r6)     // Catch: java.lang.Throwable -> L8c
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L8c
            if (r7 == 0) goto L60
            goto L51
        L60:
            byte[] r6 = uc5.b.a(r6)     // Catch: java.lang.Throwable -> L8c
            javax.crypto.spec.SecretKeySpec r7 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L8c
            java.lang.String r8 = "AES"
            r7.<init>(r6, r8)     // Catch: java.lang.Throwable -> L8c
            javax.crypto.spec.GCMParameterSpec r6 = new javax.crypto.spec.GCMParameterSpec     // Catch: java.lang.Throwable -> L8c
            r8 = 128(0x80, float:1.8E-43)
            r6.<init>(r8, r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Throwable -> L8c
            r8 = 2
            r0.init(r8, r7, r6)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Throwable -> L8c
            byte[] r0 = r0.doFinal(r1)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = "UTF-8"
            r6.<init>(r0, r1)     // Catch: java.lang.Throwable -> L8c
            r5.close()     // Catch: java.lang.Throwable -> L99
            r2 = r6
            goto L99
        L8c:
            r0 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L91
            goto L95
        L91:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch: java.lang.Throwable -> L99
        L95:
            throw r0     // Catch: java.lang.Throwable -> L99
        L96:
            if (r5 == 0) goto L99
            goto L51
        L99:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto Lc3
            boolean r0 = r3.equals(r2)
            if (r0 != 0) goto Lc3
            sc5.f r12 = new sc5.f
            r12.<init>(r2, r4)
            return r12
        Lab:
            java.lang.String r1 = "pps_oaid"
            java.lang.String r0 = android.provider.Settings.Global.getString(r0, r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lc3
            boolean r1 = r3.equals(r0)
            if (r1 != 0) goto Lc3
            sc5.f r12 = new sc5.f
            r12.<init>(r0, r4)
            return r12
        Lc3:
            sc5.f r12 = super.d(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: tc5.g.d(android.content.Context):sc5.f");
    }

    @Override // sc5.j
    public Intent e() {
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        return intent;
    }
}
