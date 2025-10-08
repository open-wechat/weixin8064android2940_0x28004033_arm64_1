package pg3;

import android.graphics.Bitmap;
import bu0.b1;
import bu0.e2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.IOException;
import nt0.n8;
import yy0.m0;
import yy0.n0;
import yy0.o0;

/* loaded from: classes9.dex */
public class i implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f327112a;

    public i(j jVar) {
        this.f327112a = jVar;
    }

    @Override // yy0.o0
    public boolean a() {
        return false;
    }

    @Override // yy0.o0
    public void b(m0 m0Var, String str) {
    }

    @Override // yy0.o0
    public n0 c() {
        return null;
    }

    @Override // yy0.o0
    public String d() {
        return this.f327112a.f327113d;
    }

    @Override // yy0.o0
    public String e() {
        return this.f327112a.f327113d;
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
        return this.f327112a.f327113d;
    }

    @Override // yy0.o0
    public boolean i() {
        return false;
    }

    @Override // yy0.o0
    public void j(String str, boolean z16) {
    }

    @Override // yy0.o0
    public Bitmap k(Bitmap bitmap, m0 m0Var, String str) {
        if (m0.NET == m0Var) {
            try {
                x.z0(bitmap, 100, Bitmap.CompressFormat.PNG, l(), false);
            } catch (IOException e16) {
                m2.n("MicroMsg.UrlDrawable", e16, "", new Object[0]);
                m2.s("MicroMsg.UrlDrawable", "save bitmap fail", null);
            }
        }
        m0Var.toString();
        return bitmap;
    }

    @Override // yy0.o0
    public String l() {
        StringBuilder sb6 = new StringBuilder();
        n8.b().getClass();
        sb6.append(((b1) ((e2) bv4.n0.c(e2.class))).aa());
        sb6.append(z2.a(this.f327112a.f327113d));
        return sb6.toString();
    }
}
