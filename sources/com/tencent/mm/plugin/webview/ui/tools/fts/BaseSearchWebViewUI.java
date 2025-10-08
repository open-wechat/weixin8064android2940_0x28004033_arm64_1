package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.autogen.events.NewLifeCommonApiEvent;
import com.tencent.mm.autogen.events.OnSearchFinderViewEvent;
import com.tencent.mm.autogen.events.SetMPHalfScreenHeightEvent;
import com.tencent.mm.autogen.events.WebSearchHalfScreenEnterFullScreenEvent;
import com.tencent.mm.autogen.events.WebSearchHalfScreenStatusChangeEvent;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import com.tencent.mm.plugin.webview.ui.tools.ba;
import com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.nc;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.an;
import dl.bu;
import dl.n20;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class BaseSearchWebViewUI extends PreLoadWebViewUI implements ej4.f {

    /* renamed from: n4 */
    public static final /* synthetic */ int f174201n4 = 0;
    public boolean D3;
    public boolean E3;
    public ej4.g F3;
    public View H3;
    public RelativeLayout I3;
    public SmileyPanel J3;
    public int K3;
    public int L3;
    public int M3;
    public int N3;
    public String O3;
    public String Q3;
    public String R3;
    public String S3;
    public int T3;
    public long U3;
    public int V3;
    public String W3;
    public boolean X3;
    public String Y3;
    public View Z3;

    /* renamed from: a4 */
    public Runnable f174202a4;

    /* renamed from: h4 */
    public mk4.c f174209h4;

    /* renamed from: i4 */
    public com.tencent.mm.plugin.ball.service.m4 f174210i4;

    /* renamed from: j4 */
    public final IListener f174211j4;

    /* renamed from: k4 */
    public final IListener f174212k4;

    /* renamed from: l4 */
    public final IListener f174213l4;

    /* renamed from: m4 */
    public final i7 f174214m4;
    public final Set G3 = new HashSet();
    public boolean P3 = false;

    /* renamed from: b4 */
    public final HashMap f174203b4 = new HashMap();

    /* renamed from: c4 */
    public boolean f174204c4 = false;

    /* renamed from: d4 */
    public String f174205d4 = "";

    /* renamed from: e4 */
    public int f174206e4 = 0;

    /* renamed from: f4 */
    public boolean f174207f4 = false;

    /* renamed from: g4 */
    public int f174208g4 = 0;

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$1 */
    public class AnonymousClass1 extends IListener<OnSearchFinderViewEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1755379160;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            final OnSearchFinderViewEvent onSearchFinderViewEvent = (OnSearchFinderViewEvent) iEvent;
            int i16 = BaseSearchWebViewUI.f174201n4;
            BaseSearchWebViewUI.this.F2.post(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    final BaseSearchWebViewUI.AnonymousClass1 anonymousClass1 = this.f174218d;
                    BaseSearchWebViewUI baseSearchWebViewUI = BaseSearchWebViewUI.this;
                    if (baseSearchWebViewUI.e9() != null) {
                        final OnSearchFinderViewEvent onSearchFinderViewEvent2 = onSearchFinderViewEvent;
                        baseSearchWebViewUI.b9(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$1$$b
                            @Override // java.lang.Runnable
                            public final void run() {
                                BaseSearchWebViewUI.AnonymousClass1 anonymousClass12 = anonymousClass1;
                                anonymousClass12.getClass();
                                StringBuilder sb6 = new StringBuilder("OnSearchFinderViewEvent js api run");
                                OnSearchFinderViewEvent onSearchFinderViewEvent3 = onSearchFinderViewEvent2;
                                sb6.append(onSearchFinderViewEvent3.f51927g.f212328b);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", sb6.toString(), null);
                                final gj4.m mVarE9 = BaseSearchWebViewUI.this.e9();
                                an anVar = onSearchFinderViewEvent3.f51927g;
                                String str = anVar.f212327a;
                                String str2 = anVar.f212328b;
                                if (!mVarE9.f247431i) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
                                    return;
                                }
                                HashMap map = new HashMap();
                                map.put("action", str);
                                map.put("params", str2);
                                final String strC = gj4.x2.c("onFinderViewEvent", map, mVarE9.f247439q, mVarE9.f247440r);
                                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: gj4.m$$f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str3 = strC;
                                        m mVar = mVarE9;
                                        mVar.getClass();
                                        try {
                                            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + str3 + ")", null);
                                        } catch (Exception e16) {
                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onFinderViewEvent fail, ex = %s", e16.getMessage());
                                        }
                                    }
                                });
                            }
                        });
                    }
                }
            });
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$2 */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 extends IListener<WebSearchHalfScreenEnterFullScreenEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1712514994;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = ((WebSearchHalfScreenEnterFullScreenEvent) iEvent).f52327g.f213569a;
            BaseSearchWebViewUI baseSearchWebViewUI = BaseSearchWebViewUI.this;
            if (i16 != baseSearchWebViewUI.f174208g4) {
                return false;
            }
            jk4.s0 s0Var = (jk4.s0) d05.z.f207384a.a(baseSearchWebViewUI).a(jk4.s0.class);
            View viewFindViewById = s0Var.findViewById(R.id.gxy);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                layoutParams.height = nk.h(s0Var.getContext());
                viewFindViewById.setLayoutParams(layoutParams);
            }
            View viewFindViewById2 = s0Var.findViewById(R.id.gy1);
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSDragBarUIC", "onFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/webview/ui/tools/fts/uic/HalfScreenFTSDragBarUIC", "onFullScreen", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            baseSearchWebViewUI.F2.post(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$2$$a
                @Override // java.lang.Runnable
                public final void run() {
                    final BaseSearchWebViewUI.AnonymousClass2 anonymousClass2 = this.f174222d;
                    BaseSearchWebViewUI baseSearchWebViewUI2 = BaseSearchWebViewUI.this;
                    if (baseSearchWebViewUI2.e9() != null) {
                        baseSearchWebViewUI2.b9(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$2$$b
                            @Override // java.lang.Runnable
                            public final void run() {
                                BaseSearchWebViewUI.AnonymousClass2 anonymousClass22 = anonymousClass2;
                                anonymousClass22.getClass();
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "recv WebSearchHalfScreenEnterFullScreenEvent", null);
                                final gj4.m mVarE9 = BaseSearchWebViewUI.this.e9();
                                if (!mVarE9.f247431i) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
                                } else {
                                    final String strC = gj4.x2.c("onUserToggleFullScreen", new HashMap(), mVarE9.f247439q, mVarE9.f247440r);
                                    com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: gj4.m$$e
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String str = strC;
                                            m mVar = mVarE9;
                                            mVar.getClass();
                                            try {
                                                mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + str + ")", null);
                                            } catch (Exception e16) {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onUserToggleFullScreen fail, ex = %s", e16.getMessage());
                                            }
                                        }
                                    });
                                }
                            }
                        });
                        baseSearchWebViewUI2.G9();
                    }
                }
            });
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$3 */
    /* loaded from: classes9.dex */
    public class AnonymousClass3 extends IListener<WebSearchHalfScreenStatusChangeEvent> {
        public AnonymousClass3(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 753974061;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            final WebSearchHalfScreenStatusChangeEvent webSearchHalfScreenStatusChangeEvent = (WebSearchHalfScreenStatusChangeEvent) iEvent;
            n20 n20Var = webSearchHalfScreenStatusChangeEvent.f52328g;
            if (n20Var != null) {
                int i16 = n20Var.f213643a;
                BaseSearchWebViewUI baseSearchWebViewUI = BaseSearchWebViewUI.this;
                if (i16 == baseSearchWebViewUI.f174208g4 && !TextUtils.isEmpty(n20Var.f213644b) && !TextUtils.isEmpty(webSearchHalfScreenStatusChangeEvent.f52328g.f213645c)) {
                    baseSearchWebViewUI.F2.post(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$3$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            final BaseSearchWebViewUI.AnonymousClass3 anonymousClass3 = this.f174224d;
                            BaseSearchWebViewUI baseSearchWebViewUI2 = BaseSearchWebViewUI.this;
                            if (baseSearchWebViewUI2.e9() != null) {
                                final WebSearchHalfScreenStatusChangeEvent webSearchHalfScreenStatusChangeEvent2 = webSearchHalfScreenStatusChangeEvent;
                                baseSearchWebViewUI2.b9(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$3$$b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        BaseSearchWebViewUI.AnonymousClass3 anonymousClass32 = anonymousClass3;
                                        anonymousClass32.getClass();
                                        n20 n20Var2 = webSearchHalfScreenStatusChangeEvent2.f52328g;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "call %s:%s", n20Var2.f213644b, n20Var2.f213645c);
                                        try {
                                            final gj4.m mVarE9 = BaseSearchWebViewUI.this.e9();
                                            String str = n20Var2.f213644b;
                                            JSONObject jSONObject = new JSONObject(n20Var2.f213645c);
                                            if (mVarE9.f247431i) {
                                                final String strD = gj4.x2.d(str, jSONObject, mVarE9.f247439q, mVarE9.f247440r);
                                                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: gj4.m$$b
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        String str2 = strD;
                                                        m mVar = mVarE9;
                                                        mVar.getClass();
                                                        try {
                                                            mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + str2 + ")", null);
                                                        } catch (Exception e16) {
                                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onHalfScreenHeightEvent fail, ex = %s", e16.getMessage());
                                                        }
                                                    }
                                                });
                                            } else {
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "not ready", null);
                                            }
                                        } catch (Exception unused) {
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$5 */
    /* loaded from: classes.dex */
    class AnonymousClass5 extends IListener<NewLifeCommonApiEvent> {
        public AnonymousClass5(BaseSearchWebViewUI baseSearchWebViewUI, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1090607959;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (((NewLifeCommonApiEvent) iEvent).f51879g == null) {
                return false;
            }
            throw null;
        }
    }

    public BaseSearchWebViewUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f174211j4 = new AnonymousClass1(b0Var);
        this.f174212k4 = new AnonymousClass2(b0Var);
        this.f174213l4 = new AnonymousClass3(b0Var);
        this.f174214m4 = new m0(this);
    }

    public static void k9(BaseSearchWebViewUI baseSearchWebViewUI, String str, String str2, int i16, boolean z16) {
        if (baseSearchWebViewUI.Z3 == null) {
            return;
        }
        baseSearchWebViewUI.z9();
        ImageView imageView = (ImageView) baseSearchWebViewUI.Z3.findViewById(R.id.hlr);
        View viewFindViewById = baseSearchWebViewUI.Z3.findViewById(R.id.lbi);
        if (str2.equals("loading")) {
            imageView.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            imageView.setVisibility(0);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (str2.equals(oa.b.SUCCESS)) {
                imageView.setImageResource(R.drawable.bvp);
            } else if (str2.equals("fail")) {
                imageView.setImageResource(R.drawable.cez);
            } else {
                imageView.setVisibility(8);
            }
        }
        TextView textView = (TextView) baseSearchWebViewUI.Z3.findViewById(R.id.obc);
        LinearLayout linearLayout = (LinearLayout) baseSearchWebViewUI.Z3.findViewById(R.id.mvs);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        if (imageView.getVisibility() == 8 && viewFindViewById.getVisibility() == 8) {
            layoutParams.bottomMargin = baseSearchWebViewUI.getResources().getDimensionPixelSize(R.dimen.p);
            linearLayout.setMinimumHeight(0);
        } else {
            layoutParams.bottomMargin = 0;
            linearLayout.setMinimumHeight(is4.a.b(baseSearchWebViewUI, 120));
        }
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        baseSearchWebViewUI.Z3.setOnTouchListener(new j0(baseSearchWebViewUI, z16));
        View view = baseSearchWebViewUI.Z3;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "showLoadingView", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 > 0) {
            k0 k0Var = new k0(baseSearchWebViewUI);
            baseSearchWebViewUI.f174202a4 = k0Var;
            baseSearchWebViewUI.F2.postDelayed(k0Var, i16);
        }
    }

    public static String l9(BaseSearchWebViewUI baseSearchWebViewUI, IEmojiInfo iEmojiInfo) {
        baseSearchWebViewUI.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("md5", iEmojiInfo.N0());
        bundle.putString("designerId", iEmojiInfo.j1());
        bundle.putString("aeskey", iEmojiInfo.getAesKey());
        bundle.putString("encryptUrl", iEmojiInfo.O1());
        bundle.putString("productId", iEmojiInfo.getGroupId());
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, iEmojiInfo.getName());
        bundle.putString("thumbUrl", iEmojiInfo.M());
        try {
            bundle = baseSearchWebViewUI.B1.q6(7, bundle);
        } catch (Exception unused) {
        }
        String string = bundle.getString("emojiPath");
        if (!iEmojiInfo.k() && iEmojiInfo.getGroup() != 18) {
            return string;
        }
        return string + "_fts";
    }

    public void z9() {
        View view = this.Z3;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/BaseSearchWebViewUI", "hideLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Runnable runnable = this.f174202a4;
            if (runnable != null) {
                this.F2.removeCallbacks(runnable);
                this.f174202a4 = null;
            }
        }
    }

    public void A9(Boolean bool) {
        if (this.f173797u1 || !this.D3 || bool.booleanValue()) {
            super.hideVKB();
        }
    }

    @Override // ik4.b
    public MMActivity B() {
        return this;
    }

    public final void B9() {
        if (this.f174210i4 != null) {
            return;
        }
        String stringExtra = getIntent().getStringExtra("fts_float_ball_key");
        if (x8.K0(stringExtra)) {
            return;
        }
        com.tencent.mm.plugin.ball.service.m4 m4Var = new com.tencent.mm.plugin.ball.service.m4(new wh1.a(this));
        this.f174210i4 = m4Var;
        m4Var.x(57, stringExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.tencent.mm.plugin.multitask.ui.base.MultiTaskViewPager] */
    public final void D9() {
        ?? r16;
        if (this.f174209h4 == null && ((MultiTaskInfo) getIntent().getParcelableExtra("fts_multi_task_info")) != null) {
            ba baVar = new ba(this, this);
            mk4.c cVar = new mk4.c(baVar, this);
            this.f174209h4 = cVar;
            oh5.g gVar = cVar.f305693y;
            MultiTaskInfo multiTaskInfo = (MultiTaskInfo) ((oh5.n) gVar).getValue();
            cVar.y(30, multiTaskInfo != null ? multiTaskInfo.field_id : null);
            cVar.f305692x = true;
            MultiTaskInfo multiTaskInfo2 = (MultiTaskInfo) ((oh5.n) gVar).getValue();
            if (multiTaskInfo2 != null) {
                cVar.f13397a = multiTaskInfo2;
            }
            s83.d dVar = baVar.f353837f;
            if (dVar != null && (r16 = ((j93.i) dVar).f278685b) != 0) {
                baVar = r16;
            }
            this.f173765h3 = baVar;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:318:0x037e  */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [int] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [int] */
    /* JADX WARN: Type inference failed for: r28v2 */
    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E7(int r30, android.os.Bundle r31) {
        /*
            Method dump skipped, instructions count: 1966
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI.E7(int, android.os.Bundle):void");
    }

    public boolean E9() {
        return false;
    }

    public void F9(int i16, String str, Map map) {
    }

    public void G9() {
        o9(getResources().getColor(R.color.aaw));
    }

    public void H9(String str) {
    }

    public final void I9() {
        try {
            String string = com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).getString("sos_fts_search_data_tmp", "");
            new JSONObject();
            if (x8.K0(string)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            this.f174205d4 = jSONObject.optString("requestId");
            this.T3 = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            this.U3 = jSONObject.optInt("type");
            this.S3 = jSONObject.optString("searchId");
            jSONObject.optString("url");
            this.W3 = jSONObject.optString("parentSearchID");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "tryLoadSearchData, searchData: %s", string);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebSearch.BaseSearchWebViewUI", "SOS_FTS_SEARCH_DATA_TMP Exception: %s", e16.getMessage());
        }
    }

    public void J9(float f16, float f17, int i16, boolean z16) {
        if (this.f174208g4 != 0) {
            SetMPHalfScreenHeightEvent setMPHalfScreenHeightEvent = new SetMPHalfScreenHeightEvent();
            int i17 = this.f174208g4;
            bu buVar = setMPHalfScreenHeightEvent.f52109g;
            buVar.f212441a = i17;
            buVar.f212444d = f16;
            buVar.f212442b = f17;
            buVar.f212443c = i16 / 1000.0f;
            buVar.f212445e = z16;
            setMPHalfScreenHeightEvent.e();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void K7() {
        int i16 = this.f174296x3;
        if (i16 == 1) {
            if (getContentView() == null) {
                this.f173760g.setBackgroundColor(getResources().getColor(R.color.ajs));
                return;
            }
            setBackGroundColorResource(R.color.ajs);
            getContentView().setBackgroundResource(R.color.ajs);
            this.f173760g.setBackgroundColor(0);
            this.f173805x.setBackgroundResource(android.R.color.transparent);
            this.f173809y.setBackgroundResource(android.R.color.transparent);
            return;
        }
        if (i16 != 2) {
            super.K7();
            return;
        }
        if (getContentView() == null) {
            this.f173760g.setBackgroundColor(getResources().getColor(R.color.ajt));
            return;
        }
        setBackGroundColorResource(R.color.ajt);
        getContentView().setBackgroundResource(R.color.ajt);
        this.f173760g.setBackgroundColor(0);
        this.f173805x.setBackgroundResource(android.R.color.transparent);
        this.f173809y.setBackgroundResource(android.R.color.transparent);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean V6() {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public void Z8() {
        int i16 = this.K3;
        String str = this.f174290r3;
        String str2 = this.f174291s3;
        int i17 = this.M3;
        mh4.e2.h(12, i16, str, str2, "", 0, i17 == 0, "", true, this.O3, this.R3, i17, this.f174289q3);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public boolean d8() {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() throws JSONException {
        String strReplace;
        boolean booleanExtra = getIntent().getBooleanExtra("isExitForReport", false);
        String stringExtra = getIntent().getStringExtra("docInfoForReport");
        if (booleanExtra && stringExtra != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "finish exitByRemoveWebviewPage, %s", stringExtra);
            r9(ph4.a.f327353w, ph4.b.f327374z, stringExtra);
        }
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            if (m4Var.v2()) {
                xh1.m.e(this);
                this.f174210i4.i2(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        super/*com.tencent.mm.plugin.webview.ui.tools.WebViewUI*/.finish();
                    }
                });
            } else {
                super.finish();
            }
            this.f174210i4.w1();
        } else {
            super.finish();
        }
        mk4.c cVar = this.f174209h4;
        boolean z16 = cVar != null && cVar.a();
        if (oj.s0() && oj.y() && !z16) {
            overridePendingTransition(0, nc.f196252h);
        }
        if (this.f174204c4) {
            return;
        }
        this.f174204c4 = true;
        HashMap map = this.f174203b4;
        map.put("finishtime", String.valueOf(System.currentTimeMillis()));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("exittype", map.get("exittype"));
            strReplace = jSONObject.toString().replace(",", "_");
        } catch (Exception unused) {
            strReplace = "";
        }
        I9();
        if ((this instanceof FTSSearchTabWebViewUI) || (this instanceof MMFTSSearchTabWebViewUI)) {
            this.V3 = 4;
        }
        ((o10.d0) ((q10.t) bv4.n0.c(q10.t.class))).aa((String) map.get("query"), this.f174290r3, this.S3, this.f174205d4, this.K3, strReplace, this.U3, this.V3, this.W3, 2);
        com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putString("sos_fts_search_data_tmp", "");
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public void g9() {
        super.g9();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "jsapi ready", null);
        int i16 = mh4.e2.f305124a;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI
    public void h9() {
        D9();
        mk4.c cVar = this.f174209h4;
        if (cVar != null) {
            cVar.z();
        }
        B9();
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            m4Var.E1();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMFragmentActivity
    public void initActivityCloseAnimation() {
        mk4.c cVar = this.f174209h4;
        boolean z16 = cVar != null && cVar.a();
        if (oj.s0() && oj.y() && !z16) {
            overridePendingTransition(0, nc.f196252h);
        } else {
            super.initActivityCloseAnimation();
        }
    }

    public void n9(int i16, String str, Map map) {
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI
    public void o8() throws InterruptedException {
        super.o8();
        if (this.F3 == null) {
            this.F3 = new ej4.g(getContext(), this.f173760g, this);
        }
        this.F3.f221813b = e9();
        D9();
        mk4.c cVar = this.f174209h4;
        if (cVar != null) {
            cVar.z();
        }
    }

    public void o9(int i16) {
        int i17 = this.f174296x3;
        if (i17 == 1) {
            C8(getResources().getColor(R.color.aju), false);
        } else if (i17 == 2) {
            C8(getResources().getColor(R.color.ajv), true);
        } else {
            C8(i16, !oj.C());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 101) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 == -1) {
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onActivityResult, data = null.", null);
                return;
            }
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
            if (captureDataManager$CaptureVideoNormalModel == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onActivityResult, model = null.", null);
                return;
            }
            boolean zE9 = E9();
            int i18 = 0;
            boolean z16 = 1;
            if (captureDataManager$CaptureVideoNormalModel.a() != null) {
                int iIntValue = ((Integer) captureDataManager$CaptureVideoNormalModel.a().b("KEY_MEDIA_SOURCE_INT", -1)).intValue();
                if (iIntValue != 1 && iIntValue != 2) {
                    i18 = 1;
                }
                z16 = i18;
                i18 = iIntValue;
            }
            int i19 = zE9 ? z16 != 0 ? 21 : 20 : z16 != 0 ? 19 : 18;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "isSearchState = %b, source = %d, isFromAlbum = %b, model.getReportInfo() = %s, type = %d.", Boolean.valueOf(zE9), Integer.valueOf(i19), Boolean.valueOf(z16), captureDataManager$CaptureVideoNormalModel.a(), Integer.valueOf(i18));
            String str = captureDataManager$CaptureVideoNormalModel.f146448f;
            Bundle bundle = new Bundle();
            bundle.putString("key_image_path", str);
            bundle.putInt("key_img_source", i19);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, BaseSearchWebViewUI$$d.class, null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        x9();
        Iterator it = ((HashSet) this.G3).iterator();
        boolean zOnBackPressed = false;
        while (it.hasNext()) {
            zOnBackPressed |= ((ej4.e) it.next()).onBackPressed();
        }
        if (zOnBackPressed) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onCancel() {
        super.onCancel();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onCancel", null);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() != null) {
            this.E3 = getIntent().getBooleanExtra("jumpto_sns_contact_page", false);
        }
        if (this.F3 == null) {
            this.F3 = new ej4.g(getContext(), this.f173760g, this);
        }
        this.D3 = getIntent().getBooleanExtra("ftsneedkeyboard", false);
        int intExtra = getIntent().getIntExtra("ftsbizscene", 0);
        this.K3 = intExtra;
        this.L3 = intExtra;
        this.T3 = intExtra;
        this.X3 = getIntent().getBooleanExtra("key_search_icon_and_hint_fix_default", false);
        this.Y3 = getIntent().getStringExtra("searchPlaceHolder");
        this.f174207f4 = getIntent().getBooleanExtra("ftsisfinderhalfscreen", false);
        this.f174208g4 = getIntent().getIntExtra("key_halfscreen_id", 0);
        this.M3 = getIntent().getIntExtra("ftsType", 0);
        this.O3 = getIntent().getStringExtra("ftsQuery");
        this.P3 = getIntent().getBooleanExtra("isFromVoice", false);
        this.R3 = getIntent().getStringExtra("tabId");
        String stringExtra = getIntent().getStringExtra("searchId");
        this.S3 = stringExtra;
        int i16 = this.M3;
        this.N3 = i16;
        this.U3 = i16;
        mh4.e2.h(1, this.K3, this.f174290r3, this.f174291s3, stringExtra, 0, i16 == 0, "", true, this.O3, this.R3, i16, this.f174289q3);
        if (this.P3) {
            this.Q3 = this.O3;
        }
        if (this.f174208g4 != 0) {
            this.f173760g.setInputOutOfKeyboardEnable(false);
        }
        View viewInflate = View.inflate(this, R.layout.cix, null);
        viewInflate.setBackgroundResource(R.color.a9e);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.Z3 = viewInflate;
        if (getContentView() instanceof ViewGroup) {
            ((ViewGroup) getContentView()).addView(this.Z3);
        }
        z9();
        this.I3 = (RelativeLayout) findViewById(R.id.dcu);
        this.f174211j4.alive();
        this.f174212k4.alive();
        this.f174213l4.alive();
        this.f174206e4 = 0;
        B9();
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            m4Var.E1();
        }
        observe(new at4.a() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$$b
            @Override // at4.a
            public final void onChanged(Object obj) {
                int i17 = BaseSearchWebViewUI.f174201n4;
                final BaseSearchWebViewUI baseSearchWebViewUI = this.f174216d;
                baseSearchWebViewUI.getClass();
                ((qh4.b) obj).b(qh4.a.class, new ft4.l() { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI$$c
                    @Override // ft4.l
                    public final void a(ft4.d dVar) {
                        int i18 = BaseSearchWebViewUI.f174201n4;
                        BaseSearchWebViewUI baseSearchWebViewUI2 = baseSearchWebViewUI;
                        ik4.x xVar = baseSearchWebViewUI2.f174293u3;
                        if (xVar != null) {
                            xVar.e((BaseWebSearchWebView) baseSearchWebViewUI2.f173760g, baseSearchWebViewUI2.q2());
                        }
                    }
                });
            }
        });
        new IListener<NewLifeCommonApiEvent>(this, this) { // from class: com.tencent.mm.plugin.webview.ui.tools.fts.BaseSearchWebViewUI.5
            public AnonymousClass5(final androidx.lifecycle.y this, final androidx.lifecycle.y this) {
                super(this);
                this.__eventId = 1090607959;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (((NewLifeCommonApiEvent) iEvent).f51879g == null) {
                    return false;
                }
                throw null;
            }
        }.alive();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.fts.PreLoadWebViewUI, com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f174211j4.dead();
        this.f174212k4.dead();
        this.f174213l4.dead();
        Set set = this.G3;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            ((ej4.e) it.next()).onDestroy();
        }
        ((HashSet) set).clear();
        int i16 = this.K3;
        String str = this.f174290r3;
        String str2 = this.f174291s3;
        int i17 = this.M3;
        boolean z16 = i17 == 0;
        String str3 = this.O3;
        boolean z17 = this.f174289q3;
        mh4.e2.h(14, i16, str, str2, "", 0, z16, "", true, str3, "", i17, z17);
        if (i16 == 20) {
            mh4.e2.h(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX, i16, str, str2, "", 0, z16, "", true, str3, "", i17, z17);
        }
        mk4.c cVar = this.f174209h4;
        if (cVar != null) {
            cVar.getClass();
        }
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            m4Var.r2();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        Set set = this.G3;
        if (i16 == 25) {
            Iterator it = ((HashSet) set).iterator();
            while (it.hasNext()) {
                ((ej4.e) it.next()).e();
            }
        } else if (i16 == 24) {
            Iterator it5 = ((HashSet) set).iterator();
            while (it5.hasNext()) {
                ((ej4.e) it5.next()).d();
            }
        }
        mk4.c cVar = this.f174209h4;
        if (cVar == null || !cVar.U(2, false)) {
            return super.onKeyDown(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        MMWebView mMWebView;
        super.onPause();
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(this, this.f174214m4);
        Iterator it = ((HashSet) this.G3).iterator();
        while (it.hasNext()) {
            ((ej4.e) it.next()).c();
        }
        if (this.f174206e4 == 1 && (mMWebView = this.f173760g) != null) {
            mMWebView.onResume();
        }
        mk4.c cVar = this.f174209h4;
        if (cVar != null) {
            cVar.A();
        }
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            m4Var.F1();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        Object[] objArr = new Object[1];
        String str = "";
        if (iArr.length > 0) {
            str = iArr[0] + "";
        }
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onRequestPermissionsResult, granted ? %s", objArr);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Iterator it = ((HashSet) this.G3).iterator();
        while (it.hasNext()) {
            ((ej4.e) it.next()).b();
        }
        mk4.c cVar = this.f174209h4;
        if (cVar != null) {
            cVar.z();
        }
        com.tencent.mm.plugin.ball.service.m4 m4Var = this.f174210i4;
        if (m4Var != null) {
            m4Var.E1();
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.WebViewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        q9(ph4.a.f327353w, ph4.b.f327372x);
    }

    @Override // ik4.b
    public void p1() {
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(this, this.f174214m4);
    }

    public void p9() {
    }

    @Override // vh4.c
    public int q2() {
        qh4.b bVar;
        jk4.o0 o0Var = (jk4.o0) d05.z.f207384a.a(this).a(jk4.o0.class);
        ft4.f fVarD3 = o0Var.D3();
        return fi5.d.b(((fVarD3 == null || (bVar = (qh4.b) fVarD3.getState()) == null) ? 0 : bVar.f337140e) / is4.a.g(o0Var.getActivity()));
    }

    public void q9(ph4.a aVar, ph4.b bVar) {
        r9(aVar, bVar, "");
    }

    public void r9(ph4.a aVar, ph4.b bVar, String str) {
        I9();
        String str2 = !x8.K0(this.f174290r3) ? this.f174290r3 : "";
        String str3 = x8.K0(this.S3) ? "" : this.S3;
        String str4 = str2;
        String str5 = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "doReport26897, scene: %d, curScene: %d, businessType: %d, sessionID: %s, searchID: %s, actionId: %d, actionType: %d", Integer.valueOf(this.K3), Integer.valueOf(this.T3), Long.valueOf(this.U3), str4, str5, Integer.valueOf(aVar.f327355d), Integer.valueOf(bVar.f327375d));
        ph4.c cVar = new ph4.c(aVar, bVar, str4, str5, str3, (int) this.U3, "", str, "", "", false);
        cVar.f327387l = this.T3;
        cVar.f327388m = 2;
        ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Fa().k(cVar.a());
    }

    public void s9() {
    }

    public void t9() {
        if (this.H3 == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
        viewGroup.setSystemUiVisibility(0);
        viewGroup.removeView(this.H3);
        getWindow().clearFlags(1024);
        if (getRequestedOrientation() == 0) {
            setRequestedOrientation(1);
        }
        this.H3 = null;
        Iterator it = ((HashSet) this.G3).iterator();
        while (it.hasNext()) {
            ((ej4.e) it.next()).a();
        }
    }

    public String u9() {
        return "";
    }

    public int v9() {
        return 0;
    }

    public Drawable w9(int i16) {
        int i17;
        if (i16 == 1) {
            i17 = R.raw.websearch_icon_acount;
        } else if (i16 != 2) {
            switch (i16) {
                case 8:
                    i17 = R.raw.websearch_icon_moment;
                    break;
                case 64:
                case 262208:
                    i17 = R.raw.websearch_icon_weapp;
                    break;
                case 256:
                case 384:
                    i17 = R.raw.websearch_icon_emoji;
                    break;
                case 512:
                    i17 = R.raw.websearch_icon_music;
                    break;
                case 1024:
                    i17 = R.raw.websearch_icon_novel;
                    break;
                case 12582912:
                    i17 = R.raw.websearch_icon_movie;
                    break;
                case 16777220:
                    i17 = R.raw.websearch_icon_webpage;
                    break;
                case 16777248:
                    i17 = R.raw.websearch_icon_question;
                    break;
                case 16777728:
                    i17 = R.raw.websearch_icon_baike;
                    break;
                case 16793600:
                    i17 = R.raw.websearch_icon_product;
                    break;
                default:
                    i17 = R.raw.icons_outlined_search;
                    break;
            }
        } else {
            i17 = R.raw.websearch_icon_article;
        }
        return getResources().getDrawable(i17);
    }

    public void x9() {
        RelativeLayout relativeLayout = this.I3;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        SmileyPanel smileyPanel = this.J3;
        if (smileyPanel != null) {
            smileyPanel.n();
        }
    }

    public void y9() {
    }
}
