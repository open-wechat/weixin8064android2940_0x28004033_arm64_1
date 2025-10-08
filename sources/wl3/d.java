package wl3;

import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.l2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes9.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f393462d;

    /* renamed from: e, reason: collision with root package name */
    public Object f393463e;

    /* renamed from: f, reason: collision with root package name */
    public int f393464f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f393465g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f393466h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f393465g = jVar;
        this.f393466h = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f393465g, this.f393466h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        j jVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393464f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j jVar2 = this.f393465g;
            int i17 = jVar2.f393477g;
            jVar2.getClass();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.f393466h;
            int size = arrayList2.size();
            int i18 = size / i17;
            if (i18 >= 0) {
                int i19 = 0;
                while (true) {
                    int i26 = i19 * i17;
                    int i27 = i19 + 1;
                    int i28 = i27 * i17;
                    if (i28 >= size) {
                        i28 = size;
                    }
                    arrayList.add(arrayList2.subList(i26, i28));
                    if (i19 == i18) {
                        break;
                    }
                    i19 = i27;
                }
            }
            it = arrayList.iterator();
            jVar = jVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f393463e;
            jVar = (j) this.f393462d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            List ringtone = (List) it.next();
            yl3.h hVar = jVar.f393474d;
            hVar.getClass();
            o.g(ringtone, "ringtone");
            l2 l2Var = new l2(new yl3.g(ringtone, hVar, null));
            c cVar = new c(jVar);
            this.f393462d = jVar;
            this.f393463e = it;
            this.f393464f = 1;
            if (l2Var.a(cVar, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
