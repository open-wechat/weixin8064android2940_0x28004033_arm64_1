package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.vfs.q7;

/* loaded from: classes6.dex */
public abstract class c1 {

    /* renamed from: a, reason: collision with root package name */
    public static final rj.l f86678a = new rj.l(10);

    /* renamed from: b, reason: collision with root package name */
    public static final String f86679b = q7.b("AppBrandMultiTask") + "/app_brand_snapshot/";

    public static String a(String str) {
        return f86679b + ("app_brand_task_image_" + str) + ResourcesUtils.JPG;
    }
}
