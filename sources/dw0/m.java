package dw0;

import com.tencent.mm.storage.i8;
import nt0.f8;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f216676d;

    public m(l lVar, i8 i8Var) {
        this.f216676d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f8 f8Var = l.f216660t;
        if (f8Var != null) {
            f8Var.a(this.f216676d);
        }
    }
}
