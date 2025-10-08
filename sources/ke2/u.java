package ke2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.widget.bv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.oq1;

/* loaded from: classes9.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ oq1 f288921d;

    /* renamed from: e */
    public final /* synthetic */ x f288922e;

    /* renamed from: f */
    public final /* synthetic */ TextView f288923f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(oq1 oq1Var, x xVar, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f288921d = oq1Var;
        this.f288922e = xVar;
        this.f288923f = textView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f288921d, this.f288922e, this.f288923f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        RecyclerView recyclerView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oq1 oq1Var = this.f288921d;
        List list = oq1Var != null ? oq1Var.f406730d : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        x xVar = this.f288922e;
        xVar.f288937p.F(list, (oq1Var == null || oq1Var.f406732f == 0) ? false : true, this.f288923f.getText().toString());
        bv bvVar = xVar.f288940s;
        if (bvVar != null && (recyclerView = bvVar.f111369e) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$4$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/widget/requestsong/FinderLiveRequestSongSearchWidget$initSearchView$4$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "scrollToPosition", "(I)V");
        }
        bv bvVar2 = xVar.f288940s;
        if (bvVar2 != null) {
            bvVar2.d();
        }
        x.a(xVar, list);
        return oh5.f0.f319900a;
    }
}
