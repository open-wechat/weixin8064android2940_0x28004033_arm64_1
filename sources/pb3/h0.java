package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f326423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f326424f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(MvvmList mvvmList, d dVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f326422d = mvvmList;
        this.f326423e = dVar;
        this.f326424f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f326422d, this.f326423e, this.f326424f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MvvmList mvvmList = this.f326422d;
        ArrayList arrayList = mvvmList.f143240p;
        d dVar = this.f326423e;
        if (arrayList.contains(dVar)) {
            mvvmList.f143240p.remove(dVar);
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            mvvmList.f143240p.add(dVar);
            MvvmList.l(mvvmList, k.f326433e, false, 2, null);
        } else {
            if (this.f326424f) {
                mvvmList.f143240p.add(dVar);
                MvvmList.l(mvvmList, k.f326432d, false, 2, null);
            }
            m2.j(mvvmList.c(), "submitUpdate not find item: " + dVar.v(), null);
        }
        return oh5.f0.f319900a;
    }
}
