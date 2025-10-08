package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f160178a = new HashMap();

    static {
        new m9().b(new n4());
        new h04.d().b(new o4());
    }

    public static final /* synthetic */ HashMap a() {
        SnsMethodCalculate.markStartTimeMs("access$getExportProgressMap$p", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager");
        HashMap map = f160178a;
        SnsMethodCalculate.markEndTimeMs("access$getExportProgressMap$p", "com.tencent.mm.plugin.sns.ui.GlobalSightExportProgressManager");
        return map;
    }
}
