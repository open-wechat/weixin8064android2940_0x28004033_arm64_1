package h13;

import com.tencent.mm.R;
import tw4.e1;
import wq4.bn5;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f258058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bn5 f258059e;

    public f(j jVar, bn5 bn5Var) {
        this.f258058d = jVar;
        this.f258059e = bn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.f258058d;
        e1.x(jVar.getContext(), this.f258059e.f395760e, "", jVar.getContext().getString(R.string.ba6), null);
    }
}
