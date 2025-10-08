package w55;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p7;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class j {

    /* renamed from: a */
    public static final List f389080a;

    /* renamed from: b */
    public static final p7 f389081b;

    static {
        ArrayList arrayList = new ArrayList();
        f389080a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        f389081b = new e();
        arrayList.add(1075839025);
        arrayList.add(721420337);
        arrayList.add(318767153);
        arrayList2.add("offline_scan_result");
        arrayList2.add("follow_live");
        arrayList2.add("wechat_remind");
    }

    public static String a(int i16, Map map, boolean z16) {
        if (map != null) {
            if (i16 == 1075839025) {
                String str = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.finder_username");
                if (TextUtils.isEmpty(str)) {
                    return "follow_live";
                }
                return "follow_live" + str;
            }
            if (d(map, i16)) {
                return "wechat_remind";
            }
            if (i16 == 318767153 && !z16) {
                return (String) map.get(".msg.fromusername");
            }
        }
        return "";
    }

    public static String b(String str, String str2, Context context) {
        String str3;
        String string = null;
        Map mapC = da.c(str2, "msg", null);
        ((e) f389081b).getClass();
        if (str != null) {
            if (str.startsWith("follow_live") && mapC != null) {
                return (String) mapC.get(".msg.appmsg.extinfo.notifymsg.title.nickname");
            }
            if ("wechat_remind".equals(str)) {
                string = context.getString(R.string.hy_);
            } else if ("offline_scan_result".equals(str)) {
                string = context.getString(R.string.he7);
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            if (x8.O((String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.type"), 0) == 1) {
                String str4 = (String) mapC.get(".msg.appmsg.mmreader.template_detail.template_ext.app.display_name");
                if (str4 != null) {
                    return str4;
                }
            } else if (x8.O((String) mapC.get(".msg.appmsg.mmreader.template_header.show_icon_and_display_name"), 0) != 0 && (str3 = (String) mapC.get(".msg.appmsg.mmreader.template_header.display_name")) != null) {
                return str3;
            }
        }
        return "";
    }

    public static Map c(i8 i8Var) {
        if (TextUtils.isEmpty(i8Var.j())) {
            return null;
        }
        return da.c(i8Var.j(), "msg", null);
    }

    public static boolean d(Map map, int i16) {
        return i16 == 318767153 && map != null && x8.O((String) map.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1) == 2;
    }

    public static boolean e(i8 i8Var) {
        if (i8Var != null) {
            if (((ArrayList) f389080a).contains(Integer.valueOf(i8Var.getType()))) {
                return true;
            }
        }
        return false;
    }
}
