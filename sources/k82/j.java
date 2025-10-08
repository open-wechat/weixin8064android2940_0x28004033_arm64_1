package k82;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.widget.m1;
import com.tencent.mm.plugin.webview.ui.tools.widget.n1;
import com.tencent.mm.plugin.webview.ui.tools.widget.q1;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.w6;
import xb0.o2;
import y62.er;
import yb0.q2;

/* loaded from: classes3.dex */
public final class j extends c {

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f287181f;

    /* renamed from: g, reason: collision with root package name */
    public q1 f287182g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, ViewGroup parentRoot, di5.l rotateBlock) {
        super(context, parentRoot);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        kotlin.jvm.internal.o.g(rotateBlock, "rotateBlock");
        this.f287181f = rotateBlock;
        this.f287121c.setOnClickListener(new h(this));
    }

    @Override // k82.c
    public int a() {
        return R.layout.arl;
    }

    @Override // k82.c
    public int b() {
        return -is4.a.b(this.f287119a, 4);
    }

    @Override // k82.c
    public void d(ViewGroup attachView, String giftId) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(attachView, "attachView");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        z52.h hVarE = w6.f335063a.e(giftId);
        if (hVarE == null || hVarE.field_jumpInfo == null) {
            f0Var = null;
        } else {
            super.d(attachView, giftId);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            c();
            m2.e("GiftActivityJumpToastWidget", "jumpInfo = null", null);
        }
    }

    public final void e(String giftId) {
        oh5.f0 f0Var;
        FinderJumpInfo finderJumpInfo;
        String url;
        kotlin.jvm.internal.o.g(giftId, "giftId");
        z52.h hVarE = w6.f335063a.e(giftId);
        if (hVarE == null || (finderJumpInfo = hVarE.field_jumpInfo) == null) {
            f0Var = null;
        } else {
            m2.j("GiftActivityJumpToastWidget", "bannerJumpImpl business_type:%d", Integer.valueOf(finderJumpInfo.getBusiness_type()));
            if (finderJumpInfo.getJumpinfo_type() == 2) {
                Html5Info html5_info = finderJumpInfo.getHtml5_info();
                if (html5_info == null || (url = html5_info.getUrl()) == null) {
                    url = "";
                }
                m2.j("GiftActivityJumpToastWidget", "jump half h5 url:%s", url);
                if (finderJumpInfo.getHtml5_info() == null || TextUtils.isEmpty(url)) {
                    m2.e("GiftActivityJumpToastWidget", "jumpToHalfScreenH5 html5_info is null or url is empty", null);
                } else {
                    Html5Info html5_info2 = finderJumpInfo.getHtml5_info();
                    boolean z16 = html5_info2 != null && html5_info2.getStyle() == 1;
                    Context context = this.f287119a;
                    if (!z16) {
                        m2.j("GiftActivityJumpToastWidget", "show FullScreenWebView", null);
                        Intent intent = new Intent();
                        intent.putExtra("rawUrl", url);
                        intent.putExtra("convertActivityFromTranslucent", true);
                        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    } else if (context.getResources().getConfiguration().orientation == 2) {
                        this.f287181f.invoke(this.f287123e);
                        m2.j("GiftActivityJumpToastWidget", "change to portrait and show dialog", null);
                    } else {
                        Html5Info html5_info3 = finderJumpInfo.getHtml5_info();
                        int height_percent = html5_info3 != null ? html5_info3.getHeight_percent() : 0;
                        m2.j("GiftActivityJumpToastWidget", "show HalfScreenWebView heightPercent:" + height_percent, null);
                        if (height_percent < er.X || height_percent > er.Y) {
                            height_percent = 75;
                        }
                        float f16 = height_percent / 100;
                        m2.j("GiftActivityJumpToastWidget", "realScreenHeightPercent:" + f16, null);
                        q1 q1VarAa = ((o2) ((q2) bv4.n0.c(q2.class))).aa(context, url, null, new n1(f16, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097130, null));
                        this.f287182g = q1VarAa;
                        ((m1) q1VarAa).show();
                        Object obj = this.f287182g;
                        if (obj != null) {
                            ((r05.d) obj).f341338o = new i(this);
                        }
                    }
                }
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            m2.e("GiftActivityJumpToastWidget", "giftActivityJumpToastWidget jump click null", null);
        }
    }
}
