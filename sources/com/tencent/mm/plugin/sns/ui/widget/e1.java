package com.tencent.mm.plugin.sns.ui.widget;

import android.text.Layout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class e1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f161259d;

    /* renamed from: e */
    public final /* synthetic */ View f161260e;

    /* renamed from: f */
    public final /* synthetic */ SnsCardAdTagListView f161261f;

    public e1(SnsCardAdTagListView snsCardAdTagListView, TextView textView, View view) {
        this.f161261f = snsCardAdTagListView;
        this.f161259d = textView;
        this.f161260e = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        CharSequence text;
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView$1");
        TextView textView = this.f161259d;
        Layout layout = textView.getLayout();
        SnsCardAdTagListView snsCardAdTagListView = this.f161261f;
        if (layout != null && (text = textView.getLayout().getText()) != null) {
            String string = text.toString();
            if (x8.K0(string) || string.indexOf(8230) >= 0) {
                View view = this.f161260e;
                snsCardAdTagListView.removeView(view);
                int i16 = SnsCardAdTagListView.f161004i;
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                List list = snsCardAdTagListView.f161005d;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView");
                ((ArrayList) list).remove(view);
            }
        }
        snsCardAdTagListView.getViewTreeObserver().removeOnPreDrawListener(this);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagListView$1");
        return true;
    }
}
