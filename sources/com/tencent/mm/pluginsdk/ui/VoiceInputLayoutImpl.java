package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.plugin.report.kvdata.log_13905;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes13.dex */
public class VoiceInputLayoutImpl extends VoiceInputLayout {

    /* renamed from: r, reason: collision with root package name */
    public View f179573r;

    /* renamed from: s, reason: collision with root package name */
    public k3 f179574s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f179575t;

    /* renamed from: u, reason: collision with root package name */
    public long f179576u;

    /* renamed from: v, reason: collision with root package name */
    public final View.OnLongClickListener f179577v;

    /* renamed from: w, reason: collision with root package name */
    public final View.OnTouchListener f179578w;

    public VoiceInputLayoutImpl(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179575t = false;
        this.f179577v = new z3(this);
        this.f179578w = new a4(this);
        j(context);
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void d(boolean z16) throws IllegalAccessException, IllegalArgumentException {
        if (!z16) {
            k(17, false);
        }
        l(new d4(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void e(int i16) {
        l(new f4(this, i16));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void f() {
        l(new e4(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void g(boolean z16) {
        l(new c4(this, z16));
    }

    public void i(boolean z16, boolean z17) {
        int i16 = this.f179565g;
        if (i16 == 1) {
            if (z16 || z17) {
                if (!z16 || z17) {
                    return;
                }
                k(4, this.f179575t);
                k(this.f179565g, this.f179575t);
                this.f179574s.b();
                return;
            }
            int iO = n8.e().o();
            if (iO == 4 || iO == 6) {
                b(true);
                return;
            }
            l(new b4(this));
            this.f179565g = 1;
            f();
            y3 y3Var = this.f179562d;
            if (y3Var != null) {
                y3Var.g(12, -1, -1);
                return;
            }
            return;
        }
        if (i16 != 2) {
            if (!z16 && !z17) {
                k(i16, this.f179575t);
                a();
                return;
            } else {
                if (!z16 || z17) {
                    return;
                }
                k(4, this.f179575t);
                k(this.f179565g, this.f179575t);
                this.f179574s.b();
                return;
            }
        }
        if (!z17) {
            if (z16) {
                k(4, this.f179575t);
            }
            k(this.f179565g, this.f179575t);
            c();
            return;
        }
        this.f179574s.b();
        a();
        x3 x3Var = this.f179569n;
        if (x3Var != null) {
            x3Var.a(true);
        }
        k(5, this.f179575t);
    }

    public void j(Context context) {
        View viewFindViewById = View.inflate(context, R.layout.d4b, this).findViewById(R.id.f43746p71);
        this.f179573r = viewFindViewById;
        viewFindViewById.setLayerType(1, null);
        k3 k3Var = new k3(context);
        this.f179574s = k3Var;
        this.f179573r.setBackground(k3Var);
        this.f179573r.setEnabled(true);
        this.f179573r.setOnTouchListener(this.f179578w);
        this.f179573r.setOnLongClickListener(this.f179577v);
        h(true);
        if (isInEditMode()) {
            return;
        }
        int iO = n8.e().o();
        if (iO == 4 || iO == 6) {
            return;
        }
        l(new b4(this));
        this.f179565g = 1;
        f();
        y3 y3Var = this.f179562d;
        if (y3Var != null) {
            y3Var.g(12, -1, -1);
        }
    }

    public final void k(int i16, boolean z16) throws IllegalAccessException, IllegalArgumentException {
        log_13905 log_13905Var = new log_13905();
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        if (!z16) {
            voiceInputBehavior.click = i16;
        } else if (this.f179564f) {
            voiceInputBehavior.fullScreenVoiceLongClick = i16;
            if (i16 != 4 && this.f179575t) {
                long j16 = this.f179576u;
                if (j16 != 0) {
                    boolean z17 = x8.f182599a;
                    voiceInputBehavior.fullScreenVoiceLongClickTime = SystemClock.elapsedRealtime() - j16;
                }
            }
        } else {
            voiceInputBehavior.longClick = i16;
            if (i16 != 4 && this.f179575t) {
                long j17 = this.f179576u;
                if (j17 != 0) {
                    boolean z18 = x8.f182599a;
                    voiceInputBehavior.longClickTime = SystemClock.elapsedRealtime() - j17;
                }
            }
        }
        log_13905Var.viOp_ = voiceInputBehavior;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13905, log_13905Var, false, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputLayoutImp", "report cancel = %s send = %s click = %s longClick = %s longClickTime = %s textClick = %s textChangeCount = %s textChangeTime = %s textChangeReturn = %s voiceInputTime = %s fail = %s clear = %s smileIconClick = %s voiceIconClick = %s fullScreenVoiceLongClick = %s fullScreenVoiceLongClickTime = %s", Integer.valueOf(voiceInputBehavior.cancel), Integer.valueOf(voiceInputBehavior.send), Integer.valueOf(voiceInputBehavior.click), Integer.valueOf(voiceInputBehavior.longClick), Long.valueOf(voiceInputBehavior.longClickTime), Integer.valueOf(voiceInputBehavior.textClick), Integer.valueOf(voiceInputBehavior.textChangeCount), Long.valueOf(voiceInputBehavior.textChangeTime), Integer.valueOf(voiceInputBehavior.textChangeReturn), Long.valueOf(voiceInputBehavior.voiceInputTime), Integer.valueOf(voiceInputBehavior.fail), Integer.valueOf(voiceInputBehavior.clear), Integer.valueOf(voiceInputBehavior.smileIconClick), Integer.valueOf(voiceInputBehavior.voiceIconClick), Integer.valueOf(voiceInputBehavior.fullScreenVoiceLongClick), Long.valueOf(voiceInputBehavior.fullScreenVoiceLongClickTime));
    }

    public final void l(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        } else {
            runnable.run();
        }
    }

    public VoiceInputLayoutImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179575t = false;
        this.f179577v = new z3(this);
        this.f179578w = new a4(this);
        j(context);
    }
}
