package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f106305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f106306e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(l3 l3Var, di5.p pVar) {
        super(1);
        this.f106305d = l3Var;
        this.f106306e = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dt1 dt1Var;
        LinkedList list;
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("CgiLongFeedGen errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errType:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(",errMsg:");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", sb6.toString(), null);
        if (fVar == null || (dt1Var = (dt1) fVar.f66523d) == null || (list = dt1Var.getList(1)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ns0) next).getInteger(0) == 0) {
                break;
            }
        }
        ns0 ns0Var = (ns0) next;
        if (ns0Var == null) {
            return null;
        }
        if (ns0Var.getInteger(1) != 0) {
            String string = ns0Var.getString(2);
            if (!(string == null || string.length() == 0)) {
                Context context = this.f106305d.f3734d.getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = ns0Var.getString(2);
                b4Var.c();
            }
        }
        di5.p pVar = this.f106306e;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(ns0Var.getInteger(1)), ns0Var.getString(2));
        }
        return oh5.f0.f319900a;
    }
}
