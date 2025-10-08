package com.tencent.mm.plugin.finder.extension.reddot;

/* loaded from: classes.dex */
public abstract class za implements androidx.lifecycle.k0 {
    public abstract void a(j9 j9Var);

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        j9 j9Var = (j9) obj;
        com.tencent.mm.sdk.platformtools.m2.o("Finder.RedDotObserver", hashCode() + "[onChanged] result=" + j9Var, new Object[0]);
        a(j9Var);
    }
}
