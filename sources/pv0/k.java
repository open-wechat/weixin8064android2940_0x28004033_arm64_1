package pv0;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import ph5.c0;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f331076d;

    /* renamed from: e, reason: collision with root package name */
    public Object f331077e;

    /* renamed from: f, reason: collision with root package name */
    public int f331078f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f331079g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f331079g = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f331079g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        Iterator it;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f331078f;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            i16 = 0;
            it = this.f331079g.iterator();
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f331076d;
            it = (Iterator) this.f331077e;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            l lVar = n.f331080a;
            this.f331077e = it;
            this.f331076d = i18;
            this.f331078f = 1;
            if (l.a(lVar, (String) next, i16, this) == aVar) {
                return aVar;
            }
            i16 = i18;
        }
        return f0.f319900a;
    }
}
