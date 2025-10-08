package kb3;

import com.tencent.mm.plugin.mv.ui.widget.RangeSliderView;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f288218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cc4.a f288219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f288220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, cc4.a aVar, o oVar) {
        super(1);
        this.f288218d = nVar;
        this.f288219e = aVar;
        this.f288220f = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        RangeSliderView rangeSliderView = this.f288218d.f288233e;
        rangeSliderView.setProgress(rangeSliderView.getStart() + ((int) ((jLongValue - this.f288219e.f22836j) * this.f288220f.f288237e.getWidthPerMills())));
        return oh5.f0.f319900a;
    }
}
