package xf4;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes10.dex */
public class c1 implements yy0.o0 {

    /* renamed from: a */
    public final String f423027a;

    /* renamed from: b */
    public final yy0.n0 f423028b = new b1(this);

    public c1(String str) {
        this.f423027a = str;
    }

    @Override // yy0.o0
    public boolean a() {
        return true;
    }

    @Override // yy0.o0
    public void b(yy0.m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public yy0.n0 c() {
        return this.f423028b;
    }

    @Override // yy0.o0
    public String d() {
        return this.f423027a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f423027a;
    }

    @Override // yy0.o0
    public Bitmap f() {
        return null;
    }

    @Override // yy0.o0
    public void g() {
    }

    @Override // yy0.o0
    public String h() {
        return this.f423027a;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, yy0.m0 m0Var, String str) {
        if (yy0.m0.NET == m0Var) {
            if (bitmap != null && bitmap.getNinePatchChunk() != null) {
                w6.c(str, l());
                return bitmap;
            }
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException unused) {
                try {
                    w6.v(uf4.b.f372634a);
                    m2.s("MicroMsg.WalletGetPicStrategy", " retry saving bitmap", null);
                    com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
                } catch (IOException e16) {
                    m2.n("MicroMsg.WalletGetPicStrategy", e16, "", new Object[0]);
                    m2.s("MicroMsg.WalletGetPicStrategy", "save bitmap fail", null);
                }
            }
        }
        m0Var.toString();
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return uf4.b.a(this.f423027a);
    }
}
