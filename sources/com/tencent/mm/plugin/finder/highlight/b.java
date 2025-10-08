package com.tencent.mm.plugin.finder.highlight;

import androidx.lifecycle.k0;
import c75.s0;
import java.util.Set;

/* loaded from: classes2.dex */
public final class b implements k0 {

    /* renamed from: d */
    public final /* synthetic */ a f105589d;

    /* renamed from: e */
    public final /* synthetic */ s0 f105590e;

    /* renamed from: f */
    public final /* synthetic */ int f105591f;

    public b(a aVar, s0 s0Var, int i16) {
        this.f105589d = aVar;
        this.f105590e = s0Var;
        this.f105591f = i16;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        c.b((Set) obj, this.f105589d, this.f105590e, this.f105591f);
    }
}
