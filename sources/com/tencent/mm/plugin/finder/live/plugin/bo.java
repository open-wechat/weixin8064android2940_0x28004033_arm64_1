package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.a15;

/* loaded from: classes3.dex */
public final class bo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f106134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rb2.v1 f106135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ no f106136f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo(LinkedList linkedList, rb2.v1 v1Var, no noVar) {
        super(0);
        this.f106134d = linkedList;
        this.f106135e = v1Var;
        this.f106136f = noVar;
    }

    @Override // di5.a
    public Object invoke() {
        rb2.v1 v1Var;
        Object next;
        Iterator it = this.f106134d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            v1Var = this.f106135e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            a15 a15Var = (a15) next;
            boolean z16 = false;
            if (kotlin.jvm.internal.o.b(a15Var.getString(3), v1Var.f344063y) && kotlin.jvm.internal.o.b(a15Var.getString(0), v1Var.f344064z)) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        a15 a15Var2 = (a15) next;
        if (a15Var2 != null) {
            if (a15Var2.getLong(6) < nt0.kc.e()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "gift is already expire_time, it.expire_time = " + a15Var2.getLong(6), null);
                a15Var2.set(1, 0L);
                String str = v1Var.f344059u;
                if (str != null) {
                    qb2.w6.f335063a.j(str);
                }
            } else {
                a15Var2.set(1, Long.valueOf(a15Var2.getLong(1) + v1Var.f344060v));
            }
            this.f106136f.u1("resumePkgGiftPatchInfoOnFail");
        }
        return oh5.f0.f319900a;
    }
}
