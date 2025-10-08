package com.tencent.mm.plugin.topstory.ui.home;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.util.HashMap;
import wq4.x96;

/* loaded from: classes9.dex */
public class m2 {

    /* renamed from: a, reason: collision with root package name */
    public x96 f165060a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.plugin.topstory.ui.webview.j f165061b;

    /* renamed from: c, reason: collision with root package name */
    public WebSearchWebView f165062c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.topstory.ui.webview.l f165063d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f165064e = false;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f165065f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f165066g = new HashMap();

    public synchronized void a(int i16, String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "addNegDocId begin: %s, %s", Integer.valueOf(i16), str);
        ot4.d.b(new l2(this, i16, str), "addNegDocId");
    }

    public void b(j jVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "attachWebViewToActivity %s", Integer.valueOf(jVar.hashCode()));
        com.tencent.mm.plugin.topstory.ui.webview.j jVar2 = this.f165061b;
        WebSearchWebView webSearchWebView = this.f165062c;
        com.tencent.mm.plugin.topstory.ui.webview.l lVar = this.f165063d;
        x96 x96Var = this.f165060a;
        jVar.f165008h = jVar2;
        jVar.f165009i = webSearchWebView;
        jVar.f165011m = lVar;
        lVar.f381850a = jVar;
        jVar.f165006f = x96Var;
        jVar2.f364784d = jVar;
        rg0.j1.d().a(2582, jVar2.f165234n);
        rg0.j1.d().a(2802, jVar2.f165233m);
        rg0.j1.d().a(2906, jVar2.f165232i);
        jVar.f165007g.addView(jVar.f165009i, new FrameLayout.LayoutParams(-1, -1));
        jVar.f165009i.setOverScrollMode(0);
        this.f165061b = null;
        this.f165062c = null;
        this.f165063d = null;
        this.f165060a = null;
        this.f165064e = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(wq4.x96 r19, boolean r20, java.util.LinkedList r21) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.home.m2.c(wq4.x96, boolean, java.util.LinkedList):void");
    }

    public void d(int i16, String str) {
        this.f165066g.put(Integer.valueOf(i16), str);
        try {
            byte[] bytes = str.getBytes(ProtocolPackage.ServerEncoding);
            z7 z7VarA = z7.a(h94.b0.h());
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            w6.S(h94.b0.h() + i16, bytes);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "putNegDataCache write data key: %d length: %d", Integer.valueOf(i16), Integer.valueOf(bytes.length));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryWebViewMgr", e16, "putNegDataCache", new Object[0]);
        }
    }
}
