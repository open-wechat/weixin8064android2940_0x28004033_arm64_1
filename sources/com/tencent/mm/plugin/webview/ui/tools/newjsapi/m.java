package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class m extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f176213d = new m();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String string;
        String string2;
        String string3;
        String string4;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseChatRoomMember", "handleMsg params:" + msg.f247333a, null);
        Context context = env.f247396a;
        if (context instanceof WebViewUI) {
            Object obj = msg.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            String str = (obj == null || (string4 = obj.toString()) == null) ? "" : string4;
            Object obj2 = msg.f247333a.get("chatRoomUserName");
            String str2 = (obj2 == null || (string3 = obj2.toString()) == null) ? "" : string3;
            Object obj3 = msg.f247333a.get("selectedUserNameList");
            String str3 = (obj3 == null || (string2 = obj3.toString()) == null) ? "" : string2;
            Object obj4 = msg.f247333a.get("allUserNameList");
            if (obj4 == null || (string = obj4.toString()) == null) {
                string = "";
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str4 : wk5.n0.b0(str3, new String[]{","}, false, 0, 6, null)) {
                if (!wk5.n0.K(str4)) {
                    arrayList.add(str4);
                }
            }
            for (String str5 : wk5.n0.b0(string, new String[]{","}, false, 0, 6, null)) {
                if (!wk5.n0.K(str5)) {
                    arrayList2.add(str5);
                }
            }
            HashMap map = new HashMap();
            com.tencent.mm.ui.oc ocVarStartActivityForResult = ((WebViewUI) context).startActivityForResult(((c90.r0) ((d90.e1) bv4.n0.c(d90.e1.class))).aa((AppCompatActivity) context, str, str2, arrayList, arrayList2));
            if (ocVarStartActivityForResult != null) {
                ((tc) ocVarStartActivityForResult).f196675a = new l(map, env, msg);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                map.put("errCode", -1);
                map.put("action", -1);
                env.f247399d.c(msg.f247558c, msg.f247564i + ":fail", map);
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 457;
    }

    @Override // gj4.q2
    public String c() {
        return "chooseChatRoomMember";
    }
}
