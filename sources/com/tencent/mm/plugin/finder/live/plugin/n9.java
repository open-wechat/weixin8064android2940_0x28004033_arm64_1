package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class n9 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f107535d;

    public n9(s9 s9Var) {
        this.f107535d = s9Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        hu1 hu1Var = (hu1) obj;
        if (hu1Var != null) {
            int integer = hu1Var.getInteger(0);
            s9 s9Var = this.f107535d;
            if (integer == 3) {
                s9Var.f108232r.setVisibility(8);
            } else {
                s9Var.f108232r.setVisibility(0);
            }
        }
        return oh5.f0.f319900a;
    }
}
