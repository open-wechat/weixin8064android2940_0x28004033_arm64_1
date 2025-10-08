package b45;

import java.util.Map;

/* loaded from: classes7.dex */
public class h5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f12122d;

    /* renamed from: e */
    public final /* synthetic */ i5 f12123e;

    public h5(i5 i5Var, Map map) {
        this.f12123e = i5Var;
        this.f12122d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        t5 t5Var = this.f12123e.f12138e;
        if (t5Var != null) {
            ((w4$$a) t5Var).a(this.f12122d);
        }
    }
}
