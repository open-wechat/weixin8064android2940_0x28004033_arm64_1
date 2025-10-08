package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashSet;
import java.util.LinkedList;
import wq4.lk2;

/* loaded from: classes2.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f100181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f100182e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(int i16, HashSet hashSet) {
        super(1);
        this.f100181d = i16;
        this.f100182e = hashSet;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra target = (ra) obj;
        kotlin.jvm.internal.o.g(target, "target");
        int i16 = this.f100181d;
        HashSet hashSet = this.f100182e;
        boolean zY = false;
        if (i16 == 1024) {
            String field_tipsId = target.field_tipsId;
            kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
            zY = wk5.n0.y(field_tipsId, "local_finder_msg_count", false);
            if (zY) {
                hashSet.add(target);
            }
        } else {
            int i17 = target.field_ctrInfo.f404135e;
            if ((i17 != 2 && i17 != 1) || target.N.getInteger(25) == 0) {
                ra raVar = new ra();
                raVar.field_tipsId = target.field_tipsId;
                raVar.field_ctrType = target.field_ctrType;
                lk2 lk2Var = new lk2();
                lk2Var.f404135e = target.field_ctrType;
                raVar.field_ctrInfo = lk2Var;
                LinkedList linkedList = target.field_ctrInfo.f404137g;
                if (linkedList != null) {
                    lk2Var.f404137g.addAll(linkedList);
                }
                hashSet.add(raVar);
                zY = true;
            }
        }
        return Boolean.valueOf(zY);
    }
}
