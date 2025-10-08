package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes9.dex */
public class s3 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3 f140621a;

    public s3(t3 t3Var) {
        this.f140621a = t3Var;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        t3 t3Var = this.f140621a;
        try {
            t3Var.f140631e.g.set(t3Var.f140630d, Integer.valueOf(t3Var.f140629c[i16]));
            t3Var.f140631e.f.notifyDataSetChanged();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SightSettingsUI", e16, "", new Object[0]);
        }
    }
}
