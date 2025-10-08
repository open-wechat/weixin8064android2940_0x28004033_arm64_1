package w55;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p7;
import java.util.Map;

/* loaded from: classes7.dex */
public class e implements p7 {
    public String a(Map map, int i16, Context context) {
        if (i16 == 721420337) {
            return context.getString(R.string.he9).toString();
        }
        if (map == null) {
            return null;
        }
        String str = i16 == 1075839025 ? ".msg.appmsg.extinfo.notifymsg.header" : null;
        if (i16 == 318767153) {
            String str2 = (String) map.get(".msg.fromusername");
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            str = ".msg.appmsg.mmreader.category.item.title";
            if (d3.F4(str2)) {
                String str3 = (String) map.get(".msg.appmsg.mmreader.category.item.title");
                return str3 == null ? "" : str3;
            }
            int iO = x8.O((String) map.get(".msg.appmsg.mmreader.template_header.ignore_hide_title_and_time"), 0) == 0 ? x8.O((String) map.get(".msg.appmsg.mmreader.template_header.hide_title_and_time"), 0) : 0;
            if (x8.O((String) map.get(".msg.appmsg.mmreader.template_header.hide_title"), 0) == 0 && iO == 0) {
                str = ".msg.appmsg.mmreader.template_header.title";
            }
            if (x8.O((String) map.get(".msg.appmsg.mmreader.category.item.template_op_type"), -1) == 2) {
                str = ".msg.appmsg.mmreader.template_detail.opitems.opitem.schedule_content";
            }
        }
        if (str == null) {
            return null;
        }
        String str4 = (String) map.get(str);
        boolean z17 = x8.f182599a;
        return str4 == null ? "" : str4;
    }
}
