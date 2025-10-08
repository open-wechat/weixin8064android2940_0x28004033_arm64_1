package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.ip1;
import wq4.iy6;
import wq4.j75;
import wq4.yw3;

/* loaded from: classes6.dex */
public final class cq implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ip1 f126009d;

    /* renamed from: e, reason: collision with root package name */
    public Long f126010e;

    /* renamed from: f, reason: collision with root package name */
    public iy6 f126011f;

    /* renamed from: g, reason: collision with root package name */
    public j75 f126012g;

    /* renamed from: h, reason: collision with root package name */
    public String f126013h;

    /* renamed from: i, reason: collision with root package name */
    public Long f126014i;

    /* renamed from: m, reason: collision with root package name */
    public FinderJumpInfo f126015m;

    /* renamed from: n, reason: collision with root package name */
    public int f126016n;

    public cq(ip1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f126009d = item;
    }

    public final String a() {
        yw3 lite_app_info;
        yw3 lite_app_info2;
        yw3 lite_app_info3;
        yw3 lite_app_info4;
        StringBuilder sb6 = new StringBuilder("appid:");
        FinderJumpInfo finderJumpInfo = this.f126015m;
        String string = null;
        sb6.append((finderJumpInfo == null || (lite_app_info4 = finderJumpInfo.getLite_app_info()) == null) ? null : lite_app_info4.getString(0));
        sb6.append(", query:");
        FinderJumpInfo finderJumpInfo2 = this.f126015m;
        sb6.append((finderJumpInfo2 == null || (lite_app_info3 = finderJumpInfo2.getLite_app_info()) == null) ? null : lite_app_info3.getString(2));
        sb6.append(", path:");
        FinderJumpInfo finderJumpInfo3 = this.f126015m;
        sb6.append((finderJumpInfo3 == null || (lite_app_info2 = finderJumpInfo3.getLite_app_info()) == null) ? null : lite_app_info2.getString(1));
        sb6.append(", default_url:");
        FinderJumpInfo finderJumpInfo4 = this.f126015m;
        if (finderJumpInfo4 != null && (lite_app_info = finderJumpInfo4.getLite_app_info()) != null) {
            string = lite_app_info.getString(3);
        }
        sb6.append(string);
        sb6.append(", ");
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        cq cqVar = obj instanceof cq ? (cq) obj : null;
        return (cqVar == null || !com.tencent.mm.sdk.platformtools.x8.B0(cqVar.getItemId(), getItemId())) ? -1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        StringBuilder sb6 = new StringBuilder();
        ip1 ip1Var = this.f126009d;
        sb6.append(ip1Var.getInteger(2));
        sb6.append('_');
        sb6.append(ip1Var.getString(5));
        sb6.append('_');
        sb6.append(ip1Var.getInteger(1));
        return sb6.toString().hashCode();
    }

    @Override // c75.c
    public int h() {
        return cq.class.hashCode();
    }
}
