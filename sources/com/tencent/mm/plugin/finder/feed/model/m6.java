package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.e30;
import java.util.AbstractList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDraftLoader f102305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f102306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f102307f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(FinderProfileDraftLoader finderProfileDraftLoader, long j16, boolean z16) {
        super(0);
        this.f102305d = finderProfileDraftLoader;
        this.f102306e = j16;
        this.f102307f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        e30 e30VarO0;
        FinderProfileDraftLoader finderProfileDraftLoader = this.f102305d;
        Iterator it = finderProfileDraftLoader.getDataList().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) next;
            if (j5Var instanceof sf2.k0) {
                sf2.k0 k0Var = (sf2.k0) j5Var;
                e30 e30Var = k0Var.f355439d;
                long j16 = e30Var.field_localId;
                long j17 = this.f102306e;
                if (j16 == j17) {
                    boolean zIsMemberFeed = e30Var.y0().isMemberFeed();
                    boolean z16 = finderProfileDraftLoader.f101705e;
                    e30 e30Var2 = k0Var.f355439d;
                    if (((zIsMemberFeed && z16) || (!z16 && !e30Var2.y0().isMemberFeed())) && (e30VarO0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc().O0(j17)) != null) {
                        AbstractList dataList = finderProfileDraftLoader.getDataList();
                        int i18 = FinderProfileDraftLoader.f101703o;
                        dataList.set(i16, new sf2.k0(e30VarO0));
                        com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF113903f(), "updateDraft, index:" + i16 + ", " + e30Var2.E0(), null);
                        if (this.f102307f) {
                            finderProfileDraftLoader.getDispatcher().b(i16, 1);
                        } else {
                            finderProfileDraftLoader.getDispatcher().c(i16, 1, new oh5.l(2, 1));
                        }
                    }
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
