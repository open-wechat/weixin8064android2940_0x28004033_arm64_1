package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes3.dex */
public final class m30 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v30 f112475d;

    public m30(v30 v30Var) {
        this.f112475d = v30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v30 v30Var = this.f112475d;
        v30Var.f113382x.setVisibility(0);
        if (((zd2.w) v30Var.f113375q.P0(zd2.w.class)).B3()) {
            return;
        }
        v30Var.f113384z.setAlpha(1.0f);
    }
}
