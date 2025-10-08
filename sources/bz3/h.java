package bz3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.TouchImageView;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nt0.w1;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f18774e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ImproveHeaderUIC improveHeaderUIC, AppCompatActivity appCompatActivity) {
        super(0);
        this.f18773d = improveHeaderUIC;
        this.f18774e = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$avatarImg$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$avatarImg$2");
        TouchImageView touchImageView = (TouchImageView) ImproveHeaderUIC.access$getHeadLayout(this.f18773d).findViewById(R.id.a_4);
        String string = this.f18774e.getString(R.string.j9d, w1.m());
        kotlin.jvm.internal.o.f(string, "getString(...)");
        touchImageView.setContentDescription(string);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$avatarImg$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$avatarImg$2");
        return touchImageView;
    }
}
