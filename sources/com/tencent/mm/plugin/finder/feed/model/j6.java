package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.plugin.finder.storage.e30;
import dl.cb;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderDraftOpEvent f102225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileDraftLoader f102226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(FinderDraftOpEvent finderDraftOpEvent, FinderProfileDraftLoader finderProfileDraftLoader) {
        super(0);
        this.f102225d = finderDraftOpEvent;
        this.f102226e = finderProfileDraftLoader;
    }

    @Override // di5.a
    public Object invoke() {
        FinderDraftOpEvent finderDraftOpEvent = this.f102225d;
        if (finderDraftOpEvent != null) {
            FinderProfileDraftLoader finderProfileDraftLoader = this.f102226e;
            cb cbVar = finderDraftOpEvent.f51618g;
            int i16 = cbVar.f212482a;
            if (i16 == 100) {
                long j16 = cbVar.f212483b;
                com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF116508d(), "add localId: " + j16, null);
                e30 e30VarO0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc().O0(j16);
                if (e30VarO0 != null && (finderProfileDraftLoader.f101705e || !e30VarO0.y0().isMemberFeed())) {
                    new ArrayList();
                    finderProfileDraftLoader.getDataListJustForAdapter().add(0, new sf2.k0(e30VarO0));
                    finderProfileDraftLoader.getDispatcher().a();
                }
            } else if (i16 == 110) {
                long j17 = cbVar.f212483b;
                com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF116508d(), "del localId: " + j17, null);
                Iterator it = finderProfileDraftLoader.getDataList().iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i17 = -1;
                        break;
                    }
                    if (((sf2.j5) it.next()).getItemId() == j17) {
                        break;
                    }
                    i17++;
                }
                if (i17 != -1) {
                    Object objRemove = finderProfileDraftLoader.getDataList().remove(i17);
                    kotlin.jvm.internal.o.f(objRemove, "removeAt(...)");
                    finderProfileDraftLoader.getDispatcher().a();
                    if (finderProfileDraftLoader.getDataList().size() == 0) {
                        finderProfileDraftLoader.f101708h = d6.f101914e;
                        di5.a aVar = finderProfileDraftLoader.f101707g;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                    }
                }
            } else if (i16 == 112) {
                long j18 = cbVar.f212483b;
                com.tencent.mm.sdk.platformtools.m2.j(finderProfileDraftLoader.getF116508d(), "mod localId: " + j18, null);
                int i18 = FinderProfileDraftLoader.f101703o;
                ah0.v.V(new m6(finderProfileDraftLoader, j18, true));
            }
        }
        return oh5.f0.f319900a;
    }
}
