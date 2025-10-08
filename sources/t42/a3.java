package t42;

import android.view.View;

/* loaded from: classes2.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b52.h f360751d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360752e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f360753f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f360754g;

    public a3(b52.h hVar, c75.s0 s0Var, View view, String str) {
        this.f360751d = hVar;
        this.f360752e = s0Var;
        this.f360753f = view;
        this.f360754g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((j3) this.f360751d).H(this.f360752e, this.f360753f, true, this.f360754g);
    }
}
