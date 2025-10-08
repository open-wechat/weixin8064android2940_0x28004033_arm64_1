package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172552d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f172553e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f172554f;

    public o1(e0 e0Var, String str, int i16) {
        this.f172554f = e0Var;
        this.f172552d = str;
        this.f172553e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f172554f;
        if (e0Var.f172155t != null) {
            String str = this.f172552d;
            if (!x8.K0(str)) {
                e0Var.f172155t.setTitleText(str);
            }
            int i16 = this.f172553e;
            if (i16 != 0) {
                e0Var.f172155t.setTitleColor(i16);
            }
        }
    }
}
