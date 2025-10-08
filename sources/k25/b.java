package k25;

import android.content.Context;
import bv4.n0;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.pluginsdk.ui.tools.h0;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import fn4.d;
import i40.d0;
import i40.g0;
import kotlin.jvm.internal.o;
import lf0.g;
import oy4.l;
import qn4.c;
import rn0.q;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f285850a = new b();

    public final void a(Context context, i8 i8Var, c liteAppMsg) {
        String string;
        o.g(context, "context");
        o.g(liteAppMsg, "liteAppMsg");
        d dVarP = liteAppMsg.p();
        fn4.b bVarO = liteAppMsg.o();
        String strK = bVarO != null ? bVarO.k() : null;
        if (!(strK == null || strK.length() == 0)) {
            m2.j("MicroMsg.ForwardChattingItemClickHelper", "app is from jsapi sendGameShareCard, not allow to click", null);
            return;
        }
        if (dVarP == null || (string = dVarP.getString(dVarP.f437858d + 0)) == null) {
            string = "";
        }
        d0 d0Var = new d0();
        if (x8.K0(string)) {
            q qVarU = q.u(i8Var != null ? i8Var.j() : null);
            if (qVarU == null) {
                m2.e("MicroMsg.ForwardChattingItemClickHelper", "unable to open, appMsg appId is null", null);
                return;
            }
            h0 h0Var = (h0) qVarU.x(h0.class);
            if (h0Var == null) {
                m2.e("MicroMsg.ForwardChattingItemClickHelper", "unable to open, content.piece is null", null);
                return;
            }
            if (x8.K0(h0Var.f181205b)) {
                m2.e("MicroMsg.ForwardChattingItemClickHelper", "unable to open, msg appId is null", null);
                return;
            }
            d0Var.f266620a = h0Var.f181205b;
            d0Var.f266621b = h0Var.f181206c;
            d0Var.f266622c = h0Var.f181207d;
            d0Var.f266625f = h0Var.f181209f;
            boolean z16 = h0Var.f181214k;
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            if (z16 && l.f323156b.a(RepairerConfigMvvmItem_AskShare.class, false)) {
                g gVar = new g();
                gVar.o("shareImageCardFlag", 1);
                liteAppReferrerInfo.extraData = gVar;
                d0Var.f266644y = liteAppReferrerInfo;
            }
        } else {
            d0Var.f266620a = string;
            d0Var.f266621b = dVarP != null ? dVarP.p() : null;
            d0Var.f266622c = dVarP != null ? dVarP.r() : null;
            d0Var.f266625f = dVarP != null ? dVarP.o() : null;
        }
        ((i) ((g0) n0.c(g0.class))).de(context, d0Var, new a());
    }
}
