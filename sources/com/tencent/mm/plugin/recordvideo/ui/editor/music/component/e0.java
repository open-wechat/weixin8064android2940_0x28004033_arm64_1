package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class e0 implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ i0 f146937d;

    public e0(i0 i0Var) {
        this.f146937d = i0Var;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i iVar) throws Resources.NotFoundException {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof c0)) {
            return;
        }
        c0 c0Var = (c0) obj;
        c0Var.a(true);
        i0 i0Var = this.f146937d;
        ViewPager viewPager = i0Var.W;
        if (viewPager != null) {
            viewPager.setCurrentItem(c0Var.f146925c);
        }
        m2.j(i0Var.P, "onTabSelected " + obj, null);
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        Object obj;
        if (iVar == null || (obj = iVar.f219935a) == null || !(obj instanceof c0)) {
            return;
        }
        ((c0) obj).a(false);
        m2.j(this.f146937d.P, "onTabUnselected " + obj, null);
    }
}
