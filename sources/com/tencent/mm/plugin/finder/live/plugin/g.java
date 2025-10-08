package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes3.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f106686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f106687f;

    public g(View view, String str, i iVar) {
        this.f106685d = view;
        this.f106686e = str;
        this.f106687f = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f106685d;
        int i16 = ah0.v.q(view).bottom;
        com.tencent.mm.sdk.platformtools.m2.j("notify2ChangeCommentHeight", "[notify2CHangeCommentHeight] tag = " + this.f106686e + ", bottom = " + i16 + " view: " + view, null);
        ((zd2.t4) this.f106687f.P0(zd2.t4.class)).A.setValue(Integer.valueOf(i16));
    }
}
