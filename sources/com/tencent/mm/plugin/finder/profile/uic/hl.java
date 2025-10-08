package com.tencent.mm.plugin.finder.profile.uic;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hl extends androidx.recyclerview.widget.b0 {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f116880a;

    /* renamed from: b */
    public final /* synthetic */ il f116881b;

    public hl(ArrayList arrayList, il ilVar) {
        this.f116880a = arrayList;
        this.f116881b = ilVar;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return true;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return ((sf2.j5) this.f116880a.get(i16)).getItemId() == ((sf2.j5) this.f116881b.B3().get(i17)).getItemId();
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f116881b.B3().size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f116880a.size();
    }
}
