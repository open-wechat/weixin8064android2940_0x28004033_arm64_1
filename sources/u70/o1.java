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
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370555d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f370556e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370557f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f370558g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370559h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f370560i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(FlowLayout flowLayout, List list, k2 k2Var, boolean z16, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370555d = flowLayout;
        this.f370556e = list;
        this.f370557f = k2Var;
        this.f370558g = z16;
        this.f370559h = str;
        this.f370560i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f370555d, this.f370556e, this.f370557f, this.f370558g, this.f370559h, this.f370560i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o1 o1Var = (o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FlowLayout flowLayout = this.f370555d;
        Context context = flowLayout.getContext();
        Iterator it = this.f370556e.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z16 = this.f370558g;
            if (!zHasNext) {
                break;
            }
            i95 i95Var = (i95) it.next();
            String string = i95Var.getString(1);
            if (string != null && (true ^ wk5.n0.K(string))) {
                kotlin.jvm.internal.o.d(context);
                View viewC3 = k2.C3(this.f370557f, context, string);
                if (viewC3 != null) {
                    k2 k2Var = this.f370557f;
                    viewC3.setOnClickListener(new n1(this.f370560i, string, k2Var, i95Var, viewC3));
                    flowLayout.addView(viewC3);
                    k2.B3(k2Var, i95Var, viewC3, 2, this.f370559h);
                }
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecommendRemarkUIC", "initRecommendRemark phone:" + string + " phonenotshow for reachPhoneLimit:" + z16, null);
                }
            }
        }
        if (flowLayout.getChildCount() <= 0 || z16) {
            flowLayout.setVisibility(8);
        } else {
            flowLayout.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
