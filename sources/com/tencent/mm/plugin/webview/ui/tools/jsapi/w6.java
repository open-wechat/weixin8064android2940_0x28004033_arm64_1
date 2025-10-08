package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class w6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.n0 f175389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175390e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175391f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y0 f175392g;

    public w6(y0 y0Var, com.tencent.mm.plugin.webview.model.n0 n0Var, String str, gj4.y2 y2Var) {
        this.f175392g = y0Var;
        this.f175389d = n0Var;
        this.f175390e = str;
        this.f175391f = y2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this.f175389d);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().d(this.f175390e);
        this.f175392g.j5(this.f175391f, "downloadVoice:fail", null);
    }
}
