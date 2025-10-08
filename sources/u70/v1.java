package u70;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.base.FlowLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.i95;

/* loaded from: classes.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f370661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f370663g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f370664h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f370665i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370666m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(FlowLayout flowLayout, List list, k2 k2Var, kotlin.jvm.internal.c0 c0Var, di5.a aVar, String str, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f370660d = flowLayout;
        this.f370661e = list;
        this.f370662f = k2Var;
        this.f370663g = c0Var;
        this.f370664h = aVar;
        this.f370665i = str;
        this.f370666m = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f370660d, this.f370661e, this.f370662f, this.f370663g, this.f370664h, this.f370665i, this.f370666m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v1 v1Var = (v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        di5.a aVar;
        uh5.a aVar2 = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FlowLayout flowLayout = this.f370660d;
        Context context = flowLayout.getContext();
        Iterator it = this.f370661e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c0Var = this.f370663g;
            if (!zHasNext) {
                break;
            }
            i95 i95Var = (i95) it.next();
            String string = i95Var.getString(0);
            if (string != null) {
                kotlin.jvm.internal.o.d(context);
                k2 k2Var = this.f370662f;
                View viewC3 = k2.C3(k2Var, context, string);
                if (viewC3 != null) {
                    viewC3.setOnClickListener(new u1(k2Var, i95Var, this.f370666m));
                    c0Var.f292771d = true;
                    flowLayout.addView(viewC3);
                    k2.B3(k2Var, i95Var, viewC3, 1, this.f370665i);
                }
            }
        }
        if (flowLayout.getChildCount() > 0) {
            flowLayout.setVisibility(0);
        } else {
            flowLayout.setVisibility(8);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "initRecommendRemark() hasResult = " + c0Var.f292771d, null);
        if (!c0Var.f292771d && (aVar = this.f370664h) != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
