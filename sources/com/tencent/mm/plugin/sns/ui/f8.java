package com.tencent.mm.plugin.sns.ui;

import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class f8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f158528d;

    /* renamed from: e */
    public final /* synthetic */ RichTextImageView f158529e;

    public f8(RichTextImageView richTextImageView, int i16) {
        this.f158529e = richTextImageView;
        this.f158528d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.RichTextImageView$1");
        int i16 = RichTextImageView.f156875n;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        RichTextImageView richTextImageView = this.f158529e;
        TextView textView = richTextImageView.f156878f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        String str = richTextImageView.f156882m;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        int i17 = this.f158528d;
        textView.setText(str.substring(0, i17));
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        TextView textView2 = richTextImageView.f156879g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        String str2 = richTextImageView.f156882m;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        String str3 = richTextImageView.f156882m;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        textView2.setText(str2.substring(i17, str3.length()));
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        TextView textView3 = richTextImageView.f156879g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        textView3.invalidate();
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        richTextImageView.f156881i = false;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        StringBuilder sb6 = new StringBuilder("bottomH:");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        TextView textView4 = richTextImageView.f156879g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.RichTextImageView");
        sb6.append(textView4.getHeight());
        com.tencent.mm.sdk.platformtools.m2.e("test", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.RichTextImageView$1");
    }
}
