package lx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import nt0.b2;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f301288a = new HashMap();

    public static void a(int i16, int i17, String str) {
        SnsMethodCalculate.markStartTimeMs("saveState", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        if (b2.X()) {
            SnsMethodCalculate.markEndTimeMs("saveState", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        } else {
            f301288a.put(Integer.valueOf(i16), new a(i17, str));
            SnsMethodCalculate.markEndTimeMs("saveState", "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
        }
    }
}
