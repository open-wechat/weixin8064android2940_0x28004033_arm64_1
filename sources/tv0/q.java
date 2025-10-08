package tv0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.IOException;
import java.util.Map;
import wq4.gd;

/* loaded from: classes3.dex */
public class q implements u {

    /* renamed from: a, reason: collision with root package name */
    public gd f367133a = new gd();

    public static boolean b(Context context, gd gdVar, Rect rect) {
        m2.j("MicroMsg.SnsMpVideoShareObject", "onClick %s/%s", gdVar.f399823p, gdVar.f399816f);
        Intent intent = new Intent();
        intent.putExtra("show_search_chat_content_result", false);
        intent.putExtra("img_gallery_msg_id", 0);
        intent.putExtra("img_gallery_talker", gdVar.f399823p);
        intent.putExtra("img_gallery_chatroom_name", false);
        if (rect != null) {
            intent.putExtra("img_gallery_width", rect.right - rect.left).putExtra("img_gallery_height", rect.bottom - rect.top).putExtra("img_gallery_left", rect.left).putExtra("img_gallery_top", rect.top);
        }
        intent.putExtra("img_gallery_is_mp_video_without_msg", true);
        intent.putExtra("img_gallery_mp_video_click_from", 1);
        intent.putExtra("img_gallery_path", z2.a(gdVar.f399815e));
        intent.putExtra("show_enter_grid", false);
        intent.putExtra("KOpenArticleSceneFromScene", 2);
        try {
            intent.putExtra("img_gallery_mp_share_video_info", gdVar.toByteArray());
        } catch (IOException e16) {
            m2.e("MicroMsg.SnsMpVideoShareObject", "onClick toByteArray ex %s", e16.getMessage());
        }
        oq4.l.u(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", intent, null);
        ((Activity) context).overridePendingTransition(0, 0);
        return true;
    }

    public static gd c(String str, Map map) {
        gd gdVar = new gd();
        try {
            String str2 = str + ".mmbrandmpvideo";
            if (!map.isEmpty()) {
                if (map.containsKey(str2 + ".videoUrl")) {
                    String str3 = (String) map.get(str2 + ".mpUrl");
                    boolean z16 = x8.f182599a;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    gdVar.f399814d = str3;
                    String str5 = (String) map.get(str2 + ".videoUrl");
                    if (str5 == null) {
                        str5 = "";
                    }
                    gdVar.f399815e = str5;
                    String str6 = (String) map.get(str2 + ".url");
                    if (str6 == null) {
                        str6 = "";
                    }
                    gdVar.f399822o = str6;
                    String str7 = (String) map.get(str2 + ".title");
                    if (str7 == null) {
                        str7 = "";
                    }
                    gdVar.f399817g = str7;
                    String str8 = (String) map.get(str2 + ".videoVid");
                    if (str8 == null) {
                        str8 = "";
                    }
                    gdVar.f399816f = str8;
                    String str9 = (String) map.get(str2 + ".thumbUrl");
                    if (str9 == null) {
                        str9 = "";
                    }
                    gdVar.f399818h = str9;
                    String str10 = (String) map.get(str2 + ".bizUsrName");
                    if (str10 == null) {
                        str10 = "";
                    }
                    gdVar.f399823p = str10;
                    String str11 = (String) map.get(str2 + ".bizNickName");
                    if (str11 != null) {
                        str4 = str11;
                    }
                    gdVar.f399824q = str4;
                    gdVar.f399819i = (int) x8.B1((String) map.get(str2 + ".videoDuration"));
                    gdVar.f399820m = (int) x8.B1((String) map.get(str2 + ".thumbWidth"));
                    gdVar.f399821n = (int) x8.B1((String) map.get(str2 + ".thumbHeight"));
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsMpVideoShareObject", "parse error %s", e16.getMessage());
        }
        return gdVar;
    }

    @Override // tv0.u
    public String a() {
        gd gdVar = this.f367133a;
        StringBuilder sb6 = new StringBuilder();
        if (gdVar != null) {
            try {
                sb6.append("<mmbrandmpvideo>");
                sb6.append("<mpUrl>");
                sb6.append(x8.p(gdVar.f399814d));
                sb6.append("</mpUrl>");
                sb6.append("<thumbUrl>");
                sb6.append(x8.p(gdVar.f399818h));
                sb6.append("</thumbUrl>");
                sb6.append("<videoVid>");
                sb6.append(gdVar.f399816f);
                sb6.append("</videoVid>");
                sb6.append("<bizUsrName>");
                sb6.append(gdVar.f399823p);
                sb6.append("</bizUsrName>");
                sb6.append("<bizNickName>");
                sb6.append(gdVar.f399824q);
                sb6.append("</bizNickName>");
                sb6.append("<videoUrl>");
                sb6.append(x8.p(gdVar.f399815e));
                sb6.append("</videoUrl>");
                sb6.append("<url>");
                sb6.append(x8.p(gdVar.f399822o));
                sb6.append("</url>");
                sb6.append("<title>");
                sb6.append(x8.p(gdVar.f399817g));
                sb6.append("</title>");
                sb6.append("<videoDuration>");
                sb6.append(gdVar.f399819i);
                sb6.append("</videoDuration>");
                sb6.append("<thumbWidth>");
                sb6.append(gdVar.f399820m);
                sb6.append("</thumbWidth>");
                sb6.append("<thumbHeight>");
                sb6.append(gdVar.f399821n);
                sb6.append("</thumbHeight>");
                sb6.append("</mmbrandmpvideo>");
            } catch (Exception e16) {
                m2.e("MicroMsg.SnsMpVideoShareObject", "make content error %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }
}
