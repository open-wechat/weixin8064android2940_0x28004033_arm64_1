package xh;

import android.content.Context;
import vi.j;
import yh.d0;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f423594a;

    public a(Context context) {
        this.f423594a = context;
    }

    @Override // xh.c
    public void a(b bVar) {
        j.c("Matrix.DefaultPluginListener", "%s plugin is stopped", bVar.b());
    }

    @Override // xh.c
    public void b(b bVar) {
        j.c("Matrix.DefaultPluginListener", "%s plugin is started", bVar.b());
    }

    @Override // xh.c
    public void c(b bVar) {
        j.c("Matrix.DefaultPluginListener", "%s plugin is inited", bVar.b());
    }

    @Override // xh.c
    public void d(d0 d0Var) {
        Object[] objArr = new Object[1];
        Object obj = d0Var;
        if (d0Var == null) {
            obj = "";
        }
        objArr[0] = obj;
        j.c("Matrix.DefaultPluginListener", "report issue content: %s", objArr);
    }
}
