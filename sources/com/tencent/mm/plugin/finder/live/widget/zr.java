package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;
import wq4.u05;

/* loaded from: classes.dex */
public final class zr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f113830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u05 f113831e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr(zs zsVar, u05 u05Var) {
        super(0);
        this.f113830d = zsVar;
        this.f113831e = u05Var;
    }

    @Override // di5.a
    public Object invoke() {
        zs zsVar = this.f113830d;
        LinkedList linkedList = zsVar.K;
        if (linkedList != null) {
            u05 u05Var = this.f113831e;
            int iIndexOf = linkedList.indexOf(u05Var);
            if ((iIndexOf >= 0 && iIndexOf < linkedList.size()) && linkedList.remove(u05Var)) {
                ((qs) ((oh5.n) zsVar.U).getValue()).notifyItemRemoved(iIndexOf);
                zsVar.V();
            }
        }
        return oh5.f0.f319900a;
    }
}
