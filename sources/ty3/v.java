package ty3;

import android.app.Activity;
import android.os.Bundle;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import y45.e3;
import y45.f3;

/* loaded from: classes3.dex */
public final class v extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public static final HeroSeekBarView B3(v vVar) {
        SnsMethodCalculate.markStartTimeMs("access$findSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
        vVar.getClass();
        SnsMethodCalculate.markStartTimeMs("findSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
        HeroSeekBarView heroSeekBarView = (HeroSeekBarView) vVar.findViewById(R.id.ncv);
        SnsMethodCalculate.markEndTimeMs("findSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
        SnsMethodCalculate.markEndTimeMs("access$findSeekBarView", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
        return heroSeekBarView;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
        if (j4.d()) {
            m2.j("MicroMsg.FlexibleScaleUIC", "setScaleEnable", null);
            FlexibleVideoView flexibleVideoView = (FlexibleVideoView) findViewById(R.id.rpo);
            flexibleVideoView.setClickable(true);
            Activity context = getContext();
            RelativeLayout touchView = flexibleVideoView.getVideoContainer();
            r rVar = new r(flexibleVideoView, this);
            s sVar = new s(this, flexibleVideoView);
            t tVar = new t(this);
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(touchView, "touchView");
            TouchMediaPreviewLayout touchMediaPreviewLayout = new TouchMediaPreviewLayout(context);
            touchMediaPreviewLayout.c(flexibleVideoView, true);
            touchMediaPreviewLayout.setDoubleTapListener(new e3(touchMediaPreviewLayout, touchView, sVar, tVar));
            touchMediaPreviewLayout.setScaleListener(new f3(touchView, sVar, touchMediaPreviewLayout, tVar));
            touchMediaPreviewLayout.setLongPressListener(rVar);
        } else {
            findViewById(R.id.rpo).setOnLongClickListener(new u(this));
        }
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC");
    }
}
