package jy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f284695a = new LinkedHashMap();

    public static final boolean a(String str) {
        SnsMethodCalculate.markStartTimeMs("isBusy", "com.tencent.mm.plugin.sns.ui.animation.ItemBusyManager");
        Map map = f284695a;
        if (str == null) {
            str = "";
        }
        Boolean bool = (Boolean) ((LinkedHashMap) map).get(str);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        SnsMethodCalculate.markEndTimeMs("isBusy", "com.tencent.mm.plugin.sns.ui.animation.ItemBusyManager");
        return zBooleanValue;
    }

    public static final void b(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setBusy", "com.tencent.mm.plugin.sns.ui.animation.ItemBusyManager");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("setBusy", "com.tencent.mm.plugin.sns.ui.animation.ItemBusyManager");
            return;
        }
        f284695a.put(str, Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("setBusy", "com.tencent.mm.plugin.sns.ui.animation.ItemBusyManager");
    }
}
