package com.tencent.mm.plugin.luckymoney.story;

import aw0.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class z0 implements aw0.g0 {

    /* renamed from: d */
    public final WeakReference f137248d;

    /* renamed from: e */
    public final WeakReference f137249e;

    public z0(b1 b1Var, EnvelopeStoryVideoManager envelopeStoryVideoManager) {
        this.f137248d = new WeakReference(b1Var);
        this.f137249e = new WeakReference(envelopeStoryVideoManager);
    }

    @Override // aw0.g0
    public void a(String str, int i16, int i17) {
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        m2.ga().n(str, i16, i17, 0);
    }

    @Override // aw0.g0
    public void b(aw0.f0 f0Var) {
    }

    @Override // aw0.g0
    public void c(String str, String str2, String str3) {
        b1 b1Var = (b1) this.f137248d.get();
        if (b1Var == null) {
            return;
        }
        EnvelopeStoryVideoManager.g(str, str2, str3, null, false, new y0(this, str2, str3), new w0(b1Var));
    }

    @Override // aw0.g0
    public void d(String str) {
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        m2.ga().g(str, null);
    }

    @Override // aw0.g0
    public boolean g(String str, int i16, int i17) {
        ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
        return m2.ga().m(str, i16, i17);
    }
}
