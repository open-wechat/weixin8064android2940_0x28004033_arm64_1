package com.tencent.mm.plugin.profile;

import pp2.m4;

/* loaded from: classes7.dex */
public class h0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f144621a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f144622b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f144623c;

    public h0(l lVar, boolean z16, com.tencent.mm.ui.base.preference.r rVar) {
        this.f144623c = lVar;
        this.f144621a = z16;
        this.f144622b = rVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        boolean z16 = this.f144621a;
        com.tencent.mm.ui.base.preference.r rVar = this.f144622b;
        l lVar = this.f144623c;
        if (z16) {
            lVar.x(rVar, obj);
        }
        lVar.y(rVar, obj);
    }
}
