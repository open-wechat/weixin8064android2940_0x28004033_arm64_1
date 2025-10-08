package bn3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import dl.d4;
import gj4.y2;
import java.util.HashMap;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes4.dex */
public final class d extends cn3.c {

    /* renamed from: e */
    public static final d f17127e = new d();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String str;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str2 = (String) ((HashMap) msg.f247333a).get("sessionId");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = (String) ((HashMap) msg.f247333a).get("content");
        if (str4 == null) {
            str4 = "";
        }
        m2.j("MicroMsg.JsApiCollect", "ScanJsApi-Call:collect sessionId: %s, content: %s", str2, str4);
        if (str4.length() == 0) {
            m2.e("MicroMsg.JsApiCollect", "ScanJsApi-Call collect content is empty", null);
        } else {
            oh5.g gVar = qn3.d.f338224a;
            qn3.a aVar = (qn3.a) qn3.d.f338225b.get(str2);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            bm0Var.g(27);
            boolean z16 = x8.f182599a;
            bm0Var.c(System.currentTimeMillis());
            tl0Var.o(bm0Var);
            d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212561e = str4;
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 1;
            bm0 bm0Var2 = tl0Var.f410836d;
            if (bm0Var2 != null) {
                if (aVar != null && (str = aVar.f338216a) != null) {
                    str3 = str;
                }
                bm0Var2.e(str3);
            }
            Context context = env.f247396a;
            if (context instanceof Activity) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                d4Var.f212565i = (Activity) context;
            }
            MMWebView mMWebView = env.f247400e;
            View view = (View) (mMWebView != null ? mMWebView.getParent() : null);
            ViewGroup viewGroup = (ViewGroup) (view != null ? view.getRootView() : null);
            d4Var.f212567k = viewGroup != null ? viewGroup.getChildAt(0) : null;
            d4Var.f212569m = 43;
            doFavoriteEvent.e();
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "collect";
    }
}
