package com.tencent.mm.plugin.luckymoney.ui;

import android.text.Layout;
import android.text.StaticLayout;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class zc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f139094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cd f139095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f139096f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f139097g;

    public zc(TextView textView, cd cdVar, int i16, boolean z16) {
        this.f139094d = textView;
        this.f139095e = cdVar;
        this.f139096f = i16;
        this.f139097g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f139094d;
        if (textView == null) {
            return;
        }
        cd cdVar = this.f139095e;
        AppCompatActivity activity = cdVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        boolean z16 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.f137560c2 : false;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        int measuredWidth = textView.getMeasuredWidth();
        int iB = ((int) (cdVar.f138141d * 0.61d)) - is4.a.b(cdVar.getContext(), 30);
        int i16 = this.f139096f;
        int i17 = iB - i16;
        int lineCount = new StaticLayout(textView.getText(), textView.getPaint(), measuredWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineCount();
        StringBuilder sb6 = new StringBuilder("[doMeasureWidth] lineCount: ");
        sb6.append(lineCount);
        sb6.append(", isMax\uff1a");
        sb6.append(measuredWidth >= i17);
        sb6.append("\uff0callWidth: ");
        sb6.append(measuredWidth);
        sb6.append("\uff0cmaxWidth\uff1a");
        sb6.append(i17);
        sb6.append(", extraPadding\uff1a");
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUISkinUIC", sb6.toString(), null);
        if (this.f139097g && z16 && measuredWidth >= i17) {
            layoutParams.width = i17;
        } else {
            layoutParams.width = -2;
        }
        textView.setLayoutParams(layoutParams);
    }
}
