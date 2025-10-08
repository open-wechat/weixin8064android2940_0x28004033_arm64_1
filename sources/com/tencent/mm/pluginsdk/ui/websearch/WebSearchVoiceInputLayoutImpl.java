package com.tencent.mm.pluginsdk.ui.websearch;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;
import com.tencent.mm.pluginsdk.ui.k3;
import com.tencent.mm.pluginsdk.ui.x3;
import com.tencent.mm.pluginsdk.ui.y3;
import nt0.n8;

/* loaded from: classes13.dex */
public class WebSearchVoiceInputLayoutImpl extends VoiceInputLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f181583w = 0;

    /* renamed from: r, reason: collision with root package name */
    public View f181584r;

    /* renamed from: s, reason: collision with root package name */
    public k3 f181585s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f181586t;

    /* renamed from: u, reason: collision with root package name */
    public final View.OnLongClickListener f181587u;

    /* renamed from: v, reason: collision with root package name */
    public final View.OnTouchListener f181588v;

    public WebSearchVoiceInputLayoutImpl(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f181586t = false;
        this.f181587u = new a(this);
        this.f181588v = new b(this);
        j(context);
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void d(boolean z16) {
        k(new e(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void e(int i16) {
        k(new g(this, i16));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void f() {
        k(new f(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.VoiceInputLayout
    public void g(boolean z16) {
        k(new d(this, z16));
    }

    public void i(boolean z16, boolean z17) {
        int i16 = this.f179565g;
        if (i16 == 1) {
            if (z16 || z17) {
                if (!z16 || z17) {
                    return;
                }
                this.f181585s.b();
                return;
            }
            int iO = n8.e().o();
            if (iO == 4 || iO == 6) {
                b(true);
                return;
            }
            k(new c(this));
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
                a();
                return;
            } else {
                if (!z16 || z17) {
                    return;
                }
                this.f181585s.b();
                return;
            }
        }
        if (!z17) {
            c();
            return;
        }
        this.f181585s.b();
        a();
        x3 x3Var = this.f179569n;
        if (x3Var != null) {
            x3Var.a(true);
        }
    }

    public void j(Context context) {
        View viewFindViewById = View.inflate(context, R.layout.d4b, this).findViewById(R.id.f43746p71);
        this.f181584r = viewFindViewById;
        viewFindViewById.setLayerType(1, null);
        k3 k3Var = new k3(context);
        this.f181585s = k3Var;
        this.f181584r.setBackground(k3Var);
        this.f181584r.setEnabled(true);
        this.f181584r.setOnTouchListener(this.f181588v);
        this.f181584r.setOnLongClickListener(this.f181587u);
        h(true);
        if (isInEditMode()) {
            return;
        }
        int iO = n8.e().o();
        if (iO == 4 || iO == 6) {
            return;
        }
        k(new c(this));
        this.f179565g = 1;
        f();
        y3 y3Var = this.f179562d;
        if (y3Var != null) {
            y3Var.g(12, -1, -1);
        }
    }

    public final void k(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        } else {
            runnable.run();
        }
    }

    public WebSearchVoiceInputLayoutImpl(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f181586t = false;
        this.f181587u = new a(this);
        this.f181588v = new b(this);
        j(context);
    }
}
