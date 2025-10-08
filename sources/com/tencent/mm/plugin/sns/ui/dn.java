package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class dn implements en {

    /* renamed from: a, reason: collision with root package name */
    public final String f158415a;

    /* renamed from: b, reason: collision with root package name */
    public final String f158416b;

    /* renamed from: c, reason: collision with root package name */
    public final View.OnClickListener f158417c;

    public dn(SnsSettingUI snsSettingUI, String str, String str2, View.OnClickListener onClickListener) {
        this.f158415a = null;
        this.f158416b = null;
        this.f158417c = null;
        this.f158415a = str;
        this.f158416b = str2;
        this.f158417c = onClickListener;
    }

    @Override // com.tencent.mm.plugin.sns.ui.en
    public String a() {
        SnsMethodCalculate.markStartTimeMs(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
        SnsMethodCalculate.markEndTimeMs(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
        return this.f158415a;
    }

    @Override // com.tencent.mm.plugin.sns.ui.en
    public void b(View view) {
        SnsMethodCalculate.markStartTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
        this.f158417c.onClick(view);
        tw4.u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "ClickItem Done", 1).show();
        SnsMethodCalculate.markEndTimeMs("showAlert", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.en
    public String value() {
        SnsMethodCalculate.markStartTimeMs("value", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
        SnsMethodCalculate.markEndTimeMs("value", "com.tencent.mm.plugin.sns.ui.SnsSettingUI$ClickItem");
        return this.f158416b;
    }
}
