package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f132795d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameTabData2.TabItem f132796e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f132797f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f132798g;

    public a1(c1 c1Var, b1 b1Var, GameTabData2.TabItem tabItem, String str) {
        this.f132798g = c1Var;
        this.f132795d = b1Var;
        this.f132796e = tabItem;
        this.f132797f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = this.f132798g;
        String str = c1Var.f132812f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        c1Var.k(this.f132795d, this.f132796e, str.equalsIgnoreCase(this.f132797f), c1Var.f132813g);
    }
}
