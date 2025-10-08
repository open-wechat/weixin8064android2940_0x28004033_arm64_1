package com.tencent.mm.plugin.sns.ui.improve.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class l extends j {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f159046d;

    /* renamed from: e, reason: collision with root package name */
    public long f159047e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f159046d = new HashSet();
    }

    public final HashSet B3() {
        SnsMethodCalculate.markStartTimeMs("getList", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
        HashSet hashSet = this.f159046d;
        SnsMethodCalculate.markEndTimeMs("getList", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
        return hashSet;
    }

    public final void C3(jz3.s0 item) {
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
        kotlin.jvm.internal.o.g(item, "item");
        HashSet hashSet = this.f159046d;
        boolean zContains = hashSet.contains(item);
        hashSet.add(item);
        m2.j("MicroMsg.Improve.ImproveAvoidLeakUIC", hashCode() + " onBindViewHolder item:" + item.hashCode() + ", hadExist=" + zContains + ", now count=" + hashSet.size(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f159047e < 60000) {
            SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
            return;
        }
        this.f159047e = jCurrentTimeMillis;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((jz3.s0) it.next()).b();
        }
        SnsMethodCalculate.markEndTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
    }

    public final void D3(jz3.s0 item) {
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
        kotlin.jvm.internal.o.g(item, "item");
        HashSet hashSet = this.f159046d;
        hashSet.remove(item);
        m2.j("MicroMsg.Improve.ImproveAvoidLeakUIC", hashCode() + " onViewRecycled item:" + item.hashCode() + ", now count=" + hashSet.size(), null);
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
        m2.j("MicroMsg.Improve.ImproveAvoidLeakUIC", hashCode() + " may leak count:" + this.f159046d.size(), null);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new k(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC");
    }
}
