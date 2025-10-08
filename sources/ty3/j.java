package ty3;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.h7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import wq4.q1;

/* loaded from: classes4.dex */
public final class j extends UIComponent {

    /* renamed from: d */
    public Button f368171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
        String stringExtra = getIntent().getStringExtra("intent_localid");
        if (stringExtra == null) {
            stringExtra = "";
        }
        SnsInfo snsInfoJ1 = l4.ic().J1(stringExtra);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
            return;
        }
        this.f368171d = (Button) findViewById(R.id.gne);
        SnsMethodCalculate.markStartTimeMs("initGameMoreButton", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
        Button button = this.f368171d;
        if (button == null) {
            SnsMethodCalculate.markEndTimeMs("initGameMoreButton", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
        } else {
            TimeLineObject timeLine = snsInfoJ1.getTimeLine();
            kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
            q1 q1Var = timeLine.actionInfo;
            vs vsVar = new vs();
            h7.a(getContext(), vsVar, timeLine.actionInfo);
            if (vsVar.X) {
                button.setVisibility(0);
                button.setText(vsVar.Y);
                button.setOnClickListener(new i(q1Var, timeLine, this));
                if (getActivity().getRequestedOrientation() != 0) {
                    SnsMethodCalculate.markStartTimeMs("addNavBarMargin", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
                    boolean zK = oj.k(getContext());
                    int iJ = oj.j(getContext());
                    Button button2 = this.f368171d;
                    if (button2 != null && zK && button2.getVisibility() == 0) {
                        ViewGroup.LayoutParams layoutParams = button2.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.bottomMargin += iJ;
                        button2.setLayoutParams(marginLayoutParams);
                    }
                    SnsMethodCalculate.markEndTimeMs("addNavBarMargin", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
                }
            } else {
                button.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("initGameMoreButton", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleGameMoreUIC");
    }
}
