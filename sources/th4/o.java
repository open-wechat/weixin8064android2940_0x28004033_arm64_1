package th4;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.websearch.webview.WebSearchWebView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import ti4.q;
import ti4.r;
import ti4.s;
import ti4.t;
import ti4.v;
import ti4.y;
import wq4.ae3;
import wq4.be3;
import wq4.ef0;
import wq4.xj5;

/* loaded from: classes9.dex */
public final class o implements p {

    /* renamed from: d */
    public final k f364623d;

    /* renamed from: e */
    public ef0 f364624e;

    /* renamed from: f */
    public final String f364625f;

    /* renamed from: g */
    public final View f364626g;

    /* renamed from: h */
    public final sh4.d f364627h;

    /* renamed from: i */
    public final sh4.h f364628i;

    /* renamed from: m */
    public final WebSearchWebView f364629m;

    /* renamed from: n */
    public final boolean f364630n;

    public o(k dialog, ef0 homeContext, oq.l listener, View dialogView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        kotlin.jvm.internal.o.g(dialogView, "dialogView");
        this.f364623d = dialog;
        this.f364624e = homeContext;
        this.f364625f = "MicroMsg.WebSearch.EmojiSearchMoreTab";
        this.f364626g = dialogView.findViewById(R.id.jrs);
        View viewFindViewById = dialogView.findViewById(R.id.js2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        sh4.d dVar = new sh4.d(this);
        this.f364627h = dVar;
        this.f364628i = new sh4.h(this);
        WebSearchWebView webSearchWebView = new WebSearchWebView(I());
        this.f364629m = webSearchWebView;
        webSearchWebView.U0(new q(), new r(6));
        boolean z16 = this.f364624e.f398162s == 1;
        this.f364630n = z16;
        if (z16) {
            m2.j("MicroMsg.WebSearch.EmojiSearchMoreTab", "init: forceDarkMode", null);
            webSearchWebView.setBackgroundColor(0);
            webSearchWebView.getBackground().setAlpha(0);
            webSearchWebView.getSettings().B(2);
        }
        webSearchWebView.addJavascriptInterface(dVar, "emojiWebSearchJSApi");
        frameLayout.addView(webSearchWebView);
    }

    @Override // ti4.n
    public void D4(String query, boolean z16) {
        kotlin.jvm.internal.o.g(query, "query");
    }

    @Override // th4.p
    public void D5(ef0 moreContext) {
        kotlin.jvm.internal.o.g(moreContext, "moreContext");
        m2.j(this.f364625f, "start to load url %s", this.f364624e.f398153g);
        this.f364629m.loadUrl(this.f364624e.f398153g);
        View view = this.f364626g;
        if (view.getX() == 0.0f) {
            view.setX(is4.a.B(I()));
        }
        view.animate().translationX(0.0f).setStartDelay(200L).setDuration(300L).start();
        View view2 = this.f364626g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/websearch/emojisearch/ui/EmojiSearchMoreTab", "startMoreTab", "(Lcom/tencent/mm/protocal/protobuf/EmojiSearchHomeContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/websearch/emojisearch/ui/EmojiSearchMoreTab", "startMoreTab", "(Lcom/tencent/mm/protocal/protobuf/EmojiSearchHomeContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // th4.p
    public void E(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f364623d.x(id6);
    }

    @Override // ti4.o
    public Context I() {
        Context context = this.f364623d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // th4.p
    public void a6(xj5 emoticon, ae3 request, byte[] bArr) {
        kotlin.jvm.internal.o.g(emoticon, "emoticon");
        kotlin.jvm.internal.o.g(request, "request");
        this.f364623d.y(emoticon, request, bArr);
    }

    @Override // ti4.o
    public ti4.l c() {
        return this.f364627h;
    }

    @Override // ti4.o
    public ti4.a d() {
        return this.f364628i;
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return this.f364629m;
    }

    @Override // ti4.o
    public void hideVKB() {
    }

    @Override // ti4.o
    public Object o4() {
        return this.f364624e;
    }

    @Override // ti4.o
    public void showVKB() {
    }

    @Override // th4.p
    public void u5(be3 shareContent, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        this.f364623d.w(shareContent, str);
    }

    @Override // ti4.m, ti4.o
    public t c() {
        return this.f364627h;
    }

    @Override // ti4.m, ti4.o
    public s d() {
        return this.f364628i;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public y c() {
        return this.f364627h;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public v d() {
        return this.f364628i;
    }

    @Override // th4.p, ti4.n, ti4.m, ti4.o
    public sh4.d c() {
        return this.f364627h;
    }

    @Override // th4.p, ti4.n, ti4.m, ti4.o
    public sh4.h d() {
        return this.f364628i;
    }
}
