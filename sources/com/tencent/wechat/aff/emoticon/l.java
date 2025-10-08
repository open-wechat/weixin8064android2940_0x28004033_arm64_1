package com.tencent.wechat.aff.emoticon;

import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.f7;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class l {

    /* renamed from: c, reason: collision with root package name */
    public static final k f202717c = new k(null);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f202718d = oh5.h.a(j.f202716d);

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202719a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202720b = new ConcurrentHashMap();

    public final ArrayList a(int i16) {
        n nVar = n.f202721b;
        nVar.getClass();
        ArrayList arrayListMmpbListUnSerializeFromBasic = ZidlUtil.mmpbListUnSerializeFromBasic(f7.T, nVar.f202722a.ZIDL_B(nVar.nativeHandler, i16));
        kotlin.jvm.internal.o.f(arrayListMmpbListUnSerializeFromBasic, "getStorePackList(...)");
        return arrayListMmpbListUnSerializeFromBasic;
    }
}
