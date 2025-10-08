package org.chromium.net.impl;

/* loaded from: classes11.dex */
public class ImplVersion {
    private static final int API_LEVEL = 26;
    private static final String CRONET_VERSION = "119.0.6045.214";
    private static final String LAST_CHANGE = "5f553ed109919c043d444a7ab75005271dad04c7";

    private ImplVersion() {
    }

    public static int getApiLevel() {
        return 26;
    }

    public static String getCronetVersion() {
        return CRONET_VERSION;
    }

    public static String getCronetVersionWithLastChange() {
        return "119.0.6045.214@5f553ed1";
    }

    public static String getLastChange() {
        return LAST_CHANGE;
    }
}
