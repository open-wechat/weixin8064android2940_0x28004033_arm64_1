package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;

/* loaded from: classes12.dex */
public class h implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f178279d;

    public h(i iVar) {
        this.f178279d = iVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        i iVar = this.f178279d;
        if (iVar == null) {
            return 0;
        }
        iVar.a(i16, i17, str, oVar);
        return 0;
    }
}
