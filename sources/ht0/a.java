package ht0;

import com.tencent.mm.protobuf.g;
import java.util.LinkedList;
import wq4.lv3;
import wq4.u20;

/* loaded from: classes8.dex */
public abstract class a {
    public static final String a(u20 u20Var) {
        if (u20Var == null) {
            return "CommRequestSource{NULL}";
        }
        return "CommRequestSource{open_scene=" + u20Var.f411237d + ", is_pre_hot=" + u20Var.f411238e + ", sync_type=" + u20Var.f411239f + '}';
    }

    public static final String b(lv3 lv3Var) {
        String str;
        String str2;
        StringBuilder sb6 = new StringBuilder("LaunchWxaAppResponse{");
        String str3 = "NULL";
        String string = str3;
        if (lv3Var != null) {
            if (lv3Var.f404430e == null) {
                str = "NULL_API_INFO";
            } else {
                StringBuilder sb7 = new StringBuilder("api_info~ fg:");
                g gVar = lv3Var.f404430e.f401144d;
                Object objValueOf = str3;
                if (gVar != null) {
                    objValueOf = Integer.valueOf(gVar.f181696a.length);
                }
                sb7.append(objValueOf);
                String string2 = sb7.toString();
                LinkedList linkedList = lv3Var.f404430e.f401145e;
                if (linkedList != null) {
                    if (linkedList.size() > 0) {
                        string2 = string2 + " | bg:" + ((g) lv3Var.f404430e.f401145e.get(0)).f181696a.length;
                    }
                    if (lv3Var.f404430e.f401145e.size() > 1) {
                        string2 = string2 + " | suspend:" + ((g) lv3Var.f404430e.f401145e.get(1)).f181696a.length;
                    }
                }
                str = string2 + '~';
            }
            StringBuilder sb8 = new StringBuilder();
            sb8.append(str);
            if (lv3Var.f404429d == null) {
                str2 = " || NULL_LAUNCH";
            } else {
                str2 = " || launch " + lv3Var.f404429d.f399419d;
            }
            sb8.append(str2);
            string = sb8.toString();
        }
        sb6.append(string);
        sb6.append('}');
        return sb6.toString();
    }
}
