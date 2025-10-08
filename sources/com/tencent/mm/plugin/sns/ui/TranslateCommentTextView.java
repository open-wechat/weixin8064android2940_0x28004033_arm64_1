package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class TranslateCommentTextView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public MaskTextView f157926d;

    /* renamed from: e, reason: collision with root package name */
    public SnsTranslateResultView f157927e;

    public TranslateCommentTextView(Context context) {
        super(context);
        b();
    }

    public void a(com.tencent.mm.plugin.sns.model.r6 r6Var, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        String string = this.f157926d.getText().toString();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            String[] strArrSplit = string.split(":");
            if (strArrSplit.length > 2) {
                String str3 = strArrSplit[0];
                strArrSplit = new String[]{str3, string.substring(str3.length() + 1)};
            }
            if (strArrSplit.length == 2) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    this.f157927e.d(r6Var, 2, null, str2, r6Var.f154892g);
                } else {
                    this.f157927e.d(r6Var, 2, strArrSplit[0] + ": " + str, str2, r6Var.f154892g);
                }
                this.f157927e.setVisibility(0);
            }
            this.f157926d.setTextSize(1, is4.a.q(getContext()) * 15.0f);
        }
        SnsMethodCalculate.markEndTimeMs("finishTranslate", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        LayoutInflater.from(getContext()).inflate(R.layout.d0p, this);
        this.f157926d = (MaskTextView) findViewById(R.id.f40500c84);
        SnsTranslateResultView snsTranslateResultView = (SnsTranslateResultView) findViewById(R.id.nc8);
        this.f157927e = snsTranslateResultView;
        snsTranslateResultView.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        this.f157926d.setTextSize(1, is4.a.q(getContext()) * 15.0f);
        this.f157927e.j(2);
        this.f157927e.setVisibility(0);
        SnsMethodCalculate.markEndTimeMs("startTranslate", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
    }

    public TextView getOriginCommentTextView() {
        SnsMethodCalculate.markStartTimeMs("getOriginCommentTextView", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        MaskTextView maskTextView = this.f157926d;
        SnsMethodCalculate.markEndTimeMs("getOriginCommentTextView", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        return maskTextView;
    }

    public SnsTranslateResultView getTranslateResultView() {
        SnsMethodCalculate.markStartTimeMs("getTranslateResultView", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        SnsTranslateResultView snsTranslateResultView = this.f157927e;
        SnsMethodCalculate.markEndTimeMs("getTranslateResultView", "com.tencent.mm.plugin.sns.ui.TranslateCommentTextView");
        return snsTranslateResultView;
    }

    public TranslateCommentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }
}
