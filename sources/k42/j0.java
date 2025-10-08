package k42;

import wq4.hh0;
import wq4.ih0;

/* loaded from: classes4.dex */
public abstract class j0 {
    public static final String a(a aVar) {
        kotlin.jvm.internal.o.g(aVar, "<this>");
        ih0 ih0Var = aVar.f286168a;
        if (ih0Var != null) {
            StringBuilder sb6 = new StringBuilder("is_merge=");
            sb6.append(ih0Var.getBoolean(2));
            sb6.append(" fg_config=[");
            hh0 hh0Var = (hh0) ih0Var.getCustom(1);
            sb6.append(hh0Var != null ? Integer.valueOf(hh0Var.getInteger(0)) : null);
            sb6.append(',');
            hh0 hh0Var2 = (hh0) ih0Var.getCustom(1);
            sb6.append(hh0Var2 != null ? Integer.valueOf(hh0Var2.getInteger(1)) : null);
            sb6.append("] discovery_config=[");
            hh0 hh0Var3 = (hh0) ih0Var.getCustom(0);
            sb6.append(hh0Var3 != null ? Integer.valueOf(hh0Var3.getInteger(0)) : null);
            sb6.append(',');
            hh0 hh0Var4 = (hh0) ih0Var.getCustom(0);
            sb6.append(hh0Var4 != null ? Integer.valueOf(hh0Var4.getInteger(1)) : null);
            sb6.append("] enter_sns_config=[");
            hh0 hh0Var5 = (hh0) ih0Var.getCustom(3);
            sb6.append(hh0Var5 != null ? Integer.valueOf(hh0Var5.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var6 = (hh0) ih0Var.getCustom(3);
            sb6.append(hh0Var6 != null ? Integer.valueOf(hh0Var6.getInteger(1)) : null);
            sb6.append("] exit_sns_config=[");
            hh0 hh0Var7 = (hh0) ih0Var.getCustom(4);
            sb6.append(hh0Var7 != null ? Integer.valueOf(hh0Var7.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var8 = (hh0) ih0Var.getCustom(4);
            sb6.append(hh0Var8 != null ? Integer.valueOf(hh0Var8.getInteger(1)) : null);
            sb6.append("] sns_expose_last_feed_config=[");
            hh0 hh0Var9 = (hh0) ih0Var.getCustom(5);
            sb6.append(hh0Var9 != null ? Integer.valueOf(hh0Var9.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var10 = (hh0) ih0Var.getCustom(5);
            sb6.append(hh0Var10 != null ? Integer.valueOf(hh0Var10.getInteger(1)) : null);
            sb6.append("] sns_expose_n_feed_config=[");
            hh0 hh0Var11 = (hh0) ih0Var.getCustom(6);
            sb6.append(hh0Var11 != null ? Integer.valueOf(hh0Var11.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var12 = (hh0) ih0Var.getCustom(6);
            sb6.append(hh0Var12 != null ? Integer.valueOf(hh0Var12.getInteger(1)) : null);
            sb6.append(", ");
            hh0 hh0Var13 = (hh0) ih0Var.getCustom(6);
            sb6.append(hh0Var13 != null ? Integer.valueOf(hh0Var13.getInteger(2)) : null);
            sb6.append("] sns_delivery_config=[");
            hh0 hh0Var14 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var14 != null ? Integer.valueOf(hh0Var14.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var15 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var15 != null ? Integer.valueOf(hh0Var15.getInteger(1)) : null);
            sb6.append(", ");
            hh0 hh0Var16 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var16 != null ? Integer.valueOf(hh0Var16.getInteger(4)) : null);
            sb6.append(", ");
            hh0 hh0Var17 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var17 != null ? Integer.valueOf(hh0Var17.getInteger(5)) : null);
            sb6.append(", ");
            hh0 hh0Var18 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var18 != null ? Boolean.valueOf(hh0Var18.getBoolean(7)) : null);
            sb6.append(", ");
            hh0 hh0Var19 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var19 != null ? Boolean.valueOf(hh0Var19.getBoolean(6)) : null);
            sb6.append(", ");
            hh0 hh0Var20 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var20 != null ? Integer.valueOf(hh0Var20.getInteger(8)) : null);
            sb6.append(", ");
            hh0 hh0Var21 = (hh0) ih0Var.getCustom(8);
            sb6.append(hh0Var21 != null ? Integer.valueOf(hh0Var21.getInteger(9)) : null);
            sb6.append("] sns_delivery_trigger_config=[");
            hh0 hh0Var22 = (hh0) ih0Var.getCustom(9);
            sb6.append(hh0Var22 != null ? Integer.valueOf(hh0Var22.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var23 = (hh0) ih0Var.getCustom(9);
            sb6.append(hh0Var23 != null ? Integer.valueOf(hh0Var23.getInteger(1)) : null);
            sb6.append("] app_push_trigger_config=[");
            hh0 hh0Var24 = (hh0) ih0Var.getCustom(10);
            sb6.append(hh0Var24 != null ? Integer.valueOf(hh0Var24.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var25 = (hh0) ih0Var.getCustom(10);
            sb6.append(hh0Var25 != null ? Integer.valueOf(hh0Var25.getInteger(1)) : null);
            sb6.append("] reddot_session_report_config=[");
            hh0 hh0Var26 = (hh0) ih0Var.getCustom(7);
            sb6.append(hh0Var26 != null ? Integer.valueOf(hh0Var26.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var27 = (hh0) ih0Var.getCustom(7);
            sb6.append(hh0Var27 != null ? Integer.valueOf(hh0Var27.getInteger(1)) : null);
            sb6.append(", ");
            hh0 hh0Var28 = (hh0) ih0Var.getCustom(7);
            sb6.append(hh0Var28 != null ? Integer.valueOf(hh0Var28.getInteger(3)) : null);
            sb6.append("]discovery_tab_expose_config=[");
            hh0 hh0Var29 = (hh0) ih0Var.getCustom(11);
            sb6.append(hh0Var29 != null ? Integer.valueOf(hh0Var29.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var30 = (hh0) ih0Var.getCustom(11);
            sb6.append(hh0Var30 != null ? Integer.valueOf(hh0Var30.getInteger(1)) : null);
            sb6.append("] discovery_tab_expose_social_hot_spot_config=[");
            hh0 hh0Var31 = (hh0) ih0Var.getCustom(15);
            sb6.append(hh0Var31 != null ? Integer.valueOf(hh0Var31.getInteger(0)) : null);
            sb6.append(", ");
            hh0 hh0Var32 = (hh0) ih0Var.getCustom(15);
            sb6.append(hh0Var32 != null ? Integer.valueOf(hh0Var32.getInteger(1)) : null);
            sb6.append(']');
            String string = sb6.toString();
            if (string != null) {
                return string;
            }
        }
        return "";
    }
}
