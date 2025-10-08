package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.BasePanelKeybordLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.List;
import wq4.i24;

/* loaded from: classes4.dex */
public class SnsSightUploadSayFooter extends BasePanelKeybordLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f157607t = 0;

    /* renamed from: n, reason: collision with root package name */
    public final MMActivity f157608n;

    /* renamed from: o, reason: collision with root package name */
    public ChatFooterPanel f157609o;

    /* renamed from: p, reason: collision with root package name */
    public MMEditText f157610p;

    /* renamed from: q, reason: collision with root package name */
    public ImageButton f157611q;

    /* renamed from: r, reason: collision with root package name */
    public SightRangeWidget f157612r;

    /* renamed from: s, reason: collision with root package name */
    public SightLocationWidget f157613s;

    public SnsSightUploadSayFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157610p = null;
        MMActivity mMActivity = (MMActivity) context;
        this.f157608n = mMActivity;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        ViewGroup viewGroup = (ViewGroup) View.inflate(mMActivity, R.layout.ctk, this);
        SnsMethodCalculate.markStartTimeMs("initCommentModeView", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.f39572p9);
        this.f157611q = imageButton;
        imageButton.setOnClickListener(new ao(this));
        SnsMethodCalculate.markEndTimeMs("initCommentModeView", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markStartTimeMs("initSmilayPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        if (com.tencent.mm.pluginsdk.ui.chat.t5.a() == null) {
            this.f157609o = new com.tencent.mm.pluginsdk.ui.chat.e5(mMActivity);
            SnsMethodCalculate.markEndTimeMs("initSmilayPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        } else {
            ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
            this.f157609o = chatFooterPanelAa;
            chatFooterPanelAa.setEntranceScene(2);
            this.f157609o.setSearchSource(6);
            this.f157609o.setVisibility(8);
            ((LinearLayout) findViewById(R.id.m7g)).addView(this.f157609o, -1, 0);
            this.f157609o.c();
            this.f157609o.i();
            this.f157609o.setOnTextOperationListener(new bo(this));
            SnsMethodCalculate.markEndTimeMs("initSmilayPanel", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        }
        SnsMethodCalculate.markStartTimeMs("initRangeWidget", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SightRangeWidget sightRangeWidget = (SightRangeWidget) viewGroup.findViewById(R.id.li_);
        this.f157612r = sightRangeWidget;
        sightRangeWidget.a(null);
        this.f157612r.f156874w = 1;
        SnsMethodCalculate.markEndTimeMs("initRangeWidget", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markStartTimeMs("initLocationWidget", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        this.f157613s = (SightLocationWidget) viewGroup.findViewById(R.id.f42103io1);
        SnsMethodCalculate.markEndTimeMs("initLocationWidget", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
    }

    public static /* synthetic */ MMEditText i(SnsSightUploadSayFooter snsSightUploadSayFooter) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        MMEditText mMEditText = snsSightUploadSayFooter.f157610p;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        return mMEditText;
    }

    public i24 getLocation() {
        SnsMethodCalculate.markStartTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        i24 location = this.f157613s.getLocation();
        SnsMethodCalculate.markEndTimeMs(com.tencent.mm.plugin.appbrand.jsapi.lbs.e0.NAME, "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        return location;
    }

    @Override // com.tencent.mm.ui.BasePanelKeybordLayout
    public List<View> getPanelView() {
        SnsMethodCalculate.markStartTimeMs("getPanelView", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f157609o);
        SnsMethodCalculate.markEndTimeMs("getPanelView", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        return arrayList;
    }

    public void setMMEditText(MMEditText mMEditText) {
        SnsMethodCalculate.markStartTimeMs("setMMEditText", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
        this.f157610p = mMEditText;
        mMEditText.setOnClickListener(new xn(this));
        mMEditText.setOnEditorActionListener(new yn(this));
        com.tencent.mm.sdk.platformtools.x3.i(new zn(this), 200L);
        SnsMethodCalculate.markEndTimeMs("setMMEditText", "com.tencent.mm.plugin.sns.ui.SnsSightUploadSayFooter");
    }
}
