package a92;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.OutputStream;
import kotlin.jvm.internal.o;
import oh5.f0;
import vj0.b;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public final String f1769a;

    /* renamed from: b */
    public OutputStream f1770b;

    /* renamed from: c */
    public boolean f1771c;

    /* renamed from: d */
    public final boolean f1772d;

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "filename"
            kotlin.jvm.internal.o.g(r2, r0)
            r1.<init>()
            r1.f1769a = r2
            md2.j4 r2 = md2.j4.f304079a
            boolean r2 = r2.E()
            if (r2 == 0) goto L2c
            x52.nl r2 = x52.nl.f420402a
            oh5.g r2 = x52.nl.f420522p
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            o32.g r2 = (o32.g) r2
            java.lang.Object r2 = r2.p()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0 = 1
            if (r2 != r0) goto L2c
            goto L2d
        L2c:
            r0 = 0
        L2d:
            r1.f1772d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a92.a.<init>(java.lang.String):void");
    }

    public final void a() {
        if (this.f1771c) {
            return;
        }
        this.f1771c = true;
        try {
            String str = b.f0() + "/A_live_ktv_test/";
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.t(z2VarO.f199953b);
            }
            r6 r6Var = new r6(str, this.f1769a);
            if (r6Var.m()) {
                r6Var.l();
            }
            r6Var.k();
            this.f1770b = w6.I(r6Var);
            m2.j("KTVFileSaver", "createNewFile path: " + r6Var.o(), null);
        } catch (Throwable unused) {
            m2.e("KTVFileSaver", "createNewFile error: " + f0.f319900a, null);
        }
    }

    public final void b(byte[] buffer, int i16) {
        o.g(buffer, "buffer");
        if (this.f1772d) {
            try {
                a();
                OutputStream outputStream = this.f1770b;
                if (outputStream != null) {
                    outputStream.write(buffer, 0, i16);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
