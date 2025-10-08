package com.tencent.mm.plugin.expansions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class SoDepsAnalysis {
    private static Map<String, List<String>> deliveryDepsMap = new HashMap();
    private static Map<String, List<String>> baseDepsMap = new HashMap();

    static {
        initDeliveryMap();
        initBaseMap();
    }

    public static Map<String, List<String>> getBaseDepsMap() {
        return baseDepsMap;
    }

    public static Map<String, List<String>> getDeliveryDepsMap() {
        return deliveryDepsMap;
    }

    private static void initBaseMap() {
    }

    private static void initDeliveryMap() {
    }
}
