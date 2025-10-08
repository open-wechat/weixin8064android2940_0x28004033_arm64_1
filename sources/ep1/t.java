package ep1;

import android.graphics.Bitmap;
import java.io.IOException;

/* loaded from: classes9.dex */
public class t implements yy0.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f222839a;

    /* renamed from: b, reason: collision with root package name */
    public final yy0.n0 f222840b = new s(this);

    public t(String str) {
        this.f222839a = str;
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
        return this.f222840b;
    }

    @Override // yy0.o0
    public String d() {
        return this.f222839a;
    }

    @Override // yy0.o0
    public String e() {
        return this.f222839a;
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
        return this.f222839a;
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
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletGetPicStrategy", e16, "", new Object[0]);
            }
        }
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        return uf4.b.a(this.f222839a);
    }
}
