package uu3;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f375714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(d3 d3Var) {
        super(0);
        this.f375714d = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Typeface typeface;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext$textSystemTypeFace$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext$textSystemTypeFace$2");
        View viewInflate = ad.b(this.f375714d.g()).inflate(R.layout.f45483bd3, (ViewGroup) null);
        AppCompatTextView appCompatTextView = viewInflate instanceof AppCompatTextView ? (AppCompatTextView) viewInflate : null;
        if (appCompatTextView == null || (typeface = appCompatTextView.getTypeface()) == null) {
            typeface = Typeface.DEFAULT;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext$textSystemTypeFace$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicViewFactory$DynamicViewContext$textSystemTypeFace$2");
        return typeface;
    }
}
