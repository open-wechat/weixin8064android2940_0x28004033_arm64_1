package com.tencent.mm.plugin.game.luggage;

import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f131446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f131447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuggageGameWebViewUI f131448f;

    public o0(LuggageGameWebViewUI luggageGameWebViewUI, View view, String str) {
        this.f131448f = luggageGameWebViewUI;
        this.f131446d = view;
        this.f131447e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        FrameLayout frameLayout = (FrameLayout) this.f131446d;
        LuggageGameWebViewUI luggageGameWebViewUI = this.f131448f;
        ConcurrentHashMap concurrentHashMap = luggageGameWebViewUI.f131088i;
        String str = this.f131447e;
        frameLayout.removeView((View) concurrentHashMap.get(str));
        luggageGameWebViewUI.f131088i.remove(str);
    }
}
