package com.tencent.mm.plugin.finder.live.plugin;

import java.util.List;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class rf implements androidx.recyclerview.widget.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vf f108093a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f108094b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f108095c;

    public rf(vf vfVar, List list, kotlin.jvm.internal.f0 f0Var) {
        this.f108093a = vfVar;
        this.f108094b = list;
        this.f108095c = f0Var;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        vf vfVar = this.f108093a;
        vfVar.F.f318257m.clear();
        vfVar.F.f318257m.addAll(this.f108094b);
        try {
            vfVar.F.notifyItemRangeChanged(i16, i17, 1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateComments] notifyItemRangeChanged, err = " + e16.getMessage(), null);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f108095c.f292775d = i17;
        vf vfVar = this.f108093a;
        vfVar.F.f318257m.clear();
        vfVar.F.f318257m.addAll(this.f108094b);
        try {
            vfVar.F.notifyItemRangeInserted(i16, i17);
            Objects.toString(vfVar);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateComments] notifyItemRangeInserted, err = " + e16.getMessage(), null);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        vf vfVar = this.f108093a;
        vfVar.F.f318257m.clear();
        vfVar.F.f318257m.addAll(this.f108094b);
        try {
            vfVar.F.notifyItemRangeRemoved(i16, i17);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateComments] notifyItemRangeRemoved, err = " + e16.getMessage(), null);
        }
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
        try {
            this.f108093a.F.notifyItemMoved(i16, i17);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateComments] notifyItemMoved, err = " + e16.getMessage(), null);
        }
    }
}
