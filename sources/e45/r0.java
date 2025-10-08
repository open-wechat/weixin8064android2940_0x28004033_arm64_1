package e45;

import android.graphics.BitmapFactory;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sendtowework.LinkData;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.dc;

/* loaded from: classes7.dex */
public final class r0 extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new oz4.a();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        qn4.c cVarK = ((oz4.a) O3()).k();
        return (cVarK == null || (xml = cVarK.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        oh5.f0 f0Var;
        String string;
        String string2;
        String string3;
        bn4.b bVarM;
        String string4;
        bn4.b bVarM2;
        bn4.b bVarM3;
        bn4.b bVarM4;
        bn4.b bVarM5;
        kotlin.jvm.internal.o.g(action, "action");
        qn4.c cVarK = ((oz4.a) O3()).k();
        boolean z16 = false;
        if (cVarK != null && (bVarM5 = cVarK.m()) != null && bVarM5.getInteger(bVarM5.f437858d + 6) == 5) {
            z16 = true;
        }
        if (z16) {
            i8 i8VarQ3 = Q3();
            int i16 = action.f428831b;
            if (i8VarQ3 != null) {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((d1) d05.z.f207384a.a(activity).a(d1.class)).I3(Q3(), dc.d(i16));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                qn4.c cVarK2 = ((oz4.a) O3()).k();
                String str = "";
                if (cVarK2 == null || (bVarM4 = cVarK2.m()) == null || (string = bVarM4.getString(bVarM4.f437858d + 9)) == null) {
                    string = "";
                }
                qn4.c cVarK3 = ((oz4.a) O3()).k();
                if (cVarK3 == null || (bVarM3 = cVarK3.m()) == null || (string2 = bVarM3.getString(bVarM3.f437858d + 2)) == null) {
                    string2 = "";
                }
                qn4.c cVarK4 = ((oz4.a) O3()).k();
                if (cVarK4 == null || (bVarM2 = cVarK4.m()) == null || (string3 = bVarM2.getString(bVarM2.f437858d + 3)) == null) {
                    string3 = "";
                }
                qn4.c cVarK5 = ((oz4.a) O3()).k();
                if (cVarK5 != null && (bVarM = cVarK5.m()) != null && (string4 = bVarM.getString(bVarM.f17155e + 14)) != null) {
                    str = string4;
                }
                dc.o(getContext(), new LinkData(string, string2, string3, str), dc.d(i16));
            }
        } else {
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.g(activity2, "activity");
            ((d1) d05.z.f207384a.a(activity2).a(d1.class)).L3(action);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    @Override // i10.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3(java.lang.String r15) throws java.lang.Throwable {
        /*
            r14 = this;
            java.lang.String r0 = "toUser"
            kotlin.jvm.internal.o.g(r15, r0)
            rn0.q r0 = r14.N3()
            if (r0 == 0) goto Ldc
            rn0.q r1 = rn0.q.i(r0)
            r2 = 3
            r1.f347471r = r2
            android.content.Intent r2 = r14.getIntent()
            java.lang.String r3 = "reportSessionId"
            java.lang.String r7 = r2.getStringExtra(r3)
            com.tencent.mm.storage.i8 r2 = r14.Q3()
            java.lang.String r3 = ""
            r4 = 0
            r5 = 0
            if (r2 == 0) goto L9a
            com.tencent.mm.storage.i8 r2 = r14.Q3()
            if (r2 == 0) goto L32
            java.lang.String r2 = r2.I0()
            goto L33
        L32:
            r2 = r5
        L33:
            if (r2 == 0) goto L9a
            com.tencent.mm.storage.i8 r2 = r14.Q3()
            if (r2 == 0) goto L40
            java.lang.String r2 = r2.I0()
            goto L41
        L40:
            r2 = r5
        L41:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            if (r2 != 0) goto L9a
            java.lang.Class<p53.t0> r2 = p53.t0.class
            bv4.m r2 = bv4.n0.c(r2)
            java.lang.String r6 = "getService(...)"
            kotlin.jvm.internal.o.f(r2, r6)
            r8 = r2
            p53.t0 r8 = (p53.t0) r8
            com.tencent.mm.storage.i8 r9 = r14.Q3()
            com.tencent.mm.storage.i8 r2 = r14.Q3()
            if (r2 == 0) goto L65
            java.lang.String r2 = r2.I0()
            r10 = r2
            goto L66
        L65:
            r10 = r5
        L66:
            r11 = 0
            r12 = 4
            r13 = 0
            java.lang.String r2 = p53.t0.P7(r8, r9, r10, r11, r12, r13)
            r6 = -1
            byte[] r2 = com.tencent.mm.vfs.w6.O(r2, r4, r6)     // Catch: java.lang.Exception -> L7c
            boolean r6 = r14.W3(r2)     // Catch: java.lang.Exception -> L7a
            if (r6 != 0) goto L98
            goto Ldc
        L7a:
            r6 = move-exception
            goto L7e
        L7c:
            r6 = move-exception
            r2 = r5
        L7e:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "processAppMessageTransfer send to user: "
            r8.<init>(r9)
            r8.append(r15)
            java.lang.String r9 = ", exception"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            java.lang.Object[] r9 = new java.lang.Object[r4]
            java.lang.String r10 = "MicroMsg.ForwardLinkUIC"
            com.tencent.mm.sdk.platformtools.m2.n(r10, r6, r8, r9)
        L98:
            r6 = r2
            goto L9b
        L9a:
            r6 = r5
        L9b:
            java.lang.String r2 = r0.f347415d
            java.lang.String r0 = r0.G
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            com.tencent.mm.storage.i8 r10 = r14.Q3()
            if (r10 == 0) goto Lab
            java.lang.String r5 = r10.G
        Lab:
            if (r5 != 0) goto Lae
            goto Laf
        Lae:
            r3 = r5
        Laf:
            java.lang.String r10 = nt0.s9.u(r3)
            cn.a r3 = r14.O3()
            oz4.a r3 = (oz4.a) r3
            int r5 = r3.f25376d
            int r5 = r5 + r4
            long r3 = r3.getLong(r5)
            cn.a r5 = r14.O3()
            oz4.a r5 = (oz4.a) r5
            int r11 = r5.f25376d
            int r11 = r11 + 1
            java.lang.String r5 = r5.getString(r11)
            g73.a r11 = new g73.a
            r11.<init>(r3, r5)
            r3 = r0
            r4 = r15
            r5 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            com.tencent.mm.pluginsdk.model.app.t0.K(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e45.r0.V3(java.lang.String):void");
    }

    public final boolean W3(byte[] bArr) {
        m2.j("MicroMsg.ForwardLinkUIC", "isImage called, data[0-4]:[%d,%d,%d,%d,%d]", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
        return options.outWidth >= 0 && options.outHeight >= 0;
    }
}
