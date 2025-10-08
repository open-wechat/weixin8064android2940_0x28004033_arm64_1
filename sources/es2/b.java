package es2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class b implements w {

    /* renamed from: d, reason: collision with root package name */
    public boolean f223646d;

    public b() {
        m2.j("MicroMsg.FTS.BaseFTS5SearchLogic", "Create %s", getName());
    }

    @Override // es2.w
    public void a() {
    }

    @Override // es2.w
    public void c(String str, String str2) {
    }

    @Override // es2.w
    public void d(String str, fs2.w wVar, int i16, HashMap map) {
    }

    @Override // es2.w
    public void e(String str) {
    }

    public synchronized void f() {
        m2.j("MicroMsg.FTS.BaseFTS5SearchLogic", "OnCreate %s | isCreated =%b", getName(), Boolean.valueOf(this.f223646d));
        if (!this.f223646d && h()) {
            m2.j("MicroMsg.FTS.BaseFTS5SearchLogic", "SetCreated", null);
            this.f223646d = true;
        }
    }

    public void g() {
        m2.j("MicroMsg.FTS.BaseFTS5SearchLogic", "OnDestroy %s | isCreated %b", getName(), Boolean.valueOf(this.f223646d));
        if (this.f223646d && i()) {
            m2.j("MicroMsg.FTS.BaseFTS5SearchLogic", "SetDestroyed", null);
            this.f223646d = false;
        }
    }

    public abstract boolean h();

    public abstract boolean i();
}
