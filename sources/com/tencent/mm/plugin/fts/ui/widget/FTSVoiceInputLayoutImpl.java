package com.tencent.mm.plugin.fts.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.modelvoiceaddr.SceneVoiceInputAddrProxy;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes15.dex */
public class FTSVoiceInputLayoutImpl extends VoiceInputLayout {

    /* renamed from: x */
    public static final /* synthetic */ int f129876x = 0;

    /* renamed from: q */
    public View f129877q;

    /* renamed from: r */
    public TextView f129878r;

    /* renamed from: s */
    public f0 f129879s;

    /* renamed from: t */
    public boolean f129880t;

    /* renamed from: u */
    public boolean f129881u;

    /* renamed from: v */
    public final View.OnLongClickListener f129882v;

    /* renamed from: w */
    public final View.OnTouchListener f129883w;

    public FTSVoiceInputLayoutImpl(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f129880t = false;
        this.f129881u = false;
        this.f129882v = new l0(this);
        this.f129883w = new m0(this);
        m(context);
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.VoiceInputLayout
    public void e(boolean z16) {
        o(new o0(this));
    }

    public f0 getVoiceInputDrawable() {
        return this.f129879s;
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.VoiceInputLayout
    public void i(int i16) {
        o(new q0(this, i16));
    }

    @Override // com.tencent.mm.plugin.fts.ui.widget.VoiceInputLayout
    public void j() {
        o(new p0(this));
    }

    public void l(boolean z16, boolean z17) {
        int i16 = this.f129887f;
        e4 e4Var = this.f129894p;
        if (i16 == 1) {
            if (z16 || z17) {
                if (!z16 || z17) {
                    return;
                }
                f0 f0Var = this.f129879s;
                f0Var.f129927n = 2;
                f0Var.f129928o = 0;
                f0Var.invalidateSelf();
                return;
            }
            if (gp.b.C(getContext()) || gp.b.v(getContext()) || gp.b.e(getContext())) {
                j();
                return;
            }
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context context = getContext();
            ((g70.f) jVar).getClass();
            if (!pp4.u.d(context, "android.permission.RECORD_AUDIO", true)) {
                Activity activity = !(getContext() instanceof Activity) ? this.f129888g : (Activity) getContext();
                if (activity != null) {
                    ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(activity, new String[]{"android.permission.RECORD_AUDIO"}, 80, null, null);
                }
                m2.j("MicroMsg.VoiceInputLayout", "context = " + activity, null);
                return;
            }
            if (this.f129887f != 1) {
                return;
            }
            this.f129887f = 2;
            c1 c1Var = this.f129885d;
            if (c1Var != null) {
                g0 g0Var = (g0) c1Var;
                g0Var.f129931a = "";
                g0Var.f129932b = "";
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15490, 3, Long.valueOf(es2.p.f223687c), 1);
                j0 j0Var = g0Var.f129933c;
                j0Var.f129941c = true;
                j0Var.f129940b.d();
            }
            e4Var.c(50L, 50L);
            n(true);
            if (a3.q()) {
                ((l50.o) ((m50.i) bv4.n0.c(m50.i.class))).getClass();
                this.f129886e = new gw0.v();
            } else {
                ((l50.o) ((m50.i) bv4.n0.c(m50.i.class))).getClass();
                this.f129886e = SceneVoiceInputAddrProxy.getInstance();
            }
            this.f129886e.init(1, 8, new y0(this));
            this.f129886e.start();
            return;
        }
        if (i16 != 2) {
            if (!z16 && !z17) {
                d();
                return;
            }
            if (!z16 || z17) {
                return;
            }
            f0 f0Var2 = this.f129879s;
            f0Var2.f129927n = 2;
            f0Var2.f129928o = 0;
            f0Var2.invalidateSelf();
            return;
        }
        if (!z17) {
            if (i16 == 1 || i16 != 2) {
                return;
            }
            this.f129887f = 3;
            if (e4Var != null) {
                e4Var.d();
            }
            q3 q3Var = this.f129892n;
            q3Var.removeMessages(0);
            q3Var.sendEmptyMessageDelayed(0, this.f129889h);
            q3Var.sendEmptyMessageDelayed(1, this.f129890i);
            e(true);
            gw0.d dVar = this.f129886e;
            if (dVar != null) {
                dVar.stop(true);
                return;
            }
            return;
        }
        f0 f0Var3 = this.f129879s;
        f0Var3.f129927n = 2;
        f0Var3.f129928o = 0;
        f0Var3.invalidateSelf();
        d();
        b1 b1Var = this.f129891m;
        if (b1Var != null) {
            j0 j0Var2 = ((h0) b1Var).f129935a;
            Toast toast = j0Var2.f129948j;
            if (toast != null) {
                toast.cancel();
            }
            MMActivity mMActivity = j0Var2.f129939a;
            Toast toastMakeText = co.a.makeText(mMActivity, mMActivity.getResources().getString(R.string.fha), 0);
            j0Var2.f129948j = toastMakeText;
            toastMakeText.setGravity(17, 0, 0);
            j0Var2.f129948j.show();
            j0Var2.f129940b.c(true, false, "");
        }
    }

    public void m(Context context) {
        View viewInflate = View.inflate(context, R.layout.bd8, this);
        View viewFindViewById = viewInflate.findViewById(R.id.p71);
        this.f129877q = viewFindViewById;
        viewFindViewById.setLayerType(1, null);
        f0 f0Var = new f0(context);
        this.f129879s = f0Var;
        this.f129877q.setBackground(f0Var);
        this.f129877q.setEnabled(true);
        this.f129877q.setOnTouchListener(this.f129883w);
        this.f129877q.setOnLongClickListener(this.f129882v);
        this.f129878r = (TextView) viewInflate.findViewById(R.id.ggj);
        k(true);
        if (isInEditMode() || w4.s(a3.f181960a)) {
            return;
        }
        o(new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.widget.FTSVoiceInputLayoutImpl$$a
            @Override // java.lang.Runnable
            public final void run() {
                f0 f0Var2 = this.f129884d.f129879s;
                f0Var2.f129927n = 5;
                f0Var2.invalidateSelf();
            }
        });
        this.f129887f = 1;
        j();
        c1 c1Var = this.f129885d;
        if (c1Var != null) {
            ((g0) c1Var).a(12, -1, -1);
        }
    }

    public void n(boolean z16) {
        o(new n0(this, z16));
    }

    public final void o(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            x3.h(runnable);
        } else {
            runnable.run();
        }
    }

    public void setFTSVoiceDetectListener(r0 r0Var) {
        super.setVoiceDetectListener(r0Var);
    }

    public FTSVoiceInputLayoutImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f129880t = false;
        this.f129881u = false;
        this.f129882v = new l0(this);
        this.f129883w = new m0(this);
        m(context);
    }
}
