package y42;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes2.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f429543d;

    /* renamed from: e, reason: collision with root package name */
    public Object f429544e;

    /* renamed from: f, reason: collision with root package name */
    public int f429545f;

    /* renamed from: g, reason: collision with root package name */
    public int f429546g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f429547h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f429548i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f429549m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(List list, i0 i0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f429547h = list;
        this.f429548i = i0Var;
        this.f429549m = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f429547h, this.f429548i, this.f429549m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        i0 i0Var;
        int i16;
        Iterator it;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f429546g;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : this.f429547h) {
                FinderObject finderObject = ((FinderItem) obj2).field_finderObject;
                boolean z16 = false;
                if (finderObject != null && finderObject.getId() == 0) {
                    z16 = true;
                }
                if (z16) {
                    arrayList.add(obj2);
                }
            }
            Iterator it5 = arrayList.iterator();
            i0Var = this.f429548i;
            i16 = this.f429549m;
            it = it5;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f429545f;
            it = (Iterator) this.f429544e;
            i0Var = (i0) this.f429543d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            FinderItem finderItem = (FinderItem) it.next();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            g0 g0Var = new g0(finderItem, i0Var, i16, null);
            this.f429543d = i0Var;
            this.f429544e = it;
            this.f429545f = i16;
            this.f429546g = 1;
            if (kotlinx.coroutines.l.g(f3Var, g0Var, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
