package th4;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.List;
import q35.w;
import ti4.s;
import ti4.t;
import ti4.y;
import wq4.ae3;
import wq4.be3;
import wq4.ef0;
import wq4.xj5;

/* loaded from: classes9.dex */
public final class n implements p, q35.m {

    /* renamed from: d */
    public final k f364612d;

    /* renamed from: e */
    public final ef0 f364613e;

    /* renamed from: f */
    public final oq.l f364614f;

    /* renamed from: g */
    public final String f364615g;

    /* renamed from: h */
    public final FrameLayout f364616h;

    /* renamed from: i */
    public final FTSEditTextView f364617i;

    /* renamed from: m */
    public final sh4.d f364618m;

    /* renamed from: n */
    public final sh4.h f364619n;

    /* renamed from: o */
    public final oh5.g f364620o;

    /* renamed from: p */
    public final boolean f364621p;

    /* renamed from: q */
    public int f364622q;

    public n(k dialog, ef0 homeContext, oq.l listener, View dialogView) {
        kotlin.jvm.internal.o.g(dialog, "dialog");
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        kotlin.jvm.internal.o.g(listener, "listener");
        kotlin.jvm.internal.o.g(dialogView, "dialogView");
        this.f364612d = dialog;
        this.f364613e = homeContext;
        this.f364614f = listener;
        this.f364615g = "MicroMsg.WebSearch.EmojiSearchMainTab";
        View viewFindViewById = dialogView.findViewById(R.id.j9b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f364616h = (FrameLayout) viewFindViewById;
        View viewFindViewById2 = dialogView.findViewById(R.id.gfl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        FTSEditTextView fTSEditTextView = (FTSEditTextView) viewFindViewById2;
        this.f364617i = fTSEditTextView;
        this.f364618m = new sh4.d(this);
        this.f364619n = new sh4.h(this);
        this.f364620o = oh5.h.a(new m(this));
        fTSEditTextView.g();
        fTSEditTextView.setFtsEditTextListener(this);
        if (x8.K0(homeContext.f398159p) && homeContext.f398161r == 1) {
            fTSEditTextView.m();
            fTSEditTextView.s();
        }
        fTSEditTextView.setHint(fTSEditTextView.getContext().getResources().getString(R.string.m6k));
        boolean z16 = homeContext.f398162s == 1;
        this.f364621p = z16;
        if (z16) {
            fTSEditTextView.setClearBtnIconColor(dialog.getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
    }

    @Override // ti4.n
    public void D4(String query, boolean z16) {
        kotlin.jvm.internal.o.g(query, "query");
        FTSEditTextView fTSEditTextView = this.f364617i;
        fTSEditTextView.n(query, null);
        if (!z16) {
            fTSEditTextView.d();
            fTSEditTextView.h();
            return;
        }
        fTSEditTextView.m();
        fTSEditTextView.r();
        sh4.d dVar = this.f364618m;
        if (dVar != null) {
            String totalQuery = fTSEditTextView.getTotalQuery();
            kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
            dVar.r(totalQuery, inEditTextQuery);
        }
    }

    @Override // th4.p
    public void D5(ef0 moreContext) {
        kotlin.jvm.internal.o.g(moreContext, "moreContext");
        k kVar = this.f364612d;
        kVar.getClass();
        v.V(new j(kVar, moreContext));
    }

    @Override // th4.p
    public void E(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        this.f364612d.x(id6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005c  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    @Override // q35.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean G0() {
        /*
            r7 = this;
            r0 = 0
            com.tencent.mm.ui.search.FTSEditTextView r1 = r7.f364617i
            if (r1 == 0) goto L9d
            java.lang.String r2 = r1.getTotalQuery()
            r3 = 1
            if (r2 == 0) goto L15
            boolean r4 = wk5.n0.K(r2)
            if (r4 == 0) goto L13
            goto L15
        L13:
            r4 = r0
            goto L16
        L15:
            r4 = r3
        L16:
            r5 = 0
            if (r4 != 0) goto L1a
            goto L1b
        L1a:
            r2 = r5
        L1b:
            android.widget.EditText r4 = r1.getEditText()
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            if (r4 == 0) goto L32
            int r4 = r4.length()
            if (r4 != 0) goto L30
            goto L32
        L30:
            r4 = r0
            goto L33
        L32:
            r4 = r3
        L33:
            if (r4 == 0) goto L48
            java.lang.String r4 = r1.getRecommendSearchHint()
            if (r4 == 0) goto L44
            int r4 = r4.length()
            if (r4 != 0) goto L42
            goto L44
        L42:
            r4 = r0
            goto L45
        L44:
            r4 = r3
        L45:
            if (r4 != 0) goto L48
            goto L49
        L48:
            r3 = r0
        L49:
            if (r3 == 0) goto L5a
            java.lang.String r2 = r1.getRecommendSearchHint()
            java.lang.String r4 = r1.getRecommendSearchHint()
            java.util.List r6 = r1.getTagList()
            r1.n(r4, r6)
        L5a:
            if (r2 == 0) goto L9d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "onSearchKeyDown: totalquery="
            r4.<init>(r6)
            java.lang.String r6 = r1.getTotalQuery()
            r4.append(r6)
            java.lang.String r6 = ", useRecommend="
            r4.append(r6)
            r4.append(r3)
            java.lang.String r6 = ", recommend="
            r4.append(r6)
            java.lang.String r6 = r1.getRecommendSearchHint()
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.String r6 = r7.f364615g
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r5)
            java.lang.String r4 = r1.getInEditTextQuery()
            java.lang.String r5 = "getInEditTextQuery(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            sh4.d r5 = r7.f364618m
            r5.s(r2, r4, r3)
            r1.h()
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: th4.n.G0():boolean");
    }

    @Override // ti4.o
    public Context I() {
        Context context = this.f364612d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            FTSEditTextView fTSEditTextView = this.f364617i;
            String totalQuery = fTSEditTextView.getTotalQuery();
            kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
            this.f364618m.r(totalQuery, inEditTextQuery);
        }
    }

    @Override // th4.p
    public void S1(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        FTSEditTextView fTSEditTextView = this.f364617i;
        if (fTSEditTextView != null) {
            fTSEditTextView.setRecommendSearchHint(text);
        }
    }

    @Override // q35.m
    public void X4(int i16, w wVar) {
    }

    public final BaseWebSearchWebView a() {
        return (BaseWebSearchWebView) ((oh5.n) this.f364620o).getValue();
    }

    @Override // th4.p
    public void a6(xj5 emoticon, ae3 request, byte[] bArr) {
        kotlin.jvm.internal.o.g(emoticon, "emoticon");
        kotlin.jvm.internal.o.g(request, "request");
        this.f364612d.y(emoticon, request, bArr);
    }

    @Override // ti4.o
    public ti4.l c() {
        return this.f364618m;
    }

    @Override // th4.p
    public String c4() {
        String inEditTextQuery = this.f364617i.getInEditTextQuery();
        kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
        return inEditTextQuery;
    }

    @Override // ti4.o
    public ti4.a d() {
        return this.f364619n;
    }

    @Override // vh4.c
    public BaseWebSearchWebView getWebView() {
        return a();
    }

    @Override // ti4.o
    public void hideVKB() {
        this.f364617i.h();
    }

    @Override // ti4.o
    public Object o4() {
        return this.f364613e;
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSEditTextView fTSEditTextView = this.f364617i;
        fTSEditTextView.m();
        fTSEditTextView.r();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        if (nVar == q35.n.UserInput || nVar == q35.n.ClearText) {
            FTSEditTextView fTSEditTextView = this.f364617i;
            String totalQuery = fTSEditTextView.getTotalQuery();
            kotlin.jvm.internal.o.f(totalQuery, "getTotalQuery(...)");
            String inEditTextQuery = fTSEditTextView.getInEditTextQuery();
            kotlin.jvm.internal.o.f(inEditTextQuery, "getInEditTextQuery(...)");
            this.f364618m.r(totalQuery, inEditTextQuery);
        }
    }

    @Override // vh4.c
    public int q2() {
        return this.f364622q;
    }

    @Override // ti4.o
    public void showVKB() {
        FTSEditTextView fTSEditTextView = this.f364617i;
        fTSEditTextView.m();
        fTSEditTextView.r();
    }

    @Override // th4.p
    public void u5(be3 shareContent, String str) {
        kotlin.jvm.internal.o.g(shareContent, "shareContent");
        this.f364612d.w(shareContent, str);
    }

    @Override // ti4.m, ti4.o
    public t c() {
        return this.f364618m;
    }

    @Override // ti4.m, ti4.o
    public s d() {
        return this.f364619n;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public y c() {
        return this.f364618m;
    }

    @Override // ti4.n, ti4.m, ti4.o
    public ti4.v d() {
        return this.f364619n;
    }

    @Override // th4.p, ti4.n, ti4.m, ti4.o
    public sh4.d c() {
        return this.f364618m;
    }

    @Override // th4.p, ti4.n, ti4.m, ti4.o
    public sh4.h d() {
        return this.f364619n;
    }
}
