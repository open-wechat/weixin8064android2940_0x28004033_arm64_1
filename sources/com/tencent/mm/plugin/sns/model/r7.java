package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class r7 implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final List f154895d = new LinkedList();

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void a(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
        for (WeakReference weakReference : this.f154895d) {
            if (weakReference != null && weakReference.get() != null) {
                ((g1) weakReference.get()).a(i16, str, j16, timeLineObject, z16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onItemRemove", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
    }

    @Override // com.tencent.mm.plugin.sns.model.g1
    public void b(int i16, String str, long j16, TimeLineObject timeLineObject, boolean z16, String str2) {
        SnsMethodCalculate.markStartTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
        for (WeakReference weakReference : this.f154895d) {
            if (weakReference != null && weakReference.get() != null) {
                g1 g1Var = (g1) weakReference.get();
                boolean z17 = x8.f182599a;
                g1Var.b(i16, str, j16, timeLineObject, z16, str2 == null ? "" : str2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onItemAdd", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
    }

    public void c(g1 g1Var) {
        SnsMethodCalculate.markStartTimeMs("addListener", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
        List<WeakReference> list = this.f154895d;
        for (WeakReference weakReference : list) {
            if (weakReference != null && weakReference.get() != null && ((g1) weakReference.get()).equals(g1Var)) {
                SnsMethodCalculate.markEndTimeMs("addListener", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
                return;
            }
        }
        ((LinkedList) list).add(new WeakReference(g1Var));
        SnsMethodCalculate.markEndTimeMs("addListener", "com.tencent.mm.plugin.sns.model.TimelineAREvent");
    }
}
