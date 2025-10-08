package com.tencent.wechat.aff.emoticon;

import gf5.b7;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public int f202729a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f202730b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f202731c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f202732d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f202733e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f202734f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f202735g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f202736h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final Map f202737i = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    public final List f202738j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public di5.l f202739k;

    public final Object a(b7 designerType, boolean z16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        q qVar = new q(nVar);
        kotlin.jvm.internal.o.g(designerType, "designerType");
        this.f202739k = qVar;
        v vVarA = v.f202741c.a();
        int i16 = this.f202729a;
        vVarA.getClass();
        vVarA.f202743a.put(Integer.valueOf(i16), this);
        w wVar = w.f202745b;
        wVar.f202746a.ZIDL_B(wVar.nativeHandler, i16, designerType.f238506d, z16);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void b() {
        u uVar = v.f202741c;
        v vVarA = uVar.a();
        int i16 = this.f202729a;
        vVarA.getClass();
        ConcurrentHashMap concurrentHashMap = vVarA.f202743a;
        if (kotlin.jvm.internal.o.b(concurrentHashMap.get(Integer.valueOf(i16)), this)) {
            concurrentHashMap.remove(Integer.valueOf(i16));
        }
        ConcurrentHashMap concurrentHashMap2 = vVarA.f202744b;
        if (((Integer) concurrentHashMap2.get(Integer.valueOf(i16))) != null) {
            concurrentHashMap2.put(Integer.valueOf(i16), Integer.valueOf(r3.intValue() - 1));
        }
        v vVarA2 = uVar.a();
        int i17 = this.f202729a;
        ConcurrentHashMap concurrentHashMap3 = vVarA2.f202744b;
        Integer num = (Integer) concurrentHashMap3.get(Integer.valueOf(i17));
        if (num != null && num.intValue() == 0) {
            concurrentHashMap3.remove(Integer.valueOf(i17));
            w wVar = w.f202745b;
            wVar.f202746a.ZIDL_K(wVar.nativeHandler, i17);
        }
    }

    public final void c(int i16) {
        if (this.f202729a == i16) {
            return;
        }
        this.f202729a = i16;
        v vVarA = v.f202741c.a();
        int i17 = this.f202729a;
        ConcurrentHashMap concurrentHashMap = vVarA.f202744b;
        Integer numValueOf = Integer.valueOf(i17);
        Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(i17));
        if (num == null) {
            num = 0;
        }
        concurrentHashMap.put(numValueOf, Integer.valueOf(num.intValue() + 1));
    }

    public final void d(di5.l firstFetchCallback) {
        kotlin.jvm.internal.o.g(firstFetchCallback, "firstFetchCallback");
        ((ArrayList) this.f202738j).add(firstFetchCallback);
        v vVarA = v.f202741c.a();
        int i16 = this.f202729a;
        boolean z16 = this.f202730b;
        vVarA.getClass();
        vVarA.f202743a.put(Integer.valueOf(i16), this);
        w wVar = w.f202745b;
        wVar.f202746a.ZIDL_A(wVar.nativeHandler, i16, z16);
    }

    public final Object e(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        synchronized (this) {
            v vVarA = v.f202741c.a();
            int i16 = this.f202729a;
            vVarA.getClass();
            w wVar = w.f202745b;
            if (wVar.f202746a.ZIDL_J(wVar.nativeHandler, i16)) {
                if (this.f202731c.isEmpty() && this.f202732d.isEmpty() && this.f202733e.isEmpty()) {
                    this.f202731c.clear();
                    this.f202731c.addAll(wVar.c(this.f202729a));
                    Map map = this.f202737i;
                    b7 b7Var = b7.EmoticonDesignerListDataType_StorePack;
                    int i17 = this.f202729a;
                    map.put(b7Var, Boolean.valueOf(wVar.f202746a.ZIDL_F(wVar.nativeHandler, i17, 1)));
                    this.f202732d.clear();
                    this.f202732d.addAll(wVar.a(this.f202729a));
                    Map map2 = this.f202737i;
                    b7 b7Var2 = b7.EmoticonDesignerListDataType_SingleEmoji;
                    int i18 = this.f202729a;
                    map2.put(b7Var2, Boolean.valueOf(wVar.f202746a.ZIDL_F(wVar.nativeHandler, i18, 2)));
                    this.f202733e.clear();
                    this.f202733e.addAll(wVar.b(this.f202729a));
                    Map map3 = this.f202737i;
                    b7 b7Var3 = b7.EmoticonDesignerListDataType_IPSet;
                    int i19 = this.f202729a;
                    map3.put(b7Var3, Boolean.valueOf(wVar.f202746a.ZIDL_F(wVar.nativeHandler, i19, 3)));
                }
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(o.f202723d));
            } else {
                d(new r(nVar));
            }
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
