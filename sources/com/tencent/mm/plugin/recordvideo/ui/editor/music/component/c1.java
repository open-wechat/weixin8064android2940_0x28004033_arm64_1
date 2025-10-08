package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class c1 implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ d1 f146927d;

    /* renamed from: e */
    public final /* synthetic */ z f146928e;

    public c1(d1 d1Var, z zVar) {
        this.f146927d = d1Var;
        this.f146928e = zVar;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof c0)) {
            return;
        }
        m2.j(this.f146927d.f146933n, "onTabReselected " + obj, null);
    }

    @Override // ea.c
    public void j1(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof c0)) {
            return;
        }
        m2.j(this.f146927d.f146933n, "onTabSelected " + obj, null);
        c0 c0Var = (c0) obj;
        c0Var.a(true);
        Bundle bundle = new Bundle();
        bundle.putInt("key_tab_to_select", c0Var.f146925c);
        this.f146928e.f(y.f147011e, bundle);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof c0)) {
            return;
        }
        m2.j(this.f146927d.f146933n, "onTabUnselected " + obj, null);
        ((c0) obj).a(false);
    }
}
