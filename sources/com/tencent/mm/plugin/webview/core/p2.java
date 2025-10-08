package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.vfs.r6;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f171876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(c3 c3Var) {
        super(0);
        this.f171876d = c3Var;
    }

    @Override // di5.a
    public Object invoke() {
        HashSet hashSet = new HashSet();
        hashSet.add("file:///android_asset/");
        String strH = vj0.b.h();
        hashSet.add("file://".concat(((ni4.b) com.tencent.mm.plugin.websearch.o1.f(0)).o()));
        hashSet.add("file://" + com.tencent.mm.plugin.websearch.o1.f(3).l());
        hashSet.add("file://" + com.tencent.mm.plugin.websearch.o1.f(4).h());
        hashSet.add("file://" + com.tencent.mm.plugin.websearch.o1.f(8).h());
        hashSet.add("file://" + com.tencent.mm.plugin.websearch.o1.f(11).h());
        r6 r6Var = new r6(strH, "emoji/res");
        hashSet.add("file://" + r6Var.o());
        r6 r6Var2 = new r6(vj0.b.D(), "emoji/res");
        hashSet.add("file://" + r6Var2.o());
        c3 c3Var = this.f171876d;
        com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "add webview UI FILE URL WHITE LIST data: %s sdcard:%s", r6Var.o(), r6Var2.o());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "albie: WebViewUI white list path : " + str, null);
        }
        return hashSet;
    }
}
