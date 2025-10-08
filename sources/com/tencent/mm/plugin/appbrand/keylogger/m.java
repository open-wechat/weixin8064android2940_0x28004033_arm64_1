package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.plugin.appbrand.keylogger.base.IKeyStepAnalyser$StepLogInfo;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class m implements Comparator {
    public m(KeyStepAnalyserDetailActivity keyStepAnalyserDetailActivity) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long j16 = ((IKeyStepAnalyser$StepLogInfo) obj).f79269m;
        long j17 = ((IKeyStepAnalyser$StepLogInfo) obj2).f79269m;
        if (j16 > j17) {
            return -1;
        }
        return j16 < j17 ? 1 : 0;
    }
}
