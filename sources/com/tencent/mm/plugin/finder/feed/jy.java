package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class jy implements yt4.l0 {

    /* renamed from: a */
    public final /* synthetic */ qy f101298a;

    /* renamed from: b */
    public final /* synthetic */ ay f101299b;

    public jy(qy qyVar, ay ayVar) {
        this.f101298a = qyVar;
        this.f101299b = ayVar;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        ay ayVar = this.f101299b;
        qy qyVar = this.f101298a;
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "checkAndShowBusinessPermissionDialog, no poi permission,loadType=" + ayVar, null);
            qyVar.l(-3, sf2.h5.f355389e);
            return;
        }
        qy.a(qyVar);
        qyVar.f103015b.T0(-3);
        com.tencent.mm.sdk.platformtools.m2.j(qyVar.f103019f, "checkAndShowBusinessPermissionDialog grant permission,loadType=" + ayVar, null);
        int iOrdinal = ayVar.ordinal();
        or orVar = qyVar.f103016c;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal == 2 && orVar != null) {
                    RefreshLoadMoreLayout refreshLoadMoreLayoutG = ((gz) orVar).g();
                    int i16 = RefreshLoadMoreLayout.f200102r1;
                    refreshLoadMoreLayoutG.L(false);
                }
            } else if (orVar != null) {
                RefreshLoadMoreLayout.K(((gz) orVar).g(), false, 1, null);
            }
        } else if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = ((gz) orVar).g();
            int i17 = RefreshLoadMoreLayout.f200102r1;
            refreshLoadMoreLayoutG2.L(false);
        }
        if (orVar != null) {
            RefreshLoadMoreLayout refreshLoadMoreLayoutG3 = ((gz) orVar).g();
            if (refreshLoadMoreLayoutG3.getEnableLoadMore()) {
                return;
            }
            refreshLoadMoreLayoutG3.setEnableLoadMore(true);
            if (refreshLoadMoreLayoutG3.getF200111x() == null) {
                View viewInflate = com.tencent.mm.ui.ad.b(qyVar.f103014a).inflate(R.layout.dxa, (ViewGroup) null);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                refreshLoadMoreLayoutG3.setLoadMoreFooter(viewInflate);
            }
        }
    }
}
