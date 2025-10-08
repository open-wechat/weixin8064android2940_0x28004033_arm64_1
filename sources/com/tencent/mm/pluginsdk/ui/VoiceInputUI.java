package com.tencent.mm.pluginsdk.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoiceInputResultEvent;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.plugin.report.kvdata.log_13905;
import com.tencent.mm.pluginsdk.ui.chat.t9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dl.m00;

@tw4.a(3)
/* loaded from: classes13.dex */
public class VoiceInputUI extends MMActivity implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: y */
    public static final /* synthetic */ int f179579y = 0;

    /* renamed from: e */
    public MMEditText f179580e;

    /* renamed from: f */
    public Button f179581f;

    /* renamed from: g */
    public VoiceInputFooter f179582g;

    /* renamed from: h */
    public int f179583h;

    /* renamed from: i */
    public String f179584i;

    /* renamed from: m */
    public String f179585m;

    /* renamed from: n */
    public String f179586n;

    /* renamed from: t */
    public com.tencent.mm.ui.tools.z3 f179592t;

    /* renamed from: o */
    public long f179587o = 0;

    /* renamed from: p */
    public int f179588p = 0;

    /* renamed from: q */
    public boolean f179589q = true;

    /* renamed from: r */
    public boolean f179590r = false;

    /* renamed from: s */
    public boolean f179591s = false;

    /* renamed from: u */
    public final View.OnTouchListener f179593u = new i4(this);

    /* renamed from: v */
    public final r3 f179594v = new j4(this);

    /* renamed from: w */
    public boolean f179595w = false;

    /* renamed from: x */
    public boolean f179596x = false;

    public void K6(int i16) throws IllegalAccessException, IllegalArgumentException {
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("VoiceInputUI", "voiceinputui finish type: %d, call stack: %s", numValueOf, com.tencent.mm.sdk.platformtools.c4.b(true));
        this.f179595w = true;
        if (i16 == 8) {
            M6(7);
        } else {
            M6(i16);
        }
        VoiceInputResultEvent voiceInputResultEvent = new VoiceInputResultEvent();
        m00 m00Var = voiceInputResultEvent.f52275g;
        if (i16 == 7) {
            m00Var.f213556a = 1;
        } else if (i16 == 8) {
            m00Var.f213556a = 4;
        } else {
            m00Var.f213556a = 2;
        }
        if (this.f179590r) {
            m00Var.f213557b = 1;
        } else {
            m00Var.f213557b = 2;
        }
        m00Var.f213558c = this.f179580e.getText().toString();
        m00Var.f213559d = this.f179586n;
        VoiceInputFooter voiceInputFooter = this.f179582g;
        if (voiceInputFooter != null) {
            ChatFooterPanel chatFooterPanel = voiceInputFooter.f179551o;
            if (chatFooterPanel != null) {
                chatFooterPanel.l();
                voiceInputFooter.f179551o.a();
            }
            t9 t9Var = voiceInputFooter.f179552p;
            if (t9Var != null) {
                t9Var.f();
            }
        }
        voiceInputResultEvent.e();
        x8.s0(this.f179580e);
        if (this.f179596x) {
            super.finish();
        }
    }

    public final void L6(VoiceInputBehavior voiceInputBehavior) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("VoiceInputUI", "report cancel = %s send = %s click = %s longClick = %s longClickTime = %s textClick = %s textChangeCount = %s textChangeTime = %s textChangeReturn = %s voiceInputTime = %s fail = %s clear = %s smileIconClick = %s voiceIconClick = %s fullScreenVoiceLongClick = %s fullScreenVoiceLongClickTime = %s", Integer.valueOf(voiceInputBehavior.cancel), Integer.valueOf(voiceInputBehavior.send), Integer.valueOf(voiceInputBehavior.click), Integer.valueOf(voiceInputBehavior.longClick), Long.valueOf(voiceInputBehavior.longClickTime), Integer.valueOf(voiceInputBehavior.textClick), Integer.valueOf(voiceInputBehavior.textChangeCount), Long.valueOf(voiceInputBehavior.textChangeTime), Integer.valueOf(voiceInputBehavior.textChangeReturn), Long.valueOf(voiceInputBehavior.voiceInputTime), Integer.valueOf(voiceInputBehavior.fail), Integer.valueOf(voiceInputBehavior.clear), Integer.valueOf(voiceInputBehavior.smileIconClick), Integer.valueOf(voiceInputBehavior.voiceIconClick), Integer.valueOf(voiceInputBehavior.fullScreenVoiceLongClick), Long.valueOf(voiceInputBehavior.fullScreenVoiceLongClickTime));
        log_13905 log_13905Var = new log_13905();
        log_13905Var.viOp_ = voiceInputBehavior;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13905, log_13905Var, false, false);
    }

    public final void M6(int i16) throws IllegalAccessException, IllegalArgumentException {
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.textChangeCount = this.f179588p;
        voiceInputBehavior.textChangeReturn = i16;
        long j16 = this.f179587o;
        if (j16 != 0) {
            boolean z16 = x8.f182599a;
            voiceInputBehavior.textChangeTime = SystemClock.elapsedRealtime() - j16;
            this.f179587o = 0L;
        }
        L6(voiceInputBehavior);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4d;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        if (i16 <= 0) {
            this.f179596x = true;
            if (this.f179595w) {
                super.finish();
            }
        } else {
            this.f179596x = false;
        }
        float f16 = -i16;
        this.f179582g.setTranslationY(f16);
        this.f179581f.setTranslationY(f16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        Intent intent = getIntent();
        if (intent != null) {
            this.f179584i = intent.getStringExtra(MimeTypes.BASE_TYPE_TEXT);
            this.f179583h = intent.getIntExtra("offset", -1);
            this.f179585m = intent.getStringExtra("punctuation");
            this.f179586n = intent.getStringExtra("userCode");
            this.f179591s = intent.getBooleanExtra("isFromWeNote", false);
        }
        getWindow().setSoftInputMode(32);
        boolean z16 = x8.f182599a;
        this.f179587o = SystemClock.elapsedRealtime();
        this.f179588p = 0;
        this.f179590r = false;
        this.f179589q = true;
        this.f179580e = (MMEditText) findViewById(R.id.p5k);
        Button button = (Button) findViewById(R.id.p5j);
        this.f179581f = button;
        if (this.f179591s) {
            button.setText(getString(R.string.lx6));
        }
        this.f179580e.addTextChangedListener(new k4(this));
        this.f179581f.setOnClickListener(new l4(this));
        setMMTitle(getString(R.string.k9e));
        enableOptionMenu(true);
        setBackBtn(new h4(this));
        this.f179580e.setOnTouchListener(this.f179593u);
        this.f179580e.m(this.f179584i);
        int i16 = this.f179583h;
        if (i16 != -1) {
            this.f179580e.setSelection(i16);
        }
        VoiceInputFooter voiceInputFooter = (VoiceInputFooter) findViewById(R.id.m9x);
        this.f179582g = voiceInputFooter;
        MMEditText mMEditText = this.f179580e;
        String str = this.f179585m;
        String str2 = this.f179586n;
        voiceInputFooter.f179553q = mMEditText;
        mMEditText.setOnClickListener(new l3(voiceInputFooter));
        mMEditText.setOnEditorActionListener(new m3(voiceInputFooter));
        if (voiceInputFooter.f179552p == null) {
            t9 t9Var = new t9(voiceInputFooter.getContext(), true, voiceInputFooter.f179553q);
            voiceInputFooter.f179552p = t9Var;
            t9Var.setCallback(new q3(voiceInputFooter));
            voiceInputFooter.f179552p.setPortHeightPX(com.tencent.mm.sdk.platformtools.d2.g(voiceInputFooter.getContext()));
        }
        voiceInputFooter.f179552p.h();
        t9 t9Var2 = voiceInputFooter.f179552p;
        if (t9Var2.f180242l1) {
            t9Var2.f180242l1 = false;
            View viewFindViewById = t9Var2.findViewById(R.id.p5q);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            int i17 = t9Var2.f180258y0;
            if (layoutParams == null) {
                layoutParams = new LinearLayout.LayoutParams(-1, i17);
            }
            layoutParams.height = i17;
            viewFindViewById.setLayoutParams(layoutParams);
            t9Var2.o();
            t9Var2.requestLayout();
        }
        voiceInputFooter.f179552p.setVisibility(8);
        voiceInputFooter.f179552p.setToUser(str2);
        voiceInputFooter.f179552p.setFullScreenData(str);
        voiceInputFooter.f179556t.addView(voiceInputFooter.f179552p, -1, 0);
        ViewGroup.LayoutParams layoutParams2 = voiceInputFooter.f179552p.getLayoutParams();
        layoutParams2.height = com.tencent.mm.sdk.platformtools.d2.g(voiceInputFooter.getContext());
        voiceInputFooter.f179552p.setLayoutParams(layoutParams2);
        this.f179582g.setVoiceInputFooterListener(this.f179594v);
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
        this.f179592t = z3Var;
        z3Var.f197543b = this;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) throws IllegalAccessException, IllegalArgumentException {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            K6(2);
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f179592t.d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f179580e.requestFocus();
        this.f179580e.getViewTreeObserver().addOnGlobalLayoutListener(new n4(this));
        this.f179592t.e();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() throws IllegalAccessException, IllegalArgumentException {
        K6(3);
        super.onSwipeBack();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        if (z16) {
            this.f179592t.e();
        } else {
            this.f179592t.d();
        }
    }
}
