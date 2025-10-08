package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f118642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f118643e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f118644f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f118645g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f118646h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(int i16, long j16, m2 m2Var, int i17, int i18) {
        super(0);
        this.f118642d = i16;
        this.f118643e = j16;
        this.f118644f = m2Var;
        this.f118645g = i17;
        this.f118646h = i18;
    }

    @Override // di5.a
    public Object invoke() {
        FinderObject feedObject;
        StringBuilder sb6 = new StringBuilder("recordPreloadFeed commentScene:");
        int i16 = this.f118642d;
        sb6.append(i16);
        sb6.append(' ');
        long j16 = this.f118643e;
        sb6.append(ah0.v.t(j16));
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", sb6.toString(), null);
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        boolean z16 = finderItemH == null || !finderItemH.isUrlValid();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        int i17 = this.f118646h;
        m2 m2Var = this.f118644f;
        if (z16) {
            Runnable runnable = m2Var.f118699h;
            CopyOnWriteArraySet copyOnWriteArraySet = m2Var.f118700i;
            if (runnable != null) {
                copyOnWriteArraySet.add(Long.valueOf(j16));
                StringBuilder sb7 = new StringBuilder("recordPreloadFeed \u805a\u5408 commentScene:");
                sb7.append(i16);
                sb7.append(" feedId:");
                sb7.append(ah0.v.t(j16));
                sb7.append(" list:");
                ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArraySet, 10));
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    Long l16 = (Long) it.next();
                    kotlin.jvm.internal.o.d(l16);
                    arrayList.add(ah0.v.t(l16.longValue()));
                }
                sb7.append(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFeedDetailService", sb7.toString(), null);
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                copyOnWriteArraySet.add(Long.valueOf(j16));
                i2 i2Var = new i2(m2Var, i16, this.f118645g, i17);
                m2Var.f118699h = i2Var;
                com.tencent.mm.sdk.platformtools.x3.i(i2Var, 300L);
            }
        } else if (finderItemH != null && (feedObject = finderItemH.getFeedObject()) != null) {
            m2Var.f118696e.a(i16, ph5.b0.c(feedObject), i17);
        }
        return f0Var2;
    }
}
