package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.bt2;
import wq4.et2;
import wq4.ft2;
import wq4.ws2;

/* loaded from: classes2.dex */
public final class jw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f126812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f126813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mw f126814f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f126815g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f126816h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FinderItem f126817i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f126818m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw(com.tencent.mm.modelbase.f fVar, mw mwVar, String str, String str2, FinderItem finderItem, com.tencent.mm.protobuf.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f126813e = fVar;
        this.f126814f = mwVar;
        this.f126815g = str;
        this.f126816h = str2;
        this.f126817i = finderItem;
        this.f126818m = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jw(this.f126813e, this.f126814f, this.f126815g, this.f126816h, this.f126817i, this.f126818m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        et2 et2Var;
        LinkedList linkedList;
        Object next;
        LinkedList linkedList2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f126812d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        com.tencent.mm.modelbase.f fVar = this.f126813e;
        Object obj2 = null;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ft2 ft2Var = ((ws2) fVar.f66523d).f413699z;
            if (ft2Var == null || (linkedList = ft2Var.f399360d) == null) {
                et2Var = null;
            } else {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((et2) next).f398496d == 2) {
                        break;
                    }
                }
                et2Var = (et2) next;
            }
            if (et2Var != null) {
                String str = this.f126815g;
                this.f126812d = 1;
                mw mwVar = this.f126814f;
                mwVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "requestUserPage:" + str + ", source:" + this.f126816h, null);
                g32.r6 r6Var = new g32.r6(str, 0L, null, 0, mwVar.C3(str), 0, 0L, false, null, 0L, null, null, null, false, true, null, true, null, 180206, null);
                bt2 bt2Var = new bt2();
                bt2Var.set(1, 1);
                bt2Var.set(0, this.f126818m);
                r6Var.B = bt2Var;
                Object objB = m82.g.b(r6Var, new lw(str), this);
                if (objB != uh5.a.f373049d) {
                    objB = f0Var;
                }
                if (objB == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        ft2 ft2Var2 = ((ws2) fVar.f66523d).f413699z;
        if (ft2Var2 != null && (linkedList2 = ft2Var2.f399360d) != null) {
            Iterator it5 = linkedList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((et2) next2).f398496d == 1) {
                    obj2 = next2;
                    break;
                }
            }
            obj2 = (et2) obj2;
        }
        if (obj2 != null) {
            mw mwVar2 = this.f126814f;
            String str2 = this.f126815g;
            String str3 = this.f126816h;
            FinderItem finderItem = this.f126817i;
            com.tencent.mm.protobuf.g gVar = this.f126818m;
            this.f126812d = 2;
            if (mw.B3(mwVar2, str2, str3, finderItem, gVar, this) == aVar) {
                return aVar;
            }
        }
        return f0Var;
    }
}
