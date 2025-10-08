package com.tencent.mm.plugin.mmsight.ui;

import vj.b8;
import vj.k6;

/* loaded from: classes13.dex */
public class o1 implements b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f140582a;

    public o1(a2 a2Var) {
        this.f140582a = a2Var;
    }

    @Override // vj.b8
    public void a(k6 k6Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "photoEditor [onSelectedFeature] features:%s", k6Var.name());
        if (k6Var == k6.CROP_VIDEO) {
            a2.a(this.f140582a, true);
        }
    }

    @Override // vj.b8
    public void b(k6 k6Var, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "photoEditor [onSelectedDetailFeature] features:%s index:%s", k6Var.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
        a2 a2Var = this.f140582a;
        if (z16) {
            a2Var.f140477j.showVKB();
        } else {
            a2Var.f140477j.hideVKB(a2Var.f140476i);
        }
    }
}
