package qz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.h3;
import com.tencent.mm.storage.l3;
import d05.z;
import gl.d2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import lt4.d0;
import oh5.f0;
import ph5.n0;

/* loaded from: classes.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f341196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f341197e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k kVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f341196d = kVar;
        this.f341197e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f341196d, this.f341197e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        g gVar = (g) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k kVar = this.f341196d;
        kVar.f341206f.clear();
        ArrayList arrayList = new ArrayList();
        kVar.f341208h.clear();
        kVar.f341207g.clear();
        List<h3> list = (List) this.f341197e.f292782d;
        if (list != null) {
            for (h3 h3Var : list) {
                kVar.f341206f.add(h3Var.field_labelName);
                arrayList.add(new Integer(h3Var.field_labelID));
                HashMap map = kVar.f341207g;
                String field_labelName = h3Var.field_labelName;
                kotlin.jvm.internal.o.f(field_labelName, "field_labelName");
                map.put(field_labelName, new Integer(h3Var.field_labelID));
                if (h3Var.field_isTemporary) {
                    kVar.f341208h.add(h3Var);
                }
            }
            m2.j("MicroMsg.Label.ContactLabelRecommendUI", "load allContactLabels: " + list.size(), null);
        }
        if (!kVar.f341205e.isEmpty()) {
            ArrayList arrayList2 = kVar.f341205e;
            f fVar = new f(arrayList);
            kotlin.jvm.internal.o.g(arrayList2, "<this>");
            ph5.h0.y(arrayList2, fVar, false);
        }
        l3 l3VarAa = kz2.r.aa();
        if (l3VarAa != null) {
            ArrayList arrayList3 = kVar.f341205e;
            List arrayList4 = new ArrayList();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                d0 d0VarH = d2.f248857n.h(d2.f248859p);
                d0VarH.f300465d = d2.f248858o.k(arrayList3);
                arrayList4 = d0VarH.a().l(l3VarAa.f183596d);
            }
            kVar.f341204d.clear();
            kVar.f341204d.addAll(n0.T(arrayList4));
        }
        kVar.getClass();
        for (Class cls : k.f341203p) {
            AppCompatActivity activity = kVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((c) z.f207384a.a(activity).a(cls)).F3(kVar.f341204d);
        }
        kVar.f341209i.invoke();
        return f0.f319900a;
    }
}
