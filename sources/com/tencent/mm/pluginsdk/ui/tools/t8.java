package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class t8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f181444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u8 f181445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f181446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f181447g;

    public t8(boolean z16, u8 u8Var, String str, String str2) {
        this.f181444d = z16;
        this.f181445e = u8Var;
        this.f181446f = str;
        this.f181447g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f181444d;
        String str = this.f181447g;
        String str2 = this.f181446f;
        u8 u8Var = this.f181445e;
        if (z16) {
            u8Var.evaluateJavascript("javascript:document.getElementById('_edw_iframe_').src = '" + str2 + "' + " + str, null);
            return;
        }
        u8Var.evaluateJavascript("javascript:console.log('" + str2 + "' + " + str + ")", null);
    }
}
