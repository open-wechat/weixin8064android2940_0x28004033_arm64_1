package nc2;

import ah0.v;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import wq4.ea1;

/* loaded from: classes.dex */
public final class e implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ f f309892a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f309893b;

    public e(f fVar, Runnable runnable) {
        this.f309892a = fVar;
        this.f309893b = runnable;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        f0 f0Var = f0.f319900a;
        f fVar2 = this.f309892a;
        if (i16 != 0 || fVar.f66521b != 0) {
            fVar2.f309896c.postValue(new g(fVar.f66521b, 1, null, null, null, fVar.f66522c, 28, null));
            return f0Var;
        }
        LinkedList list = ((ea1) fVar.f66523d).getList(1);
        o.f(list, "getPromote_info_list(...)");
        fVar2.f309897d = list;
        fVar2.f309896c.postValue(new g(fVar.f66521b, 1, new LinkedList(fVar2.f309897d), null, (ea1) fVar.f66523d, null, 32, null));
        Runnable runnable = this.f309893b;
        if (runnable == null) {
            return null;
        }
        v.W(runnable);
        return f0Var;
    }
}
