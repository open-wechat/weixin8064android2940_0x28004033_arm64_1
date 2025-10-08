package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3328f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3329g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3330h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3331i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ t1 f3332m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(long j16, String str, long j17, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, t1 t1Var) {
        super(0);
        this.f3326d = j16;
        this.f3327e = str;
        this.f3328f = j17;
        this.f3329g = arrayList;
        this.f3330h = arrayList2;
        this.f3331i = arrayList3;
        this.f3332m = t1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("filterRestoreMediaAsync taskId = ");
        long j16 = this.f3326d;
        sb6.append(j16);
        sb6.append(", conversationId = ");
        String str = this.f3327e;
        sb6.append(str);
        sb6.append(", wait thread pool duration = ");
        sb6.append(System.currentTimeMillis() - this.f3328f);
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        oh5.l lVarF = vg1.g.f381517a.f(str, this.f3329g, this.f3330h, this.f3331i);
        long jLongValue = ((Number) lVarF.f319907d).longValue();
        ArrayList arrayList = (ArrayList) lVarF.f319908e;
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "filterRestoreMediaAsync taskId = " + j16 + ", conversationId = " + str + ", filterRestoreMediaIDs duration = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        com.tencent.wechat.aff.affroam.i0 i0Var = this.f3332m.f3487a;
        if (i0Var != null) {
            i0Var.a(this.f3326d, jLongValue, arrayList);
        }
        return oh5.f0.f319900a;
    }
}
