package nw3;

import com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCoverDefaultView f314879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(SnsCoverDefaultView snsCoverDefaultView) {
        super(0);
        this.f314879d = snsCoverDefaultView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$loadCover$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$loadCover$1");
        SnsCoverDefaultView.access$getChangeCoverTxt(this.f314879d).setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$loadCover$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverDefaultView$loadCover$1");
        return f0Var;
    }
}
