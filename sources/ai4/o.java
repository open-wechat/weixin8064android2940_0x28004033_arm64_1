package ai4;

import android.content.Context;
import android.graphics.Bitmap;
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
import wq4.be3;
import wq4.u66;

/* loaded from: classes9.dex */
public final class o implements b {

    /* renamed from: d */
    public final l f3697d;

    /* renamed from: e */
    public u66 f3698e;

    /* renamed from: f */
    public final String f3699f;

    /* renamed from: g */
    public final View f3700g;

    /* renamed from: h */
    public final zh4.a f3701h;

    /* renamed from: i */
    public final zh4.e f3702i;

    /* renamed from: m */
    public final WebSearchWebView f3703m;

    public o(l dialog, u66 homeContext, a listener, View dialogView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        kotlin.jvm.internal.o.g(dialogView, "dialogView");
        this.f3697d = dialog;
        this.f3698e = homeContext;
        this.f3699f = "MicroMsg.WebSearch.TagSearchMoreTab";
        this.f3700g = dialogView.findViewById(R.id.jrs);
        View viewFindViewById = dialogView.findViewById(R.id.js2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        zh4.a aVar = new zh4.a(this);
        this.f3701h = aVar;
        this.f3702i = new zh4.e(this);
        WebSearchWebView webSearchWebView = new WebSearchWebView(I());
        this.f3703m = webSearchWebView;
        webSearchWebView.U0(new q(), new r(6));
        webSearchWebView.addJavascriptInterface(aVar, "tagWebSearchJSApi");
        ((FrameLayout) viewFindViewById).addView(webSearchWebView);
    }

    @Override // ti4.n
    public void D4(String query, boolean z16) {
        kotlin.jvm.internal.o.g(query, "query");
    }

    @Override // ai4.b
    public void E(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f3697d.y(id6);
    }

    @Override // ti4.o
    public Context I() {
        Context context = this.f3697d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // ai4.b
    public void Y4(String tag, String sessionId, String searchId, String requestId) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(searchId, "searchId");
        kotlin.jvm.internal.o.g(requestId, "requestId");
    }

    @Override // ai4.b
    public void Z0(u66 moreContext) {
        kotlin.jvm.internal.o.g(moreContext, "moreContext");
        m2.j(this.f3699f, "start to load url %s", this.f3698e.f411375g);
        this.f3703m.loadUrl(this.f3698e.f411375g);
        View view = this.f3700g;
        if (view.getX() == 0.0f) {
            view.setX(is4.a.B(I()));
        }
        view.animate().translationX(0.0f).setStartDelay(200L).setDuration(300L).start();
        View view2 = this.f3700g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/websearch/tagsearch/ui/TagSearchMoreTab", "startMoreTab", "(Lcom/tencent/mm/protocal/protobuf/TagSearchHomeContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/websearch/tagsearch/ui/TagSearchMoreTab", "startMoreTab", "(Lcom/tencent/mm/protocal/protobuf/TagSearchHomeContext;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // ti4.o
    public ti4.l c() {
        return this.f3701h;
    }

    @Override // ti4.o
    public ti4.a d() {
        return this.f3702i;
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return this.f3703m;
    }

    @Override // ti4.o
    public void hideVKB() {
    }

    @Override // ti4.o
    public Object o4() {
        return this.f3698e;
    }

    @Override // ti4.o
    public void showVKB() {
    }

    @Override // ai4.b
    public void u2(be3 shareContent, Bitmap bitmap, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        this.f3697d.w(shareContent, bitmap, str);
    }

    @Override // ti4.m, ti4.o
    public t c() {
        return this.f3701h;
    }

    @Override // ti4.m, ti4.o
    public s d() {
        return this.f3702i;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public y c() {
        return this.f3701h;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public v d() {
        return this.f3702i;
    }

    @Override // ai4.b, ti4.n, ti4.m, ti4.o
    public zh4.a c() {
        return this.f3701h;
    }

    @Override // ai4.b, ti4.n, ti4.m, ti4.o
    public zh4.e d() {
        return this.f3702i;
    }
}
