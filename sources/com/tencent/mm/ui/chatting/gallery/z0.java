package com.tencent.mm.ui.chatting.gallery;

import android.content.ContentUris;
import android.net.Uri;

/* loaded from: classes3.dex */
public class z0 extends com.tencent.mm.sdk.platformtools.c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f189555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189556b;

    public z0(boolean z16, com.tencent.mm.storage.i8 i8Var) {
        this.f189555a = z16;
        this.f189556b = i8Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.c7
    public void b(com.tencent.mm.sdk.platformtools.e7 e7Var) {
        String str = e7Var.f182058c;
        boolean z16 = this.f189555a;
        com.tencent.mm.storage.i8 i8Var = this.f189556b;
        if (!z16) {
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr = v40.a.f378199d;
            ((u40.u) wVar).sa(i8Var, 5, str);
            ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Ca(i8Var.V0(), i8Var.getMsgId(), 5);
            return;
        }
        int iIntValue = ((Integer) ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).ga(i8Var).f319907d).intValue();
        if (iIntValue != 3 && iIntValue != 2) {
            v40.w wVar2 = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr2 = v40.a.f378199d;
            ((u40.u) wVar2).sa(i8Var, 5, str);
            ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Ca(i8Var.V0(), i8Var.getMsgId(), 5);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryAdapter", "insert DeviceFileExtInfo, %s, %s, %s", Long.valueOf(i8Var.getMsgId()), i8Var.V0(), str);
        v40.w wVar3 = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr3 = v40.a.f378199d;
        ((u40.u) wVar3).sa(i8Var, 2, str);
        ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Ca(i8Var.V0(), i8Var.getMsgId(), 2);
        Uri uri = e7Var.f182057b;
        if (uri != null) {
            ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).Fa(i8Var.V0(), i8Var.getMsgId(), ContentUris.parseId(uri), 2);
        }
    }
}
