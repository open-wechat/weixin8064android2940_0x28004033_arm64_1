package j42;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.ia;
import rg0.j1;
import wq4.a72;
import wq4.ak2;
import wq4.bb2;
import wq4.bd2;
import wq4.cf2;
import wq4.es0;
import wq4.ex0;
import wq4.ir0;
import wq4.jp1;
import wq4.mj;
import wq4.nn2;
import wq4.nr0;
import wq4.q04;
import wq4.sw0;
import wq4.zd2;

/* loaded from: classes2.dex */
public abstract class a0 {
    public static final boolean a(FinderItem finderItem, boolean z16, int i16) {
        FinderObject feedObject;
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119309ya).getValue()).p()).intValue();
        int iR = j1.u().d().r(y2.USERINFO_FINDER_COMMENT_EMOTICON_SWITCH_INT_SYNC, 0);
        if (iIntValue == -1) {
            iIntValue = iR;
        }
        if (z16) {
            return iIntValue == 1 && (32768 & i16) > 0;
        }
        boolean zIsQAFeed = finderItem != null ? finderItem.isQAFeed() : false;
        if (iIntValue != 1 || zIsQAFeed) {
            return false;
        }
        return (((finderItem == null || (feedObject = finderItem.getFeedObject()) == null) ? 0 : feedObject.getPermissionFlag()) & 1024) == 0;
    }

    public static final boolean b(FinderItem finderItem, boolean z16, int i16) {
        FinderObject feedObject;
        zd2 object_extend;
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.Ba).getValue()).p()).intValue();
        int iR = j1.u().d().r(y2.USERINFO_FINDER_COMMENT_IMAGE_SWITCH_INT_SYNC, 0);
        if (iIntValue == -1) {
            iIntValue = iR;
        }
        if (z16) {
            return iIntValue == 1 && (i16 & 16384) > 0;
        }
        boolean zIsQAFeed = finderItem != null ? finderItem.isQAFeed() : false;
        if (iIntValue != 1 || zIsQAFeed) {
            return false;
        }
        return (((finderItem == null || (feedObject = finderItem.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null) ? 0L : object_extend.getLong(30)) & 4096) == 0;
    }

    public static final void c(FinderItem finderItem, Intent intent, Context context) {
        a72 location;
        ex0 extReading;
        LinkedList<nn2> short_title;
        nn2 nn2Var;
        String string;
        es0 client_draft_ext_info;
        sw0 sw0Var;
        String username;
        String headUrl;
        kotlin.jvm.internal.o.g(finderItem, "<this>");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(context, "context");
        int mediaType = finderItem.getMediaType();
        if (mediaType == 2 || mediaType == 4) {
            intent.putExtra("postType", finderItem.getMediaType());
        } else {
            intent.removeExtra("postType");
        }
        intent.putExtra("isLongVideoPost", finderItem.isLongVideo());
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc != null && (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) != null && (sw0Var = (sw0) client_draft_ext_info.getCustom(1)) != null) {
            intent.putExtra("saveActivity", true);
            intent.putExtra("key_activity_type", sw0Var.getInteger(14) == 0 ? 101 : 102);
            String str = "";
            if (sw0Var.getInteger(14) == 0) {
                username = np2.c.e(context);
            } else {
                FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                if (finderContact == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
            }
            intent.putExtra("key_user_name", username);
            FinderContact finderContact2 = (FinderContact) sw0Var.getCustom(1);
            intent.putExtra("key_nick_name", finderContact2 != null ? finderContact2.getNickname() : null);
            intent.putExtra("key_cover_url", sw0Var.getString(5));
            intent.putExtra("key_activity_display_mask", sw0Var.getLong(17));
            FinderContact finderContact3 = (FinderContact) sw0Var.getCustom(1);
            if (finderContact3 != null && (headUrl = finderContact3.getHeadUrl()) != null) {
                str = headUrl;
            }
            intent.putExtra("key_avatar_url", str);
            intent.putExtra("key_topic_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_name", sw0Var.getString(2));
            intent.putExtra("key_activity_desc", sw0Var.getString(3));
            intent.putExtra("key_activity_end_time", sw0Var.getLong(13));
            intent.putExtra("key_activity_src_type", "key_scene_from_profile");
        }
        intent.putExtra("saveDesc", finderItem.getDescription());
        FinderObjectDesc objectDesc2 = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc2 != null && (short_title = objectDesc2.getShort_title()) != null && (nn2Var = (nn2) ph5.n0.X(short_title)) != null && (string = nn2Var.getString(0)) != null) {
            if (string.length() > 0) {
                intent.putExtra("saveShortTitle", string);
            }
        }
        intent.putExtra("ORIGIN_POST_FLAG", finderItem.getFeedObject().getShowOriginal() ? 1L : 0L);
        FinderObjectDesc objectDesc3 = finderItem.getFeedObject().getObjectDesc();
        if ((objectDesc3 != null ? objectDesc3.getLocation() : null) == null) {
            intent.putExtra("saveLocation", false);
        } else {
            intent.putExtra("saveLocation", true);
            FinderObjectDesc objectDesc4 = finderItem.getFeedObject().getObjectDesc();
            if (objectDesc4 != null && (location = objectDesc4.getLocation()) != null) {
                intent.putExtra("get_poi_name", location.getString(3));
                intent.putExtra("get_city", location.getString(2));
                intent.putExtra("get_lat", location.getFloat(1));
                intent.putExtra("get_lng", location.getFloat(0));
                intent.putExtra("get_poi_address", location.getString(4));
                intent.putExtra("get_poi_classify_id", location.getString(5));
            }
        }
        FinderObjectDesc objectDesc5 = finderItem.getFeedObject().getObjectDesc();
        if (objectDesc5 == null || (extReading = objectDesc5.getExtReading()) == null) {
            return;
        }
        intent.putExtra("saveExtendReadingLink", extReading.getString(0));
        intent.putExtra("saveExtendReadingTitle", extReading.getString(1));
        intent.putExtra("saveExtendReadingStyle", extReading.getInteger(3));
    }

    public static final List d(List list, Class clazz) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (clazz.isInstance(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final mj e(FinderItem finderItem) {
        FinderContact contact;
        LinkedList<ir0> bind_info;
        Object next;
        nr0 nr0Var;
        LinkedList list;
        kotlin.jvm.internal.o.g(finderItem, "<this>");
        jp1 liveInfo = finderItem.getLiveInfo();
        if (!ah0.v.y(liveInfo != null ? liveInfo.getInteger(37) : 0, 64) || (contact = finderItem.getFeedObject().getContact()) == null || (bind_info = contact.getBind_info()) == null) {
            return null;
        }
        Iterator<T> it = bind_info.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ir0) next).getInteger(0) == 4) {
                break;
            }
        }
        ir0 ir0Var = (ir0) next;
        if (ir0Var == null || (nr0Var = (nr0) ir0Var.getCustom(4)) == null || (list = nr0Var.getList(0)) == null) {
            return null;
        }
        return (mj) ph5.n0.X(list);
    }

    public static final boolean f(FinderItem finderItem) {
        kotlin.jvm.internal.o.g(finderItem, "<this>");
        if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            return false;
        }
        FinderObject finderObject = finderItem.getFinderObject();
        oh5.g gVar = i0.f276623a;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        if (!((finderObject.getPermissionFlag() & 8) == 0)) {
            return false;
        }
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        if (ak2Var != null && ak2Var.getInteger(0) == 1) {
            return false;
        }
        if (finderItem.isLongVideo()) {
            return true;
        }
        FinderObjectDesc objectDesc = finderItem.getFeedObject().getObjectDesc();
        bd2 feedBgmInfo = objectDesc != null ? objectDesc.getFeedBgmInfo() : null;
        boolean z16 = feedBgmInfo != null && feedBgmInfo.getInteger(2) == 1;
        boolean z17 = (feedBgmInfo != null ? (bb2) feedBgmInfo.getCustom(0) : null) != null;
        String string = feedBgmInfo != null ? feedBgmInfo.getString(1) : null;
        boolean z18 = !(string == null || string.length() == 0);
        int mediaType = finderItem.getMediaType();
        if (mediaType != 2) {
            if (mediaType != 4) {
                return false;
            }
            if (feedBgmInfo != null && !z16) {
                return false;
            }
        } else if (!z16 || !z17 || !z18) {
            return false;
        }
        return true;
    }

    public static final boolean g(FinderItem finderItem, boolean z16) {
        LinkedList<q04> mediaList;
        q04 q04Var;
        cf2 cf2Var;
        if (finderItem != null && (mediaList = finderItem.getMediaList()) != null && (q04Var = (q04) ph5.n0.X(mediaList)) != null) {
            float f16 = q04Var.getFloat(4);
            float fB = q04Var.getFloat(5);
            if (z16 && (cf2Var = (cf2) q04Var.getCustom(45)) != null) {
                if (!(!cf2Var.getBoolean(2) && cf2Var.getBoolean(1))) {
                    cf2Var = null;
                }
                if (cf2Var != null) {
                    fB = fi5.d.b(fB * (cf2Var.getFloat(4) - cf2Var.getFloat(3)));
                }
            }
            if (f16 > fB) {
                return true;
            }
        }
        return false;
    }

    public static final boolean h(FinderItem finderItem) {
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderObject feedObject;
        if (!g(finderItem, !((finderItem == null || (feedObject = finderItem.getFeedObject()) == null) ? false : i0.y(feedObject, true)))) {
            return false;
        }
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            return false;
        }
        return !(finderItem != null && (mediaList = finderItem.getMediaList()) != null && (q04Var = (q04) ph5.n0.X(mediaList)) != null && e0.a(q04Var) == 1);
    }
}
