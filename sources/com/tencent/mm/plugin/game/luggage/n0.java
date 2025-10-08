package com.tencent.mm.plugin.game.luggage;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f131441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f131442e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f131443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131444g;

    public n0(LuggageGameWebViewUI luggageGameWebViewUI, View view, View view2, String str) {
        this.f131444g = luggageGameWebViewUI;
        this.f131441d = view;
        this.f131442e = view2;
        this.f131443f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        FrameLayout frameLayout = (FrameLayout) this.f131441d;
        View view = this.f131442e;
        frameLayout.addView(view);
        this.f131444g.f131088i.put(this.f131443f, view);
    }
}
