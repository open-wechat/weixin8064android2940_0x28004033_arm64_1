package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import pp2.d6;
import wq4.al2;

@cv4.b
/* loaded from: classes2.dex */
public final class m2 extends bv4.w implements d6 {

    /* renamed from: h, reason: collision with root package name */
    public Runnable f118699h;

    /* renamed from: m, reason: collision with root package name */
    public Runnable f118701m;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.c0 f118695d = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: e, reason: collision with root package name */
    public final c2 f118696e = new c2();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f118697f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f118698g = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f118700i = new CopyOnWriteArraySet();

    /* renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArraySet f118702n = new CopyOnWriteArraySet();

    public void aa(int i16, String encryptedObjectId, boolean z16, String str, di5.p call) {
        kotlin.jvm.internal.o.g(encryptedObjectId, "encryptedObjectId");
        kotlin.jvm.internal.o.g(call, "call");
        FinderObject finderObject = z16 ? (FinderObject) this.f118695d.b(encryptedObjectId) : null;
        if (finderObject != null) {
            call.invoke(encryptedObjectId, finderObject);
            return;
        }
        al2 al2Var = new al2();
        al2Var.set(5, Integer.valueOf(i16));
        al2Var.set(11, str);
        new g32.w3(0L, "", 0, 2, "", true, null, null, 0L, null, false, false, encryptedObjectId, al2Var, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null).j().H(new d2(this, encryptedObjectId, call));
    }

    public void da(FinderObject feed, int i16, int i17) {
        kotlin.jvm.internal.o.g(feed, "feed");
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", "preloadFeed " + ah0.v.t(feed.getId()) + ", commentScene:" + i16 + ", preloadStage:" + i17, null);
        this.f118696e.a(i16, ph5.b0.c(feed), i17);
    }

    public final void fa(int i16, int i17, LinkedList linkedList, int i18, boolean z16) {
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.Rc).getValue()).p()).booleanValue()) {
            al2 al2Var = new al2();
            al2Var.set(5, Integer.valueOf(i16));
            new qp2.a(linkedList, al2Var, i17).j().H(new e2(i16, linkedList, z16, i17, this, i18));
        } else {
            bv4.m mVarC = bv4.n0.c(ap.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            al2 al2Var2 = new al2();
            al2Var2.set(5, Integer.valueOf(i16));
            ap.m0.b((ap.i) mVarC, linkedList, al2Var2, i17, -1, new f2(i16, linkedList, z16, i17, this, i18), new g2(i16, linkedList));
        }
    }
}
