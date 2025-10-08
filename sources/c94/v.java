package c94;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.lx;
import java.util.Arrays;

/* loaded from: classes15.dex */
public abstract class v {
    public static final boolean a(Context context, int i16, boolean z16) {
        lx lxVar;
        kotlin.jvm.internal.o.g(context, "context");
        x74.d dVar = x74.d.f421293a;
        switch (i16) {
            case 0:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_DEFAULT;
                break;
            case 1:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_PLAYLIST_LIST;
                break;
            case 2:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_PLAYLIST;
                break;
            case 3:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_ALBUM;
                break;
            case 4:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_SINGER;
                break;
            case 5:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_RECOMMEND;
                break;
            case 6:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_BIZ_USER;
                break;
            case 7:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MP_ALBUM;
                break;
            case 8:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_PLAYLIST;
                break;
            case 9:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_NONMUSIC_PLAYLIST;
                break;
            case 10:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_RECOMMEND_MUSIC_PLAYLIST;
                break;
            case 11:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_RECOMMEND_NONMUSIC_PLAYLIST;
                break;
            case 12:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_RECOMMEND_MUSIC_RADIO;
                break;
            case 13:
            case 31:
            case 33:
            case 34:
            case 35:
            case 40:
            default:
                lxVar = null;
                break;
            case 14:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_SINGER_ALL_MUSIC;
                break;
            case 15:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_FRIEND_LIKE;
                break;
            case 16:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_SYSTEM_NONMUSIC;
                break;
            case 17:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_MV;
                break;
            case 18:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_CIRCLE_TOPIC;
                break;
            case 19:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_AUDIO_MP_AUTHOR;
                break;
            case 20:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_CATEGORY_LIST;
                break;
            case 21:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_TAG;
                break;
            case 22:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_SINGER_RADIO;
                break;
            case 23:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MULTI_SINGER_RADIO;
                break;
            case 24:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_CIRCLE;
                break;
            case 25:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_FRIEND_RECOMMEND_LIKE;
                break;
            case 26:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_TOPIC_PLAYLIST;
                break;
            case 27:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_DJ_RADIO;
                break;
            case 28:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_AUDIO_FINDER_AUTHOR;
                break;
            case 29:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_FRIEND_COMMEND_POST;
                break;
            case 30:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_AUDIO_RADIO_CHANNEL;
                break;
            case 32:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_CHAT_ROOM;
                break;
            case 36:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MY_AUDIO;
                break;
            case 37:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MUSIC_CHAT_PLAY_RADIO;
                break;
            case 38:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_CIRCLEX;
                break;
            case 39:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MIR_PLAYLIST;
                break;
            case 41:
                lxVar = lx.MMLISTEN_CATEGORY_TYPE_MY_MUSIC_COLLECTION;
                break;
        }
        boolean z17 = lxVar != null;
        if (!z17) {
            m2.s("MicroMsg.TingSupportUtils", "checkSupportCategoryItem not support categoryType: " + i16, null);
            if (z16) {
                String str = String.format("https://support.weixin.qq.com/update/?type=ting_category_item_%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                c(context, str);
            }
        }
        return z17;
    }

    public static final boolean b(Context context, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        boolean zN = x74.l.n(i16);
        if (!zN) {
            m2.s("MicroMsg.TingSupportUtils", "checkSupportListenItem not support listenType: " + i16, null);
            if (z16) {
                String str = String.format("https://support.weixin.qq.com/update/?type=ting_listen_item_%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                c(context, str);
            }
        }
        return zN;
    }

    public static final void c(Context context, String str) {
        m2.j("MicroMsg.TingSupportUtils", "gotoUpgradeWeb url: %s", str);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
