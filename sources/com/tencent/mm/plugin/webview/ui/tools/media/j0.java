package com.tencent.mm.plugin.webview.ui.tools.media;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.x2;
import java.util.HashMap;
import wq4.gd;

/* loaded from: classes3.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f175731a = new j0();

    public final void a(String toUser, gd msgInfo, String str, com.tencent.mm.ipcinvoker.r callback) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        MpVideoDataParcelable mpVideoDataParcelable = new MpVideoDataParcelable();
        mpVideoDataParcelable.f175670d = toUser;
        mpVideoDataParcelable.f175672f = str;
        mpVideoDataParcelable.f175674h = msgInfo;
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, mpVideoDataParcelable, h0.class, callback);
    }

    public final void b(Context context, String str, String str2, String str3, String str4, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        HashMap map = new HashMap();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("img_url", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("desc", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
        String str5 = x2.f199132a;
        if (str4 != null) {
            str5 = str4;
        }
        kotlin.jvm.internal.o.f(str5, "nullAs(...)");
        map.put("url", str5);
        m2.j("MicroMsg.MPVideoTransmit", "transmitMpVideoMsg, img_url=%s, desc=%s, title=%s, url=%s", map.get("img_url"), map.get("desc"), map.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE), str4);
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("scene_from", i16);
        intent.putExtra("is_mp_video", true);
        intent.putExtra("Retr_Msg_Type", 1);
        intent.putExtra("mutil_select_is_ret", true);
        intent.putExtra("webview_params", map);
        oq4.l.v(context, ".ui.transmit.SelectConversationUI", intent, 203);
    }
}
