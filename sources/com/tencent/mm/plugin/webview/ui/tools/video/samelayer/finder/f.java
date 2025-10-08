package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.Iterator;
import kotlin.Metadata;
import org.json.JSONObject;
import pp2.f5;
import wq4.st2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/f;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class f implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        st2 st2Var;
        WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo webViewVideoFinderActionHandler$EnterFinderFullScreenInfo = (WebViewVideoFinderActionHandler$EnterFinderFullScreenInfo) obj;
        if (webViewVideoFinderActionHandler$EnterFinderFullScreenInfo != null && (st2Var = webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176792d) != null) {
            m2.j("MicroMsg.WebViewVideoFinderActionHandler", "enterFinderFullScreen invoke localFeedId: %s", st2Var.getString(20));
            f5 f5Var = (f5) n0.c(f5.class);
            FinderObject finderObject = (FinderObject) st2Var.getCustom(0);
            long id6 = finderObject != null ? finderObject.getId() : -1L;
            String string = st2Var.getString(1);
            String str = string == null ? "" : string;
            String string2 = st2Var.getString(2);
            String str2 = string2 == null ? "" : string2;
            int integer = st2Var.getInteger(4);
            String string3 = st2Var.getString(5);
            ((w6) f5Var).Hg(id6, str, "", str2, integer, string3 == null ? "" : string3, st2Var.getInteger(13), st2Var.getLong(11), st2Var.getLong(12), st2Var.getInteger(14), st2Var.getInteger(15), st2Var.getString(6), st2Var.getString(7), st2Var.getBoolean(21));
            lf0.g gVar = new lf0.g();
            gVar.o("playBackTime", st2Var.getInteger(16));
            gVar.r("isPause", st2Var.getBoolean(17));
            gVar.n("playbackRate", st2Var.getDouble(18));
            gVar.r("showBarrage", st2Var.getBoolean(19));
            gVar.h("feedID", st2Var.getString(20));
            gVar.h("mediaId", st2Var.getString(1));
            if (webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176793e.length() > 0) {
                JSONObject jSONObject = new JSONObject(webViewVideoFinderActionHandler$EnterFinderFullScreenInfo.f176793e);
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.o.d(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    gVar.h(next, jSONObject.opt(next));
                }
            }
            ((f5) n0.c(f5.class)).getClass();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jY = v.Y(st2Var.getString(20));
            FinderObject finderObject2 = (FinderObject) st2Var.getCustom(0);
            String objectNonceId = finderObject2 != null ? finderObject2.getObjectNonceId() : null;
            if (jY == 0) {
                m2.j("FinderRouterApi", "enterProfileForWxPay exportId empty", null);
            } else {
                int iOptInt = gVar.optInt("playBackTime");
                boolean zOptBoolean = gVar.optBoolean("isPause");
                double dOptDouble = gVar.optDouble("playbackRate");
                gVar.optBoolean("showBarrage");
                String strOptString = gVar.optString("mediaId");
                int iOptInt2 = gVar.optInt("requestScene", 3);
                m2.j("FinderRouterApi", "enterFeedForWxPay feedId:" + jY + " exportId:null, enterCommentScene:184", null);
                Intent intent = new Intent();
                intent.putExtra("feed_object_id", jY);
                intent.putExtra("feed_encrypted_object_id", (String) null);
                if (objectNonceId == null) {
                    objectNonceId = "";
                }
                intent.putExtra("feed_object_nonceId", objectNonceId);
                intent.putExtra("key_need_related_list", true);
                intent.putExtra("key_comment_scene", 184);
                intent.putExtra("KEY_VIDEO_START_PLAY_TIME_MS", iOptInt);
                intent.putExtra("KEY_VIDEO_CLEAR_VIDEO_CACHE", true);
                intent.putExtra("KEY_VIDEO_PLAY_SPEED_RATIO", (float) dOptDouble);
                intent.putExtra("KEY_VIDEO_IS_PAUSE", zOptBoolean);
                intent.putExtra("KEY_VIDEO_MEDIA_ID", strOptString);
                intent.putExtra("key_reuqest_scene", iOptInt2);
                ((w6) ((f5) n0.c(f5.class))).Rb(26, 33, 184, intent);
                ((j0) n0.c(j0.class)).Je(context, intent, false);
            }
        }
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
