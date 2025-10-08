package pu4;

import java.io.ByteArrayOutputStream;

/* loaded from: classes10.dex */
public final class d implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ e f330796d;

    public d(e eVar) {
        this.f330796d = eVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r6, int r7, dm.f r8, dm.g r9, boolean r10) throws org.json.JSONException {
        /*
            r5 = this;
            pu4.e r10 = r5.f330796d
            java.lang.String r0 = r10.f330797h
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "callback: "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = ", "
            r1.append(r6)
            r1.append(r7)
            java.lang.String r2 = "; progress "
            r1.append(r2)
            r2 = 0
            if (r8 == 0) goto L25
            long r3 = r8.field_toltalLength
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            goto L26
        L25:
            r3 = r2
        L26:
            r1.append(r3)
            r1.append(r6)
            if (r8 == 0) goto L35
            long r3 = r8.field_finishedLength
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            goto L36
        L35:
            r6 = r2
        L36:
            r1.append(r6)
            java.lang.String r6 = "; result "
            r1.append(r6)
            if (r9 == 0) goto L47
            int r6 = r9.field_retCode
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L48
        L47:
            r6 = r2
        L48:
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r2)
            r6 = 0
            if (r7 == 0) goto L59
            r10.e(r6)
            goto L9a
        L59:
            if (r9 == 0) goto L9a
            int r7 = r9.field_retCode
            if (r7 != 0) goto L97
            java.lang.String r7 = r10.f330803q
            com.tencent.mm.vfs.w6.v(r7)
            java.lang.String r8 = r10.f330804r
            int r9 = com.tencent.mm.vfs.w6.R(r8, r7)
            r0 = 1
            if (r9 != 0) goto L8a
            com.tencent.mm.vfs.w6.h(r8)
            ou4.j r8 = new ou4.j
            r8.<init>()
            java.lang.String r9 = "<set-?>"
            kotlin.jvm.internal.o.g(r7, r9)
            r8.f322570c = r7
            com.tencent.mm.sticker.loader.StickerLoadInfo r1 = r10.f330818f
            java.lang.String r1 = r1.f183206e
            kotlin.jvm.internal.o.g(r1, r9)
            r8.f322568a = r1
            r8.c(r7)
            r7 = r0
            goto L91
        L8a:
            com.tencent.mm.vfs.w6.h(r8)
            com.tencent.mm.vfs.w6.f(r7)
            r7 = r6
        L91:
            if (r7 == 0) goto L97
            r10.e(r0)
            goto L9a
        L97:
            r10.e(r6)
        L9a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: pu4.d.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
