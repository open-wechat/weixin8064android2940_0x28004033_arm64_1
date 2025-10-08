package com.tencent.mm.plugin.profile;

import pp2.m4;

/* loaded from: classes7.dex */
public class i0 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f144785a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f144786b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f144787c;

    public i0(l lVar, boolean z16, com.tencent.mm.ui.base.preference.r rVar) {
        this.f144787c = lVar;
        this.f144785a = z16;
        this.f144786b = rVar;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        boolean z16 = this.f144785a;
        com.tencent.mm.ui.base.preference.r rVar = this.f144786b;
        l lVar = this.f144787c;
        if (z16) {
            lVar.x(rVar, null);
        }
        lVar.y(rVar, null);
    }
}
