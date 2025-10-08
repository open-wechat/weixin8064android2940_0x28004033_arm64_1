package com.tencent.mm.plugin.profile;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.o3;
import nt0.n8;
import nt0.y7;

/* loaded from: classes7.dex */
public class f0 implements y7 {

    /* renamed from: a */
    public final /* synthetic */ String f144604a;

    /* renamed from: b */
    public final /* synthetic */ g0 f144605b;

    public f0(g0 g0Var, String str) {
        this.f144605b = g0Var;
        this.f144604a = str;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws Resources.NotFoundException {
        g0 g0Var = this.f144605b;
        m2.j("MicroMsg.NewContactWidgetNormal", "username:%s mRoomId:%s succ:%s", str, g0Var.f144619e.f144576d.f144811q, Boolean.valueOf(z16));
        if (z16) {
            String strK2 = ((o3) n8.b().r()).n(str, true).k2();
            l lVar = g0Var.f144619e.f144576d;
            lVar.t(lVar.f144803f, lVar.f144801d, this.f144604a, strK2, lVar.f144802e, lVar.f144810p);
        }
    }
}
