package com.tencent.mm.modelvoiceaddr.ui;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.contact.ChatroomContactUI;
import com.tencent.mm.ui.contact.v0;
import com.tencent.mm.ui.contact.w0;
import com.tencent.mm.ui.tools.v2;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import iw0.a;
import iw0.k;
import iw0.l;
import iw0.o;
import iw0.p;
import iw0.q;
import iw0.r;
import java.io.IOException;
import m50.j;
import mf1.h;
import nf1.f;
import sn.g;

/* loaded from: classes13.dex */
public class VoiceSearchLayout extends LinearLayout {

    /* renamed from: t */
    public static final int[] f67634t = {R.drawable.bpg, R.drawable.bph, R.drawable.bpi, R.drawable.bpj, R.drawable.box, R.drawable.boy, R.drawable.boz, R.drawable.bp0, R.drawable.bp1, R.drawable.bp2, R.drawable.bp3, R.drawable.bp4, R.drawable.bp5, R.drawable.bp6};

    /* renamed from: u */
    public static final int[] f67635u = {R.drawable.bpg, R.drawable.bpg, R.drawable.bpg, R.drawable.bph, R.drawable.bpi, R.drawable.bph, R.drawable.bpg, R.drawable.bpj, R.drawable.bpg, R.drawable.bpg};

    /* renamed from: v */
    public static final int[] f67636v = {R.drawable.bp7, R.drawable.bpf, R.drawable.bpf, R.drawable.bpf, R.drawable.bp7};

    /* renamed from: d */
    public View f67637d;

    /* renamed from: e */
    public o f67638e;

    /* renamed from: f */
    public WeImageButton f67639f;

    /* renamed from: g */
    public boolean f67640g;

    /* renamed from: h */
    public boolean f67641h;

    /* renamed from: i */
    public p f67642i;

    /* renamed from: m */
    public View f67643m;

    /* renamed from: n */
    public gw0.p f67644n;

    /* renamed from: o */
    public int f67645o;

    /* renamed from: p */
    public int f67646p;

    /* renamed from: q */
    public int f67647q;

    /* renamed from: r */
    public int f67648r;

    /* renamed from: s */
    public final e4 f67649s;

    public VoiceSearchLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f67637d = null;
        this.f67638e = null;
        this.f67640g = false;
        this.f67641h = false;
        this.f67645o = 0;
        this.f67646p = 0;
        this.f67647q = 0;
        this.f67648r = 0;
        this.f67649s = new e4(new k(this), true);
        d(context);
    }

    public static void a(VoiceSearchLayout voiceSearchLayout) {
        voiceSearchLayout.f67641h = true;
        voiceSearchLayout.setSearchStartBtnView(true);
    }

    public void setAmpImage(int i16) {
        WeImageButton weImageButton = this.f67639f;
        if (weImageButton != null) {
            weImageButton.setBackgroundResource(i16);
        }
    }

    private void setSearchStartBtnView(boolean z16) {
        if (!z16) {
            this.f67639f.setBackgroundResource(R.drawable.bow);
            return;
        }
        this.f67639f.setBackgroundResource(R.drawable.b9j);
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f67639f.getBackground();
        if (animationDrawable != null) {
            animationDrawable.start();
        }
    }

    public void c() {
        if (this.f67640g) {
            this.f67640g = false;
            o oVar = this.f67638e;
            if (oVar != null) {
                g0 g0Var = g0.INSTANCE;
                r rVar = ((q) oVar).f273173a;
                g0Var.c(10453, Integer.valueOf(rVar.f273175s), 4);
                v2 v2Var = rVar.f197215h;
                if (v2Var != null) {
                    v2Var.setEditTextEnabled(true);
                    rVar.f197215h.setStatusBtnEnabled(true);
                }
                j jVar = rVar.f273177u;
                if (jVar != null) {
                    jVar.y2();
                }
            }
        }
        f();
        if (getVisibility() == 0) {
            setVisibility(8);
        }
        m mVarC = n0.c(f.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h jVar2 = ((f) mVarC).f310834e;
        if (jVar2 == null) {
            jVar2 = new mf1.j();
            m mVarC2 = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((f) mVarC2).f310834e = jVar2;
            m mVarC3 = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((f) mVarC3).f310836g[0] = "music";
        }
        jVar2.c().setStreamMute(3, false);
        gw0.p pVar = this.f67644n;
        if (pVar != null) {
            pVar.f256569m = null;
            pVar.b();
        }
        e4 e4Var = this.f67649s;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    public final void d(Context context) {
        View viewInflate = View.inflate(context, R.layout.d4l, this);
        this.f67637d = viewInflate;
        this.f67639f = (WeImageButton) viewInflate.findViewById(R.id.p71);
        this.f67643m = this.f67637d.findViewById(R.id.p6z);
        setSearchStartBtnView(false);
        f();
    }

    public final void e(boolean z16, a aVar) throws IllegalStateException, IOException {
        if (z16) {
            m mVarC = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            h jVar = ((f) mVarC).f310834e;
            if (jVar == null) {
                jVar = new mf1.j();
                m mVarC2 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((f) mVarC2).f310834e = jVar;
                m mVarC3 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                ((f) mVarC3).f310836g[0] = "music";
            }
            jVar.c().setStreamMute(3, true);
        } else {
            m mVarC4 = n0.c(f.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            h jVar2 = ((f) mVarC4).f310834e;
            if (jVar2 == null) {
                jVar2 = new mf1.j();
                m mVarC5 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                ((f) mVarC5).f310834e = jVar2;
                m mVarC6 = n0.c(f.class);
                kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                ((f) mVarC6).f310836g[0] = "music";
            }
            jVar2.c().setStreamMute(3, false);
        }
        g gVar = new g();
        try {
            if (z16) {
                gVar.setDataSource(getContext(), Uri.parse("android.resource://" + getContext().getPackageName() + "/2131691833"));
            } else {
                gVar.setDataSource(getContext(), Uri.parse("android.resource://" + getContext().getPackageName() + "/2131691800"));
            }
            gVar.setAudioStreamType(5);
            gVar.setOnCompletionListener(new l(this, aVar));
            gVar.setOnErrorListener(new iw0.m(this, aVar));
            gVar.prepare();
            gVar.setLooping(false);
            gVar.start();
        } catch (Exception e16) {
            m2.n("MicroMsg.VoiceSearchLayout", e16, "", new Object[0]);
            gVar.release();
        }
    }

    public void f() {
        setSearchStartBtnView(false);
        this.f67640g = false;
        this.f67641h = false;
        this.f67639f.setBackgroundResource(R.drawable.bow);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f67641h || !this.f67640g) {
            return true;
        }
        c();
        this.f67640g = false;
        return true;
    }

    public void setOnSearchListener(o oVar) {
        this.f67638e = oVar;
    }

    public void setOnVisibleChangeListener(p pVar) {
        this.f67642i = pVar;
    }

    public void setTopMargin(int i16) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f67643m.getLayoutParams();
        layoutParams.topMargin = i16;
        this.f67643m.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        if (super.getVisibility() != i16) {
            startAnimation(i16 == 8 ? AnimationUtils.loadAnimation(getContext(), R.anim.bd) : AnimationUtils.loadAnimation(getContext(), R.anim.bc));
            super.setVisibility(i16);
            p pVar = this.f67642i;
            if (pVar != null) {
                w0 w0Var = (w0) pVar;
                if (i16 == 0) {
                    ChatroomContactUI chatroomContactUI = w0Var.f194280a;
                    if (chatroomContactUI.f193409e.getFirstVisiblePosition() > 0) {
                        chatroomContactUI.f193409e.post(new v0(w0Var));
                    }
                }
            }
        }
    }

    public VoiceSearchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f67637d = null;
        this.f67638e = null;
        this.f67640g = false;
        this.f67641h = false;
        this.f67645o = 0;
        this.f67646p = 0;
        this.f67647q = 0;
        this.f67648r = 0;
        this.f67649s = new e4(new k(this), true);
        d(context);
    }

    public VoiceSearchLayout(Context context) {
        super(context);
        this.f67637d = null;
        this.f67638e = null;
        this.f67640g = false;
        this.f67641h = false;
        this.f67645o = 0;
        this.f67646p = 0;
        this.f67647q = 0;
        this.f67648r = 0;
        this.f67649s = new e4(new k(this), true);
        d(context);
    }
}
