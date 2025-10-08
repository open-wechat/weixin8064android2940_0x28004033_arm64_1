package com.tencent.mm.ui.contact;

import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.repairer.config.forward.RepairerConfigRecentForwardCount;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j3 {
    public static void a(String str) {
        if (str.endsWith("@kefu.openim")) {
            return;
        }
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(str);
    }

    public static List b() {
        wu4.j jVarDa = ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da();
        jVarDa.getClass();
        List listD = jVarDa.d(wu4.b.a(), qy1.d.g().c(new RepairerConfigRecentForwardCount()), 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentForwardInfoStorage", "[query] list size=" + listD.size(), null);
        return listD;
    }

    public static List c() {
        wu4.j jVarDa = ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da();
        jVarDa.getClass();
        List listD = jVarDa.d(wu4.b.a(), qy1.d.g().c(new RepairerConfigRecentForwardCount()), 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentForwardInfoStorage", "[query] list size=" + listD.size(), null);
        return listD;
    }

    public static List d() {
        return ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().e();
    }
}
