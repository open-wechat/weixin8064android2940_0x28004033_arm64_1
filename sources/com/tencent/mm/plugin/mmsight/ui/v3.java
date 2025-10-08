package com.tencent.mm.plugin.mmsight.ui;

import vj.b8;
import vj.k6;

/* loaded from: classes3.dex */
public class v3 implements b8 {

    /* renamed from: a */
    public final /* synthetic */ TestVideoEditUI f140640a;

    public v3(TestVideoEditUI testVideoEditUI) {
        this.f140640a = testVideoEditUI;
    }

    @Override // vj.b8
    public void a(k6 k6Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestVideoEditUI", "[onSelectedFeature] features:%s", k6Var.name());
    }

    @Override // vj.b8
    public void b(k6 k6Var, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TestVideoEditUI", "[onSelectedDetailFeature] features:%s index:%s", k6Var.name(), Integer.valueOf(i16));
    }

    @Override // vj.b8
    public void c(boolean z16) {
        TestVideoEditUI testVideoEditUI = this.f140640a;
        if (z16) {
            testVideoEditUI.showVKB();
        } else {
            int i16 = TestVideoEditUI.f140460f;
            testVideoEditUI.hideVKB(testVideoEditUI.getContentView());
        }
    }
}
