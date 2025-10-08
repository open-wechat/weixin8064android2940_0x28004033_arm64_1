package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.DiffMutableLiveData;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.LinkedList;
import wq4.d14;

/* loaded from: classes3.dex */
public final class r7 extends d72.b implements d72.e {
    public final LiveMutableData A;

    /* renamed from: m */
    public final String f431601m;

    /* renamed from: n */
    public int f431602n;

    /* renamed from: o */
    public final byte[] f431603o;

    /* renamed from: p */
    public final oh5.g f431604p;

    /* renamed from: q */
    public final String f431605q;

    /* renamed from: r */
    public final String f431606r;

    /* renamed from: s */
    public final int f431607s;

    /* renamed from: t */
    public d14 f431608t;

    /* renamed from: u */
    public final oh5.g f431609u;

    /* renamed from: v */
    public final oh5.g f431610v;

    /* renamed from: w */
    public final LinkedList f431611w;

    /* renamed from: x */
    public final DiffMutableLiveData f431612x;

    /* renamed from: y */
    public final DiffMutableLiveData f431613y;

    /* renamed from: z */
    public kotlinx.coroutines.q2 f431614z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431601m = "GiftFundingDataController";
        this.f431603o = new byte[0];
        this.f431604p = oh5.h.a(m7.f431242d);
        this.f431605q = "fund_uv_task_record";
        this.f431606r = "fund_uv_task_record_save_time";
        this.f431607s = 86400;
        this.f431609u = oh5.h.a(l7.f431170d);
        this.f431610v = oh5.h.a(n7.f431321d);
        this.f431611w = new LinkedList();
        DiffMutableLiveData diffMutableLiveData = new DiffMutableLiveData(null, 1, null);
        diffMutableLiveData.f105768e = new k7(this);
        this.f431612x = diffMutableLiveData;
        DiffMutableLiveData diffMutableLiveData2 = new DiffMutableLiveData(null, 1, null);
        diffMutableLiveData2.f105768e = new q7(this);
        this.f431613y = diffMutableLiveData2;
        this.A = new LiveMutableData();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean N3(java.lang.String r8) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r7 = this;
            java.lang.String r0 = "taskId"
            kotlin.jvm.internal.o.g(r8, r0)
            wq4.d14 r0 = r7.f431608t
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L4a
            com.tencent.mm.sdk.platformtools.r4 r0 = r7.O3()
            java.lang.String r4 = "<get-mmkv>(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            java.lang.String r4 = r7.f431605q
            boolean r5 = r0.f(r4)
            if (r5 == 0) goto L45
            byte[] r0 = r0.j(r4)
            if (r0 == 0) goto L45
            int r4 = r0.length
            if (r4 != 0) goto L28
            r4 = r2
            goto L29
        L28:
            r4 = r3
        L29:
            r4 = r4 ^ r2
            if (r4 == 0) goto L45
            java.lang.Class<wq4.d14> r4 = wq4.d14.class
            java.lang.Object r4 = r4.newInstance()     // Catch: java.lang.Exception -> L3b
            r5 = r4
            com.tencent.mm.protobuf.f r5 = (com.tencent.mm.protobuf.f) r5     // Catch: java.lang.Exception -> L3b
            r5.parseFrom(r0)     // Catch: java.lang.Exception -> L3b
            com.tencent.mm.protobuf.f r4 = (com.tencent.mm.protobuf.f) r4     // Catch: java.lang.Exception -> L3b
            goto L46
        L3b:
            r0 = move-exception
            java.lang.String r4 = "decode ProtoBuffer"
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r6 = "MultiProcessMMKV.decodeProtoBuffer"
            com.tencent.mm.sdk.platformtools.m2.n(r6, r0, r4, r5)
        L45:
            r4 = r1
        L46:
            wq4.d14 r4 = (wq4.d14) r4
            r7.f431608t = r4
        L4a:
            wq4.d14 r0 = r7.f431608t
            if (r0 == 0) goto L72
            java.util.LinkedList r0 = r0.getList(r3)
            if (r0 == 0) goto L72
            java.util.Iterator r0 = r0.iterator()
        L58:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L70
            java.lang.Object r4 = r0.next()
            r5 = r4
            wq4.g24 r5 = (wq4.g24) r5
            java.lang.String r5 = r5.getString(r2)
            boolean r5 = kotlin.jvm.internal.o.b(r5, r8)
            if (r5 == 0) goto L58
            r1 = r4
        L70:
            wq4.g24 r1 = (wq4.g24) r1
        L72:
            if (r1 == 0) goto L75
            goto L76
        L75:
            r2 = r3
        L76:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.r7.N3(java.lang.String):boolean");
    }

    public final com.tencent.mm.sdk.platformtools.r4 O3() {
        return (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) this.f431604p).getValue();
    }

    public final boolean P3() {
        kotlinx.coroutines.q2 q2Var = this.f431614z;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f431601m, "[isFundingSucAnimPlaying] result = " + z16, null);
        return z16;
    }

    public final void Q3(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431601m, "[updateLastSendGiftTime] time = " + i16, null);
        synchronized (this.f431603o) {
            this.f431602n = i16;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f431611w.clear();
        ((rd5.t0) rd5.t0.f344539d).p(new p7(true, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        super.onLiveStartFromWindow();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        kotlinx.coroutines.q2 q2Var = this.f431614z;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
