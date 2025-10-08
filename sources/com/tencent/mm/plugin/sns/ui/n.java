package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f159989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f159990e;

    public n(o oVar, boolean z16) {
        this.f159990e = oVar;
        this.f159989d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$3");
        if (this.f159989d) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            o oVar = this.f159990e;
            oVar.getClass();
            SnsMethodCalculate.markStartTimeMs("removeType", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            LinkedList linkedList = (LinkedList) oVar.f160057b;
            if (linkedList.size() > 1) {
                linkedList.remove(0);
            }
            SnsMethodCalculate.markEndTimeMs("removeType", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.AdapterLoader");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.AdapterLoader$3");
    }
}
