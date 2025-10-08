package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class s00 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f127712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127713e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127714f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m10 f127715g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127716h;

    public s00(boolean z16, MMActivity mMActivity, BaseFinderFeed baseFinderFeed, m10 m10Var, c75.s0 s0Var) {
        this.f127712d = z16;
        this.f127713e = mMActivity;
        this.f127714f = baseFinderFeed;
        this.f127715g = m10Var;
        this.f127716h = s0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        boolean z16 = this.f127712d;
        if (integer == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "modifyFeedLiveBullet: isClose = " + z16 + ", success", null);
            ah0.v.V(new r00(this.f127713e, this.f127712d, this.f127714f, this.f127715g, this.f127716h));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "modifyFeedLiveBullet: isClose = " + z16 + ", resultCode = " + ret.getInteger(1), null);
        tw4.u7.makeText(this.f127713e, z16 ? R.string.f47283cv2 : R.string.cwd, 0).show();
    }
}
