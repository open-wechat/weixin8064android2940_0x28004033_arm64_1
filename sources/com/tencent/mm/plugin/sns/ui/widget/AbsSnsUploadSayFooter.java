package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.ku;
import com.tencent.mm.plugin.sns.ui.lu;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.SnsUploadInputPanelLinearLayout;

/* loaded from: classes4.dex */
public abstract class AbsSnsUploadSayFooter extends SnsUploadInputPanelLinearLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f160915t = 0;

    /* renamed from: f, reason: collision with root package name */
    public final MMActivity f160916f;

    /* renamed from: g, reason: collision with root package name */
    public ChatFooterPanel f160917g;

    /* renamed from: h, reason: collision with root package name */
    public d55.g f160918h;

    /* renamed from: i, reason: collision with root package name */
    public ImageButton f160919i;

    /* renamed from: m, reason: collision with root package name */
    public SnsEditTipsWidget f160920m;

    /* renamed from: n, reason: collision with root package name */
    public int f160921n;

    /* renamed from: o, reason: collision with root package name */
    public int f160922o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f160923p;

    /* renamed from: q, reason: collision with root package name */
    public e f160924q;

    /* renamed from: r, reason: collision with root package name */
    public final int f160925r;

    /* renamed from: s, reason: collision with root package name */
    public final int f160926s;

    public AbsSnsUploadSayFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f160918h = null;
        this.f160921n = -1;
        this.f160922o = 0;
        this.f160923p = false;
        this.f160925r = R.raw.icons_outlined_emoji;
        this.f160926s = R.drawable.f38040o2;
        MMActivity mMActivity = (MMActivity) context;
        this.f160916f = mMActivity;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        mMActivity.getWindow().setSoftInputMode(getSoftInputMode());
        ViewGroup viewGroup = (ViewGroup) ad.b(mMActivity).inflate(R.layout.cup, this);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.f39572p9);
        this.f160919i = imageButton;
        b bVar = new b(this);
        SnsMethodCalculate.markStartTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        kotlin.jvm.internal.o.g(imageButton, "<this>");
        imageButton.setOnClickListener(new pw3.b1(imageButton, 500L, bVar));
        SnsMethodCalculate.markEndTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        this.f160920m = (SnsEditTipsWidget) viewGroup.findViewById(R.id.f39576pd);
        if (t5.a() == null) {
            this.f160917g = new e5(mMActivity);
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(getContext());
        this.f160917g = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(2);
        this.f160917g.setSearchSource(6);
        this.f160917g.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7g);
        linearLayout.setOnClickListener(null);
        findViewById(R.id.gbm).setOnClickListener(new c(this));
        int iG = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        this.f160922o = iG;
        linearLayout.addView(this.f160917g, -1, iG);
        this.f160917g.c();
        c();
        this.f160917g.i();
        this.f160917g.setOnTextOperationListener(new d(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    @Override // com.tencent.mm.ui.widget.SnsUploadInputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onInputPanelChange", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "onInputPanelChange: %s, %s", Boolean.valueOf(z16), Integer.valueOf(i16));
        super.C2(z16, i16);
        d(z16, i16);
        SnsMethodCalculate.markStartTimeMs("callPanelChangeAfterUIRefresh", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        e eVar = this.f160924q;
        if (eVar != null) {
            ku kuVar = (ku) eVar;
            SnsMethodCalculate.markStartTimeMs("onInputChange", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$3");
            d55.g gVar = kuVar.f159677b;
            int selectionStart = gVar.getSelectionStart();
            int i17 = ah0.v.q(kuVar.f159678c).top;
            SnsMethodCalculate.markStartTimeMs("access$getNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            lu luVar = kuVar.f159679d;
            boolean z17 = luVar.f159877f;
            SnsMethodCalculate.markEndTimeMs("access$getNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            boolean z18 = z17 || (kuVar.f159676a == selectionStart && selectionStart != 0);
            com.tencent.mm.sdk.platformtools.m2.j(lu.c(luVar), "onInputChange: lastCursorStart:" + kuVar.f159676a + ", newCursorStart:" + selectionStart + ", needUpdateCursor:" + z18, null);
            if (z18) {
                lu.b(luVar, lu.a(luVar, selectionStart, gVar.getLayout(), i17));
            }
            SnsMethodCalculate.markStartTimeMs("access$setNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            luVar.f159877f = false;
            SnsMethodCalculate.markEndTimeMs("access$setNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            kuVar.f159676a = selectionStart;
            SnsMethodCalculate.markEndTimeMs("onInputChange", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$3");
        }
        SnsMethodCalculate.markEndTimeMs("callPanelChangeAfterUIRefresh", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        SnsMethodCalculate.markEndTimeMs("onInputPanelChange", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    public Boolean a() {
        SnsMethodCalculate.markStartTimeMs("isFooterBarLayOnPageBottom", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        if (b()) {
            Boolean bool = Boolean.FALSE;
            SnsMethodCalculate.markEndTimeMs("isFooterBarLayOnPageBottom", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            return bool;
        }
        boolean z16 = Math.abs(nk.b(this.f160916f).y - ah0.v.q(this).bottom) <= getFooterBarHeight();
        getHeight();
        Boolean boolValueOf = Boolean.valueOf(z16);
        SnsMethodCalculate.markEndTimeMs("isFooterBarLayOnPageBottom", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        return boolValueOf;
    }

    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("isSmilePanelVisble", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        boolean z16 = this.f160917g.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("isSmilePanelVisble", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        return z16;
    }

    public abstract void c();

    public abstract void d(boolean z16, int i16);

    public void e() {
        SnsMethodCalculate.markStartTimeMs("setFooterGone", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "setFooterGone: mIsShowSmiley:%b", Boolean.valueOf(this.f160923p));
        if (this.f160923p) {
            SnsMethodCalculate.markEndTimeMs("setFooterGone", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        } else {
            setVisibility(4);
            SnsMethodCalculate.markEndTimeMs("setFooterGone", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        }
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("setFooterVisible", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "setFooterVisible: ", null);
        setVisibility(0);
        ImageButton imageButton = this.f160919i;
        if (imageButton != null) {
            imageButton.setImageResource(this.f160925r);
        }
        SnsEditTipsWidget snsEditTipsWidget = this.f160920m;
        if (snsEditTipsWidget != null) {
            snsEditTipsWidget.b(this.f160918h.getText().toString());
        }
        SnsMethodCalculate.markEndTimeMs("setFooterVisible", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("setSmileGone", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsUpload.AbsSayFooter", "setSmileGone: ", null);
        this.f160923p = false;
        this.f160917g.h();
        this.f160917g.setVisibility(8);
        setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("setSmileGone", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    public int getFooterBarHeight() {
        SnsMethodCalculate.markStartTimeMs("getFooterBarHeight", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        int height = getHeight();
        SnsMethodCalculate.markEndTimeMs("getFooterBarHeight", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        return height;
    }

    public int getKeyboardHeight() {
        SnsMethodCalculate.markStartTimeMs("getKeyboardHeight", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        int i16 = this.f160922o;
        SnsMethodCalculate.markEndTimeMs("getKeyboardHeight", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        return i16;
    }

    public void h() {
        SnsMethodCalculate.markStartTimeMs(d51.i.NAME, "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        this.f160923p = true;
        this.f160917g.i();
        getInputPanelHelper().f429950m = new y45.u() { // from class: com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter$$b
            @Override // y45.u
            public final void a(boolean z16) {
                int i16 = AbsSnsUploadSayFooter.f160915t;
                AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f160928a;
                absSnsUploadSayFooter.getClass();
                SnsMethodCalculate.markStartTimeMs("lambda$showSmileyPanel$1", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
                if (!z16) {
                    absSnsUploadSayFooter.f160917g.setVisibility(0);
                }
                absSnsUploadSayFooter.getInputPanelHelper().f429950m = null;
                SnsMethodCalculate.markEndTimeMs("lambda$showSmileyPanel$1", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
            }
        };
        c();
        SnsMethodCalculate.markEndTimeMs(d51.i.NAME, "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        super.onConfigurationChanged(configuration);
        if (this.f160917g != null) {
            c();
        }
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.f160921n;
        if (i26 >= i19) {
            i19 = i26;
        }
        this.f160921n = i19;
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    public void setMMEditText(d55.g gVar) {
        SnsMethodCalculate.markStartTimeMs("setMMEditText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        this.f160918h = gVar;
        gVar.c(new a(this));
        SnsMethodCalculate.markEndTimeMs("setMMEditText", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }

    public void setUploadFooterPanelChangeListener(e eVar) {
        SnsMethodCalculate.markStartTimeMs("setUploadFooterPanelChangeListener", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
        this.f160924q = eVar;
        SnsMethodCalculate.markEndTimeMs("setUploadFooterPanelChangeListener", "com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter");
    }
}
