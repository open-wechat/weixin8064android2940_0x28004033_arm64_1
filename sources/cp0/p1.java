package cp0;

import android.view.View;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;
import rq0.pb;

/* loaded from: classes6.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f204970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f204971f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ip0.g gVar, i1 i1Var, ClipSegment clipSegment) {
        super(1);
        this.f204969d = gVar;
        this.f204970e = i1Var;
        this.f204971f = clipSegment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        ip0.g gVar = this.f204969d;
        boolean userActed$plugin_mj_template_release = gVar.getUserActed$plugin_mj_template_release();
        i1 i1Var = this.f204970e;
        if (userActed$plugin_mj_template_release) {
            pb pbVarL3 = i1Var.L3();
            kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
            String string = gVar.getContext().getString(R.string.f48334lm2);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            pbVarL3.l4(string, null);
        }
        gVar.D = false;
        rq0.p5 p5VarE3 = i1Var.E3();
        ClipSegment clipSegment = this.f204971f;
        p5VarE3.S3(clipSegment.p1(), clipSegment.r1(), clipSegment.t1(), clipSegment.w1(), clipSegment.y1(), clipSegment.u1());
        return Boolean.TRUE;
    }
}
