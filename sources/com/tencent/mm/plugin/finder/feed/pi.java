package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class pi implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ dj f102878d;

    /* renamed from: e */
    public final /* synthetic */ TextView f102879e;

    /* renamed from: f */
    public final /* synthetic */ int f102880f;

    /* renamed from: g */
    public final /* synthetic */ sf2.r1 f102881g;

    /* renamed from: h */
    public final /* synthetic */ Context f102882h;

    /* renamed from: i */
    public final /* synthetic */ di5.a f102883i;

    /* renamed from: m */
    public final /* synthetic */ boolean f102884m;

    public pi(dj djVar, TextView textView, int i16, sf2.r1 r1Var, Context context, di5.a aVar, boolean z16) {
        this.f102878d = djVar;
        this.f102879e = textView;
        this.f102880f = i16;
        this.f102881g = r1Var;
        this.f102882h = context;
        this.f102883i = aVar;
        this.f102884m = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah0.v.V(new oi(this.f102878d, this.f102879e, this.f102880f, this.f102881g, this.f102882h, this.f102883i, this.f102884m));
    }
}
