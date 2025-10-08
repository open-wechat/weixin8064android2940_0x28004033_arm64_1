package cu1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.EmojiStoreTopicUI;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hu1.r;
import java.util.ArrayList;
import java.util.Collections;
import l44.a0;
import vr.v1;
import wq4.gg0;
import wq4.rf0;
import wq4.xf0;

/* loaded from: classes10.dex */
public abstract class m {
    public static void a(Context context, rf0 rf0Var, boolean z16) {
        if (rf0Var == null) {
            m2.j("MicroMsg.emoji.EmojiUINavigatorMgr", "banner is null. do nothing", null);
            return;
        }
        int i16 = rf0Var.f409008i;
        if (i16 == 0) {
            m2.j("MicroMsg.emoji.EmojiUINavigatorMgr", "MM_EMOTION_BANNER_SET_NULL do nothing", null);
            g0.INSTANCE.c(13223, 1, Integer.valueOf(rf0Var.f409006g), rf0Var.f409004e, 0, 0);
            return;
        }
        if (i16 == 1) {
            if (z16) {
                b(context, rf0Var, true, 15, 8);
            } else {
                b(context, rf0Var, true, 3, 5);
            }
            g0.INSTANCE.c(13223, 1, Integer.valueOf(rf0Var.f409006g), rf0Var.f409004e, 0, 4);
            return;
        }
        if (i16 == 2) {
            String str = rf0Var.f409005f;
            String str2 = rf0Var.f409004e;
            if (EmojiLogic.t().booleanValue()) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str2);
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intent, context);
            } else {
                ((a0) n0.c(a0.class)).b8(context);
            }
            g0.INSTANCE.c(13223, 1, Integer.valueOf(rf0Var.f409006g), rf0Var.f409004e, 0, 3);
            return;
        }
        if (i16 != 3) {
            if (i16 == 4) {
                f(context, rf0Var.f409006g, rf0Var.f409004e, rf0Var.f409010n, rf0Var.f409009m, rf0Var.f409007h, 10001);
                g0.INSTANCE.c(13223, 1, Integer.valueOf(rf0Var.f409006g), rf0Var.f409004e, 0, 1);
                return;
            }
            if (i16 != 5) {
                m2.j("MicroMsg.emoji.EmojiUINavigatorMgr", "Unkown type do nothing. SetType:%d", Integer.valueOf(i16));
                return;
            }
            if (!EmojiLogic.t().booleanValue()) {
                ((a0) n0.c(a0.class)).b8(context);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("appId", rf0Var.f409014r.f409847d);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, rf0Var.f409014r.f409848e);
            bundle.putString("query", "SetKey=" + rf0Var.f409013q);
            ((com.tencent.mm.feature.lite.i) ((i40.g0) n0.c(i40.g0.class))).ae(context, bundle, true, true, new l());
            return;
        }
        int i17 = rf0Var.f409006g;
        String str3 = rf0Var.f409004e;
        String str4 = rf0Var.f409010n;
        String str5 = rf0Var.f409009m;
        String str6 = rf0Var.f409007h;
        if (EmojiLogic.t().booleanValue()) {
            Intent intent2 = new Intent();
            intent2.setClass(context, EmojiStoreTopicUI.class);
            intent2.putExtra("topic_id", i17);
            intent2.putExtra("topic_name", str3);
            intent2.putExtra("topic_ad_url", str6);
            intent2.putExtra("topic_icon_url", str5);
            intent2.putExtra("topic_desc", str4);
            if (z16) {
                intent2.putExtra("extra_scence", 15);
            } else {
                intent2.putExtra("extra_scence", 3);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startEmotionList", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startEmotionList", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            ((a0) n0.c(a0.class)).b8(context);
        }
        g0.INSTANCE.c(13223, 1, Integer.valueOf(rf0Var.f409006g), rf0Var.f409004e, 0, 2);
    }

    public static void b(Context context, rf0 rf0Var, boolean z16, int i16, int i17) {
        xf0 xf0Var = new xf0();
        String str = rf0Var.f409011o;
        xf0Var.f414252d = str;
        xf0Var.f414254f = rf0Var.f409004e;
        xf0Var.f414255g = rf0Var.f409010n;
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        hu1.a0 a0Var = new hu1.a0(str, xf0Var, null);
        a0Var.f383223f = i17;
        a0Var.f383170a = i16;
        a0Var.f383228k = true;
        r.f265228a.a(context, a0Var);
    }

    public static void c(Context context, gg0 gg0Var, boolean z16, int i16, int i17, int i18, String str, int i19, EmoticonStoreActionStruct emoticonStoreActionStruct, boolean z17) {
        d(context, gg0Var, z16, i16, i17, i18, str, i19, emoticonStoreActionStruct, z17, "");
    }

    public static void d(Context context, gg0 gg0Var, boolean z16, int i16, int i17, int i18, String str, int i19, EmoticonStoreActionStruct emoticonStoreActionStruct, boolean z17, String str2) {
        if (gg0Var == null) {
            m2.j("MicroMsg.emoji.EmojiUINavigatorMgr", "get detail intent failed. summary is null.", null);
            return;
        }
        pt1.i iVar = new pt1.i(gg0Var);
        if (emoticonStoreActionStruct != null) {
            iVar.f330612k = emoticonStoreActionStruct.f53316p;
        }
        String str3 = gg0Var.f399871d;
        boolean z18 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        hu1.a0 a0Var = new hu1.a0(str3, null, iVar);
        a0Var.f383223f = i19;
        a0Var.f383170a = i16;
        a0Var.f383228k = z17;
        if (str2 == null) {
            str2 = "";
        }
        a0Var.f383172c = str2;
        if (!x8.K0(str)) {
            kotlin.jvm.internal.o.g(str, "<set-?>");
            a0Var.f383224g = str;
        }
        if (emoticonStoreActionStruct != null) {
            String strM = emoticonStoreActionStruct.m();
            kotlin.jvm.internal.o.g(strM, "<set-?>");
            a0Var.f383229l = strM;
        }
        r.f265228a.a(context, a0Var);
    }

    public static void e(Context context, gg0 gg0Var, boolean z16, int i16, int i17, int i18, String str, int i19, boolean z17) {
        c(context, gg0Var, z16, i16, i17, i18, str, i19, null, z17);
    }

    public static void f(Context context, int i16, String str, String str2, String str3, String str4, int i17) {
        if (!EmojiLogic.t().booleanValue()) {
            ((a0) n0.c(a0.class)).b8(context);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(context, EmojiStoreV3SingleProductAlbumUI.class);
        intent.putExtra("set_id", i16);
        intent.putExtra("set_title", str);
        intent.putExtra("set_desc", str2);
        intent.putExtra("set_iconURL", str3);
        intent.putExtra("headurl", str4);
        intent.putExtra("entrance_scene", i17);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3SingleProductAlbumUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/emoji/mgr/EmojiUINavigatorMgr", "startV3SingleProductAlbumUI", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
