package com.tencent.mm.plugin.luckymoney.ui.voice;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.e1;
import com.tencent.mm.plugin.luckymoney.ui.jo;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import ho4.j0;
import i23.f;
import i23.g;
import i23.h;
import i23.l;
import i23.m;
import wk.d;

/* loaded from: classes13.dex */
public class LuckyMoneyVoiceLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f138943d;

    /* renamed from: e, reason: collision with root package name */
    public jo f138944e;

    /* renamed from: f, reason: collision with root package name */
    public d f138945f;

    /* renamed from: g, reason: collision with root package name */
    public j0 f138946g;

    /* renamed from: h, reason: collision with root package name */
    public String f138947h;

    /* renamed from: i, reason: collision with root package name */
    public long f138948i;

    /* renamed from: m, reason: collision with root package name */
    public long f138949m;

    /* renamed from: n, reason: collision with root package name */
    public int f138950n;

    /* renamed from: o, reason: collision with root package name */
    public final View.OnLongClickListener f138951o;

    /* renamed from: p, reason: collision with root package name */
    public final e1 f138952p;

    /* renamed from: q, reason: collision with root package name */
    public final View.OnTouchListener f138953q;

    /* renamed from: r, reason: collision with root package name */
    public final e4 f138954r;

    /* renamed from: s, reason: collision with root package name */
    public final e4 f138955s;

    public LuckyMoneyVoiceLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f138945f = null;
        this.f138947h = "";
        this.f138950n = 1;
        this.f138951o = new f(this);
        this.f138952p = new g(this);
        this.f138953q = new h(this);
        this.f138954r = new e4(new l(this), true);
        this.f138955s = new e4(new m(this), true);
        a(context);
    }

    public void a(Context context) {
        View viewFindViewById = View.inflate(context, R.layout.bv_, this).findViewById(R.id.f43748p73);
        this.f138943d = viewFindViewById;
        viewFindViewById.setLayerType(1, null);
        jo joVar = new jo(context);
        this.f138944e = joVar;
        this.f138943d.setBackground(joVar);
        this.f138943d.setEnabled(true);
        this.f138943d.setOnTouchListener(this.f138953q);
        this.f138943d.setOnLongClickListener(this.f138951o);
    }

    public final void b(Runnable runnable) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            x3.h(runnable);
        } else {
            runnable.run();
        }
    }

    public long getUseTime() {
        return this.f138949m;
    }

    public LuckyMoneyVoiceLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f138945f = null;
        this.f138947h = "";
        this.f138950n = 1;
        this.f138951o = new f(this);
        this.f138952p = new g(this);
        this.f138953q = new h(this);
        this.f138954r = new e4(new l(this), true);
        this.f138955s = new e4(new m(this), true);
        a(context);
    }
}
