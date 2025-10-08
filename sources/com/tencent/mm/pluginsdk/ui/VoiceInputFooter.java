package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.plugin.report.kvdata.log_13905;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.pluginsdk.ui.chat.t9;
import com.tencent.mm.ui.BasePanelKeybordLayout;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class VoiceInputFooter extends BasePanelKeybordLayout {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f179549x = 0;

    /* renamed from: n, reason: collision with root package name */
    public final MMActivity f179550n;

    /* renamed from: o, reason: collision with root package name */
    public ChatFooterPanel f179551o;

    /* renamed from: p, reason: collision with root package name */
    public t9 f179552p;

    /* renamed from: q, reason: collision with root package name */
    public MMEditText f179553q;

    /* renamed from: r, reason: collision with root package name */
    public ImageButton f179554r;

    /* renamed from: s, reason: collision with root package name */
    public ImageButton f179555s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f179556t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f179557u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f179558v;

    /* renamed from: w, reason: collision with root package name */
    public r3 f179559w;

    public VoiceInputFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179553q = null;
        this.f179557u = false;
        this.f179558v = false;
        MMActivity mMActivity = (MMActivity) context;
        this.f179550n = mMActivity;
        ViewGroup viewGroup = (ViewGroup) ad.b(mMActivity).inflate(R.layout.d4e, this);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.f39666s0);
        this.f179555s = imageButton;
        imageButton.setOnClickListener(new n3(this));
        ImageButton imageButton2 = (ImageButton) viewGroup.findViewById(R.id.f39572p9);
        this.f179554r = imageButton2;
        imageButton2.setOnClickListener(new o3(this));
        if (t5.a() == null) {
            this.f179551o = new e5(mMActivity);
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(getContext());
        this.f179551o = chatFooterPanelAa;
        chatFooterPanelAa.setEntranceScene(0);
        this.f179551o.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7g);
        this.f179556t = linearLayout;
        linearLayout.setOnClickListener(null);
        this.f179556t.addView(this.f179551o, -1, com.tencent.mm.sdk.platformtools.d2.g(getContext()));
        this.f179551o.c();
        this.f179551o.i();
        this.f179551o.setOnTextOperationListener(new p3(this));
        ViewGroup.LayoutParams layoutParams = this.f179551o.getLayoutParams();
        layoutParams.height = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        this.f179551o.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.BasePanelKeybordLayout
    public List<View> getPanelView() {
        return new ArrayList();
    }

    public final void i() {
        this.f179558v = false;
        this.f179551o.h();
        this.f179551o.setVisibility(8);
    }

    public final void j() {
        this.f179557u = false;
        t9 t9Var = this.f179552p;
        if (t9Var != null) {
            t9Var.j();
            this.f179552p.setVisibility(8);
            this.f179555s.setImageResource(R.drawable.b9u);
            this.f179554r.setVisibility(0);
            r3 r3Var = this.f179559w;
            if (r3Var != null) {
                ((j4) r3Var).f180443a.f179581f.setVisibility(0);
            }
        }
    }

    public final void k(int i16) {
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        if (i16 == 1) {
            voiceInputBehavior.smileIconClick = 1;
        } else if (i16 != 2) {
            return;
        } else {
            voiceInputBehavior.voiceIconClick = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputFooter", "report cancel = %s send = %s click = %s longClick = %s longClickTime = %s textClick = %s textChangeCount = %s textChangeTime = %s textChangeReturn = %s voiceInputTime = %s fail = %s clear = %s smileIconClick = %s voiceIconClick = %s fullScreenVoiceLongClick = %s fullScreenVoiceLongClickTime = %s", Integer.valueOf(voiceInputBehavior.cancel), Integer.valueOf(voiceInputBehavior.send), Integer.valueOf(voiceInputBehavior.click), Integer.valueOf(voiceInputBehavior.longClick), Long.valueOf(voiceInputBehavior.longClickTime), Integer.valueOf(voiceInputBehavior.textClick), Integer.valueOf(voiceInputBehavior.textChangeCount), Long.valueOf(voiceInputBehavior.textChangeTime), Integer.valueOf(voiceInputBehavior.textChangeReturn), Long.valueOf(voiceInputBehavior.voiceInputTime), Integer.valueOf(voiceInputBehavior.fail), Integer.valueOf(voiceInputBehavior.clear), Integer.valueOf(voiceInputBehavior.smileIconClick), Integer.valueOf(voiceInputBehavior.voiceIconClick), Integer.valueOf(voiceInputBehavior.fullScreenVoiceLongClick), Long.valueOf(voiceInputBehavior.fullScreenVoiceLongClickTime));
        log_13905 log_13905Var = new log_13905();
        log_13905Var.viOp_ = voiceInputBehavior;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13905, log_13905Var, false, false);
    }

    public void setVoiceInputFooterListener(r3 r3Var) {
        this.f179559w = r3Var;
    }
}
