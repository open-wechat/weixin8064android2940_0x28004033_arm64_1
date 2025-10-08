package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes9.dex */
public class MainUIView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f194445d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f194446e;

    /* renamed from: f, reason: collision with root package name */
    public volatile long f194447f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f194448g;

    /* renamed from: h, reason: collision with root package name */
    public volatile long f194449h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f194450i;

    public MainUIView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f194445d = new com.tencent.mm.sdk.platformtools.q3(Looper.myLooper());
        this.f194446e = false;
        this.f194447f = 0L;
        this.f194448g = false;
        this.f194449h = 800L;
        this.f194450i = new k7(this);
    }

    public final void a() {
        synchronized (this) {
            boolean z16 = this.f194448g;
            this.f194448g = false;
            this.f194446e = false;
            this.f194447f = 0L;
            this.f194445d.removeCallbacks(this.f194450i);
            if (z16) {
                this.f194445d.postAtFrontOfQueue(new l7(this));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUIView", "Resume requestLayout() suspend.", null);
    }

    @Override // android.widget.RelativeLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        boolean z16 = false;
        if (this.f194446e) {
            synchronized (this) {
                if (this.f194446e) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f194447f;
                    if (jCurrentTimeMillis > 0 && jCurrentTimeMillis <= this.f194449h) {
                        z16 = true;
                    }
                }
            }
        }
        if (!z16) {
            super.requestLayout();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainUIView", "Suspend a layout request.", null);
        synchronized (this) {
            this.f194448g = true;
        }
    }

    public MainUIView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f194445d = new com.tencent.mm.sdk.platformtools.q3(Looper.myLooper());
        this.f194446e = false;
        this.f194447f = 0L;
        this.f194448g = false;
        this.f194449h = 800L;
        this.f194450i = new k7(this);
    }
}
