package com.tencent.mm.plugin.music.ui;

import android.view.View;

/* loaded from: classes9.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f141956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f141957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f141958f;

    public q(w wVar, int i16, long j16) {
        this.f141958f = wVar;
        this.f141956d = i16;
        this.f141957e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = (View) this.f141958f.f142034m.get(Integer.valueOf(this.f141956d));
        if (view != null) {
            ((v) view.getTag()).f141981i.setCurrentTime(this.f141957e);
        }
    }
}
