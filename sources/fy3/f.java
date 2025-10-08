package fy3;

import android.graphics.Rect;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f234129d;

    /* renamed from: e */
    public final /* synthetic */ e f234130e;

    public f(e eVar, TextView textView) {
        this.f234130e = eVar;
        this.f234129d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$1");
        new Rect();
        TextView textView = this.f234129d;
        textView.measure(0, 0);
        int measuredHeight = textView.getMeasuredHeight();
        e eVar = this.f234130e;
        eVar.f234118w = measuredHeight;
        int i16 = eVar.f234118w;
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$1");
    }
}
