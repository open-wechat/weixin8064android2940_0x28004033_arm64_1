package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashSet;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f100207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c3 f100208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f100209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(HashSet hashSet, c3 c3Var, LinkedList linkedList) {
        super(1);
        this.f100207d = hashSet;
        this.f100208e = c3Var;
        this.f100209f = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        ra it = (ra) obj;
        kotlin.jvm.internal.o.g(it, "it");
        boolean zContains = this.f100207d.contains(it);
        if (zContains) {
            boolean zG0 = it.G0("FinderEntrance");
            c3 c3Var = this.f100208e;
            if (zG0) {
                kr2 kr2VarP0 = it.P0("FinderEntrance");
                if (kr2VarP0 != null) {
                    fk2.q2.j(fk2.q2.f230565a, it, kr2VarP0, 7, 0, null, null, 56, null);
                }
                c3Var.f99624d.m0("Finder.RedDotExpiredHandler", it);
            }
            c3Var.f99624d.M(it.field_ctrInfo, "Expired");
            this.f100209f.add(it);
        }
        return Boolean.valueOf(zContains);
    }
}
