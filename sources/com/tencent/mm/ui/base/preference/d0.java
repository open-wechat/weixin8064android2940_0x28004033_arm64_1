package com.tencent.mm.ui.base.preference;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class d0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f186205d;

    public d0(h0 h0Var) {
        this.f186205d = h0Var;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        String str = ((Preference) obj).f186190q;
        h0 h0Var = this.f186205d;
        return h0Var.n(str) - h0Var.n(((Preference) obj2).f186190q);
    }
}
