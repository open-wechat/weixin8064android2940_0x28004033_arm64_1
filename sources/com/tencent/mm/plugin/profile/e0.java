package com.tencent.mm.plugin.profile;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import nt0.n8;
import nt0.y7;

/* loaded from: classes7.dex */
public class e0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.base.preference.r f144600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f144601b;

    public e0(l lVar, com.tencent.mm.ui.base.preference.r rVar) {
        this.f144601b = lVar;
        this.f144600a = rVar;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws Resources.NotFoundException {
        m2.j("MicroMsg.NewContactWidgetNormal", "username:%s mRoomId:%s succ:%s", str, this.f144601b.f144811q, Boolean.valueOf(z16));
        if (z16) {
            d3 d3VarN = ((o3) n8.b().r()).n(str, true);
            String strK2 = d3VarN.k2();
            l lVar = this.f144601b;
            lVar.t(this.f144600a, lVar.f144801d, lVar.f144818x, strK2, d3VarN, lVar.f144810p);
        }
    }
}
