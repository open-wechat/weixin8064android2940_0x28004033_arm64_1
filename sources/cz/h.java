package cz;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class h extends k2 {

    /* renamed from: d */
    public final /* synthetic */ i f206939d;

    public h(i iVar) {
        this.f206939d = iVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        m2.j("EcsWeShopFetchDataTrigger", "onAppBackground: " + str, null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        i iVar = this.f206939d;
        iVar.getClass();
        ki5.v[] vVarArr = i.f206944e;
        long jLongValue = ((Number) iVar.f206946b.b(iVar, vVarArr[0])).longValue();
        i iVar2 = this.f206939d;
        iVar2.getClass();
        long jLongValue2 = ((Number) iVar2.f206947c.b(iVar2, vVarArr[1])).longValue();
        long j16 = jCurrentTimeMillis - jLongValue;
        m2.j("EcsWeShopFetchDataTrigger", "onAppForeground: " + str + ", lastTime: " + jLongValue + " ms, currentTime: " + jCurrentTimeMillis + " ms, interval: " + jLongValue2 + " ms", null);
        if (jLongValue <= 0) {
            i iVar3 = this.f206939d;
            iVar3.getClass();
            iVar3.f206946b.c(iVar3, vVarArr[0], Long.valueOf(jCurrentTimeMillis));
            m2.j("EcsWeShopFetchDataTrigger", "Initialized lastTime to currentTime", null);
            return;
        }
        if (j16 <= jLongValue2) {
            m2.j("EcsWeShopFetchDataTrigger", "No task invoked, elapsed: " + j16 + " ms, interval: " + jLongValue2 + " ms", null);
            return;
        }
        ((t0) t0.f344539d).B(new g(this.f206939d));
        i iVar4 = this.f206939d;
        iVar4.getClass();
        iVar4.f206946b.c(iVar4, vVarArr[0], Long.valueOf(jCurrentTimeMillis));
        m2.j("EcsWeShopFetchDataTrigger", "Task invoked, elapsed: " + j16 + " ms, interval: " + jLongValue2 + " ms", null);
    }
}
