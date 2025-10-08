package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class w9 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f95853d;

    /* renamed from: a, reason: collision with root package name */
    public static final w9 f95850a = new w9();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.r4 f95851b = com.tencent.mm.sdk.platformtools.r4.H("FavTypeOrderManager");

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f95852c = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public static int f95854e = -1;

    public final List a() {
        ArrayList arrayList = new ArrayList();
        String string = f95851b.getString("fav_list_tag", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTypeOrderManager", "[getOrderTypeByLocalCache] content = " + string, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            kotlin.jvm.internal.o.e(string, "null cannot be cast to non-null type kotlin.String");
            Iterator it = wk5.n0.b0(wk5.i0.r(wk5.i0.r(string, "[", "", false), "]", "", false), new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                arrayList.add(wk5.n0.q0((String) it.next()).toString());
            }
        }
        return arrayList;
    }

    public final boolean b() {
        return f95853d && f95852c.size() != 0;
    }
}
