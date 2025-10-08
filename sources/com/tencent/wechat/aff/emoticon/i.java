package com.tencent.wechat.aff.emoticon;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a */
    public int f202710a;

    /* renamed from: b */
    public boolean f202711b;

    /* renamed from: e */
    public di5.l f202714e;

    /* renamed from: c */
    public final ArrayList f202712c = new ArrayList();

    /* renamed from: d */
    public final ArrayList f202713d = new ArrayList();

    /* renamed from: f */
    public boolean f202715f = true;

    public final Object a(boolean z16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        this.f202714e = new h(nVar);
        l lVarA = l.f202717c.a();
        int i16 = this.f202710a;
        boolean z17 = this.f202711b;
        boolean z18 = this.f202715f;
        lVarA.getClass();
        lVarA.f202719a.put(Integer.valueOf(i16), this);
        n nVar2 = n.f202721b;
        nVar2.f202722a.ZIDL_A(nVar2.nativeHandler, i16, z16, z17, z18);
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final boolean b() {
        l lVarA = l.f202717c.a();
        int i16 = this.f202710a;
        lVarA.getClass();
        n nVar = n.f202721b;
        return nVar.f202722a.ZIDL_C(nVar.nativeHandler, i16);
    }

    public final void c() {
        k kVar = l.f202717c;
        l lVarA = kVar.a();
        int i16 = this.f202710a;
        lVarA.getClass();
        ConcurrentHashMap concurrentHashMap = lVarA.f202719a;
        if (kotlin.jvm.internal.o.b(concurrentHashMap.get(Integer.valueOf(i16)), this)) {
            concurrentHashMap.remove(Integer.valueOf(i16));
        }
        ConcurrentHashMap concurrentHashMap2 = lVarA.f202720b;
        if (((Integer) concurrentHashMap2.get(Integer.valueOf(i16))) != null) {
            concurrentHashMap2.put(Integer.valueOf(i16), Integer.valueOf(r3.intValue() - 1));
        }
        l lVarA2 = kVar.a();
        int i17 = this.f202710a;
        ConcurrentHashMap concurrentHashMap3 = lVarA2.f202720b;
        Integer num = (Integer) concurrentHashMap3.get(Integer.valueOf(i17));
        if (num != null && num.intValue() == 0) {
            concurrentHashMap3.remove(Integer.valueOf(i17));
            n nVar = n.f202721b;
            nVar.f202722a.ZIDL_D(nVar.nativeHandler, i17);
        }
    }

    public final void d(int i16) {
        if (this.f202710a == i16) {
            return;
        }
        this.f202710a = i16;
        l lVarA = l.f202717c.a();
        int i17 = this.f202710a;
        ConcurrentHashMap concurrentHashMap = lVarA.f202720b;
        Integer numValueOf = Integer.valueOf(i17);
        Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(i17));
        if (num == null) {
            num = 0;
        }
        concurrentHashMap.put(numValueOf, Integer.valueOf(num.intValue() + 1));
    }
}
