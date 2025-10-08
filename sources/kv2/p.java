package kv2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.plugin.webview.luggage.FavUrlTask;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.jsapi.w3;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.y94;

/* loaded from: classes6.dex */
public class p extends a {

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.snackbar.g f294271b;

    public p(int i16) {
        super(i16);
        this.f294271b = new o(this);
    }

    @Override // kv2.a
    public void b(Context context, e0 e0Var, y94 y94Var) {
        Bundle bundle = new Bundle();
        bundle.putLong("msg_id", e0Var.f443453n.getLong("msg_id", Long.MIN_VALUE));
        Bundle bundle2 = e0Var.f443453n;
        bundle.putString("msg_talker", bundle2.getString("msg_talker"));
        bundle.putString("sns_local_id", bundle2.getString("sns_local_id"));
        bundle.putInt("news_svr_id", bundle2.getInt("news_svr_id", 0));
        bundle.putString("news_svr_tweetid", bundle2.getString("news_svr_tweetid"));
        bundle.putInt("message_index", bundle2.getInt("message_index", 0));
        String strU = e0Var.u();
        String strS = e0Var.s();
        bundle.putString("rawUrl", strS);
        if (!x8.K0(strS) && strS.endsWith("#rd")) {
            String strSubstring = strS.substring(0, strS.length() - 3);
            if (!x8.K0(strU) && !strU.startsWith(strSubstring)) {
                bundle.putString("rawUrl", strU);
                bundle.putLong("msg_id", Long.MIN_VALUE);
            }
        } else if (!x8.K0(strU) && !strU.startsWith(strS)) {
            bundle.putString("rawUrl", strU);
            bundle.putLong("msg_id", Long.MIN_VALUE);
            bundle.putString("sns_local_id", "");
        }
        bundle.putString("preChatName", bundle2.getString("preChatName"));
        bundle.putInt("preMsgIndex", bundle2.getInt("preMsgIndex", 0));
        bundle.putString("prePublishId", bundle2.getString("prePublishId"));
        bundle.putString("preUsername", bundle2.getString("preUsername"));
        FavUrlTask favUrlTask = new FavUrlTask();
        favUrlTask.f172080f = 1;
        favUrlTask.f172081g = bundle;
        favUrlTask.e();
        if (favUrlTask.f172082h) {
            w3.f172462f = 1;
            e0Var.f443451i.c(new n(this));
        } else {
            r02.e eVar = (r02.e) n0.c(r02.e.class);
            com.tencent.mm.ui.widget.snackbar.g gVar = this.f294271b;
            ((a00.e) eVar).getClass();
            o1.g(favUrlTask.f172084m, 35, (Activity) context, gVar);
        }
    }
}
