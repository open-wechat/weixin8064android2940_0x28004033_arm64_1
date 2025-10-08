package es0;

import com.tencent.maas.model.MJMusicInfo;
import j1.d5;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f223375d;

    /* renamed from: e */
    public final /* synthetic */ a1.f1 f223376e;

    /* renamed from: f */
    public final /* synthetic */ d5 f223377f;

    /* renamed from: g */
    public final /* synthetic */ d5 f223378g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(a1.f1 f1Var, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f223376e = f1Var;
        this.f223377f = d5Var;
        this.f223378g = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f223376e, this.f223377f, this.f223378g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223375d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d5 d5Var = this.f223377f;
            Iterator it = z0.h(d5Var).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((MJMusicInfo) next).getMusicID(), (String) this.f223378g.getValue())) {
                    break;
                }
            }
            MJMusicInfo mJMusicInfo = (MJMusicInfo) next;
            int iIndexOf = mJMusicInfo != null ? ((List) d5Var.getValue()).indexOf(mJMusicInfo) : 0;
            a1.f1 f1Var = this.f223376e;
            this.f223375d = 1;
            if (a1.f1.g(f1Var, iIndexOf, 0, this, 2, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
