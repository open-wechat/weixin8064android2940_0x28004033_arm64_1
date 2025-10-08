package sy3;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class q0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f359629d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f359630e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359630e = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
        this.f359629d = getIntent().getBooleanExtra("intent_video_is_preview", false);
        View viewFindViewById = getActivity().findViewById(R.id.dqc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        if (this.f359629d) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).addIconOptionMenu(0, R.string.f46338t0, R.raw.icons_outlined_delete, new n0(this));
            AppCompatActivity activity2 = getActivity();
            kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity2).setBackBtn(new o0(this));
        } else {
            AppCompatActivity activity3 = getActivity();
            kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity3).hideTitleView();
        }
        viewFindViewById.setOnClickListener(new p0(this));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
    }
}
