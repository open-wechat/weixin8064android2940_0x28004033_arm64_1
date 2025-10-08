package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.al2;

/* loaded from: classes2.dex */
public final class oc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f127282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sb f127283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xc f127284f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127285g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tb f127286h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderObject f127287i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f127288m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f127289n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ al2 f127290o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ LinkedList f127291p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ List f127292q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127293r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(sb sbVar, xc xcVar, int i16, tb tbVar, FinderObject finderObject, List list, boolean z16, al2 al2Var, LinkedList linkedList, List list2, FinderItem finderItem, Continuation continuation) {
        super(2, continuation);
        this.f127283e = sbVar;
        this.f127284f = xcVar;
        this.f127285g = i16;
        this.f127286h = tbVar;
        this.f127287i = finderObject;
        this.f127288m = list;
        this.f127289n = z16;
        this.f127290o = al2Var;
        this.f127291p = linkedList;
        this.f127292q = list2;
        this.f127293r = finderItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new oc(this.f127283e, this.f127284f, this.f127285g, this.f127286h, this.f127287i, this.f127288m, this.f127289n, this.f127290o, this.f127291p, this.f127292q, this.f127293r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((oc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 770
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.oc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
