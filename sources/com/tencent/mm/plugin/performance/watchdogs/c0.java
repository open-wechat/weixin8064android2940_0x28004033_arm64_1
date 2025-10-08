package com.tencent.mm.plugin.performance.watchdogs;

/* loaded from: classes11.dex */
public class c0 implements lh.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f144229d;

    public c0(b0 b0Var) {
        this.f144229d = b0Var;
    }

    @Override // lh.a
    public void a(boolean z16) {
        this.f144229d.f144213n = z16;
        if (z16) {
            return;
        }
        this.f144229d.f144218s = System.currentTimeMillis();
    }
}
