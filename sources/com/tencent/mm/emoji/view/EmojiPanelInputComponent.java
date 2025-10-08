package com.tencent.mm.emoji.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import d55.g;
import gz.b0;
import is4.a;
import mq.f;
import mq.h;
import mq.i;
import mq.k;

/* loaded from: classes7.dex */
public class EmojiPanelInputComponent extends InputPanelLinearLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final int f61832r = a.b(a3.f181960a, 50);

    /* renamed from: f, reason: collision with root package name */
    public final Context f61833f;

    /* renamed from: g, reason: collision with root package name */
    public ChatFooterPanel f61834g;

    /* renamed from: h, reason: collision with root package name */
    public g f61835h;

    /* renamed from: i, reason: collision with root package name */
    public ImageButton f61836i;

    /* renamed from: m, reason: collision with root package name */
    public int f61837m;

    /* renamed from: n, reason: collision with root package name */
    public int f61838n;

    /* renamed from: o, reason: collision with root package name */
    public int f61839o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f61840p;

    /* renamed from: q, reason: collision with root package name */
    public k f61841q;

    public EmojiPanelInputComponent(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61835h = null;
        this.f61837m = -1;
        this.f61838n = -1;
        this.f61839o = 0;
        this.f61840p = true;
        this.f61833f = context;
        ad.b(context).inflate(R.layout.a6w, this);
        if (t5.a() == null) {
            this.f61834g = new e5(context);
            return;
        }
        ImageButton imageButton = (ImageButton) findViewById(R.id.jpb);
        this.f61836i = imageButton;
        imageButton.setOnClickListener(new mq.g(this));
        ChatFooterPanel chatFooterPanelAa = ((b0) t5.a()).aa(getContext());
        this.f61834g = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(0);
        this.f61834g.setVisibility(4);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7g);
        linearLayout.setOnClickListener(null);
        int iG = d2.g(getContext());
        this.f61839o = iG;
        linearLayout.addView(this.f61834g, -1, iG);
        this.f61834g.c();
        setBottomPanelHeight(this.f61839o);
        this.f61834g.i();
        this.f61834g.setOnTextOperationListener(new h(this));
    }

    @Override // com.tencent.mm.ui.widget.InputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) {
        m2.j("MicroMsg.EmojiPanelInputComponent", "onInputPanelChange: %s, %s", Boolean.valueOf(z16), Integer.valueOf(i16));
        super.C2(z16, i16);
        if (this.f61839o != i16 && i16 != 0) {
            this.f61839o = i16;
            setBottomPanelHeight(i16);
        }
        if (z16) {
            setVisibility(0);
            this.f61836i.setImageResource(R.drawable.f38039o1);
            this.f61836i.setTag("keyboard");
        } else if ("emoji".equals(this.f61836i.getTag())) {
            this.f61836i.setImageResource(R.drawable.f38040o2);
        } else {
            setVisibility(4);
        }
        b(i16);
    }

    public void b(int i16) {
        k kVar = this.f61841q;
        if (kVar != null) {
            kVar.C2(getVisibility() == 0, i16 + f61832r);
        }
    }

    public void c() {
        this.f61834g.h();
        if (d2.j(getContext())) {
            getInputPanelHelper().f(new i(this));
        } else {
            this.f61834g.setVisibility(4);
        }
    }

    public boolean d() {
        return (this.f61834g.getVisibility() == 0) || getVisibility() == 0;
    }

    public ChatFooterPanel getSmileyPanel() {
        return this.f61834g;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f61834g != null) {
            setBottomPanelHeight(this.f61839o);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.f61837m;
        if (i26 < i19) {
            i26 = i19;
        }
        this.f61837m = i26;
        this.f61838n = i19;
    }

    public void setBottomPanelHeight(int i16) {
        m2.j("MicroMsg.EmojiPanelInputComponent", "setBottomPanelHeight: %s", Integer.valueOf(i16));
        ViewGroup.LayoutParams layoutParams = this.f61834g.getLayoutParams();
        if (layoutParams == null || layoutParams.height == i16) {
            return;
        }
        layoutParams.height = i16;
        this.f61834g.requestLayout();
    }

    public void setInputComponentListener(k kVar) {
        this.f61841q = kVar;
    }

    public void setMMEditText(g gVar) {
        this.f61835h = gVar;
        gVar.c(new f(this));
    }

    public void setSmileySendButtonEnable(boolean z16) {
        ChatFooterPanel chatFooterPanel = this.f61834g;
        if (chatFooterPanel != null) {
            chatFooterPanel.setSendButtonEnable(z16);
        }
    }

    public void setSmileySendButtonText(String str) {
        ChatFooterPanel chatFooterPanel = this.f61834g;
        if (chatFooterPanel != null) {
            chatFooterPanel.setToSendText(str);
        }
    }

    public void setSmileySendTalkerName(String str) {
        ChatFooterPanel chatFooterPanel = this.f61834g;
        if (chatFooterPanel != null) {
            chatFooterPanel.setTalkerName(str);
        }
    }
}
