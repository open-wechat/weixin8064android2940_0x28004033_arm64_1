package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes10.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ChatFooterPanel f135070a;

    /* renamed from: b, reason: collision with root package name */
    public final long f135071b;

    /* renamed from: c, reason: collision with root package name */
    public final long f135072c;

    public i(ChatFooterPanel emoticonPanel, long j16, long j17) {
        kotlin.jvm.internal.o.g(emoticonPanel, "emoticonPanel");
        this.f135070a = emoticonPanel;
        this.f135071b = j16;
        this.f135072c = j17;
    }

    public static final void a(i iVar, String str, lf0.g gVar) {
        iVar.getClass();
        lf0.g gVar2 = new lf0.g();
        gVar2.h("type", str);
        gVar2.h("data", gVar);
        LiteAppCenter.publishGlobalEvent(iVar.f135071b, iVar.f135072c, "emoticon.itemSelect", gVar2);
    }

    public final Context b() {
        Object uICallback = LiteAppCenter.getUICallback(this.f135071b);
        if (uICallback == null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            return context;
        }
        if (uICallback instanceof Activity) {
            return (Context) uICallback;
        }
        if (uICallback instanceof Fragment) {
            Activity activity = ((Fragment) uICallback).getActivity();
            kotlin.jvm.internal.o.d(activity);
            return activity;
        }
        Context context2 = ((View) uICallback).getContext();
        kotlin.jvm.internal.o.d(context2);
        return context2;
    }

    public final void c(double d16, double d17, double d18) {
        lf0.g gVar = new lf0.g();
        gVar.n("originHeight", d16);
        gVar.n("nextHeight", d17);
        gVar.n("animateDuration", d18);
        LiteAppCenter.publishGlobalEvent(this.f135071b, this.f135072c, "emoticon.heightAnimateChange", gVar);
    }

    public final void d() {
        this.f135070a.animate().translationY(r0.getHeight()).withEndAction(new e(this)).setDuration(300L).start();
        c(is4.a.c(b(), r0.getHeight()), 0.0d, 0.3d);
    }
}
