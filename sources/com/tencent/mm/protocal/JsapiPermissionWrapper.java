package com.tencent.mm.protocal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import tq4.ag;

/* loaded from: classes6.dex */
public class JsapiPermissionWrapper implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f181715d;

    /* renamed from: e, reason: collision with root package name */
    public int f181716e;

    /* renamed from: f, reason: collision with root package name */
    public Set f181717f;

    /* renamed from: g, reason: collision with root package name */
    public Set f181718g;

    /* renamed from: h, reason: collision with root package name */
    public static final JsapiPermissionWrapper f181713h = new JsapiPermissionWrapper(1);

    /* renamed from: i, reason: collision with root package name */
    public static final JsapiPermissionWrapper f181714i = new JsapiPermissionWrapper(2);
    public static final Parcelable.Creator<JsapiPermissionWrapper> CREATOR = new ag();

    public JsapiPermissionWrapper() {
        this.f181716e = 0;
        this.f181715d = null;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsapiPermissionWrapper clone() throws Throwable {
        Parcel parcelObtain;
        try {
            parcelObtain = Parcel.obtain();
        } catch (Throwable th6) {
            th = th6;
            parcelObtain = null;
        }
        try {
            parcelObtain.writeParcelable(this, 0);
            parcelObtain.setDataPosition(0);
            JsapiPermissionWrapper jsapiPermissionWrapper = (JsapiPermissionWrapper) parcelObtain.readParcelable(JsapiPermissionWrapper.class.getClassLoader());
            parcelObtain.recycle();
            return jsapiPermissionWrapper;
        } catch (Throwable th7) {
            th = th7;
            parcelObtain.recycle();
            throw th;
        }
    }

    public void b(Bundle bundle) {
        this.f181715d = bundle.getByteArray("jsapi_perm_wrapper_bytes");
        this.f181716e = bundle.getInt("jsapi_perm_wrapper_hardcodePermission");
        g(bundle.getIntArray("jsapi_perm_wrapper_blacklist"));
        i(bundle.getIntArray("jsapi_perm_wrapper_whitelist"));
    }

    public int[] c() {
        Set set = this.f181717f;
        if (set == null) {
            return new int[0];
        }
        int[] iArr = new int[((HashSet) set).size()];
        Iterator it = ((HashSet) this.f181717f).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int i17 = i16 + 1;
            iArr[i16] = num == null ? 0 : num.intValue();
            i16 = i17;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d(int r10) {
        /*
            r9 = this;
            java.util.Set r0 = r9.f181718g
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L14
            r0 = r2
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L18
            return r2
        L18:
            java.util.Set r0 = r9.f181717f
            if (r0 == 0) goto L2a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L2a
            r0 = r2
            goto L2b
        L2a:
            r0 = r1
        L2b:
            if (r0 == 0) goto L2e
            return r1
        L2e:
            int r0 = r9.f181716e
            java.lang.String r3 = "on reserved bytes control : %d"
            r4 = 75
            java.lang.String r5 = "MicroMsg.JsapiPermissionWrapper"
            r6 = 34
            if (r0 != r2) goto L4d
            if (r10 == r6) goto L41
            if (r10 != r4) goto L40
            goto L41
        L40:
            return r2
        L41:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r10)
            return r1
        L4d:
            r7 = 2
            r8 = -3
            if (r0 != r7) goto L55
            if (r10 != r8) goto L54
            return r2
        L54:
            return r1
        L55:
            r7 = 3
            if (r0 != r7) goto L6e
            if (r10 == r6) goto L62
            if (r10 == r4) goto L62
            r0 = 23
            if (r10 != r0) goto L61
            goto L62
        L61:
            return r2
        L62:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r10)
            return r1
        L6e:
            r3 = 4
            if (r0 != r3) goto L85
            if (r10 == r6) goto L77
            if (r10 != r4) goto L76
            goto L77
        L76:
            return r2
        L77:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "hy: on reserved bytes control : %d"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r10)
            return r1
        L85:
            r0 = -2
            if (r10 == r0) goto L99
            if (r10 != r8) goto L8b
            goto L99
        L8b:
            byte[] r0 = r9.f181715d
            if (r0 == 0) goto L98
            if (r10 < 0) goto L98
            int r2 = r0.length
            if (r10 < r2) goto L95
            goto L98
        L95:
            r10 = r0[r10]
            return r10
        L98:
            return r1
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.protocal.JsapiPermissionWrapper.d(int):int");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int[] e() {
        Set set = this.f181718g;
        if (set == null) {
            return new int[0];
        }
        int[] iArr = new int[((HashSet) set).size()];
        Iterator it = ((HashSet) this.f181718g).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            int i17 = i16 + 1;
            iArr[i16] = num == null ? 0 : num.intValue();
            i16 = i17;
        }
        return iArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JsapiPermissionWrapper)) {
            return false;
        }
        JsapiPermissionWrapper jsapiPermissionWrapper = (JsapiPermissionWrapper) obj;
        byte[] bArr = this.f181715d;
        byte[] bArr2 = jsapiPermissionWrapper.f181715d;
        if (bArr == bArr2) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        int i16 = 0;
        while (true) {
            byte[] bArr3 = this.f181715d;
            if (i16 >= bArr3.length) {
                return true;
            }
            if (bArr3[i16] != jsapiPermissionWrapper.f181715d[i16]) {
                return false;
            }
            i16++;
        }
    }

    public boolean f(int i16) {
        return d(i16) == 1;
    }

    public void g(int[] iArr) {
        Set set = this.f181717f;
        if (set == null) {
            this.f181717f = new HashSet();
        } else {
            set.clear();
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        for (int i16 : iArr) {
            this.f181717f.add(Integer.valueOf(i16));
        }
    }

    public synchronized void h(int i16, byte b16) {
        byte[] bArr = this.f181715d;
        if (bArr != null && i16 >= 0) {
            if (i16 >= bArr.length) {
                m2.s("MicroMsg.JsapiPermissionWrapper", "setPermission append pos out of range, %s, %s", Integer.valueOf(i16), Integer.valueOf(this.f181715d.length));
                byte[] bArr2 = new byte[i16 + 1];
                Arrays.fill(bArr2, (byte) 2);
                byte[] bArr3 = this.f181715d;
                System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                this.f181715d = bArr2;
            }
            this.f181715d[i16] = b16;
            return;
        }
        m2.e("MicroMsg.JsapiPermissionWrapper", "setPermission pos out of range, %s", Integer.valueOf(i16));
    }

    public void i(int[] iArr) {
        Set set = this.f181718g;
        if (set == null) {
            this.f181718g = new HashSet();
        } else {
            set.clear();
        }
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        for (int i16 : iArr) {
            this.f181718g.add(Integer.valueOf(i16));
        }
    }

    public String toString() {
        if (this.f181715d == null) {
            return "null";
        }
        System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder(180);
        for (byte b16 : this.f181715d) {
            sb6.append((int) b16);
        }
        String string = sb6.toString();
        System.currentTimeMillis();
        return string;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByteArray(this.f181715d);
        parcel.writeInt(this.f181716e);
        parcel.writeIntArray(c());
        parcel.writeIntArray(e());
    }

    public JsapiPermissionWrapper(byte[] bArr) {
        this.f181715d = null;
        this.f181716e = 0;
        if (bArr == null) {
            this.f181715d = null;
        } else {
            this.f181715d = bArr;
        }
    }

    public JsapiPermissionWrapper(int i16) {
        this.f181716e = i16;
        this.f181715d = new byte[0];
    }

    public JsapiPermissionWrapper(Parcel parcel, ag agVar) {
        this.f181715d = null;
        this.f181716e = 0;
        this.f181715d = parcel.createByteArray();
        this.f181716e = parcel.readInt();
        g(parcel.createIntArray());
        i(parcel.createIntArray());
    }
}
