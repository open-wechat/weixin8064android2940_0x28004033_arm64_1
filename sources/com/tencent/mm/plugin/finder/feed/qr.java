package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardActionReportStruct;
import com.tencent.mm.plugin.finder.storage.v30;

/* loaded from: classes2.dex */
public interface qr extends gj2.a {
    void h0(FinderLbsCardActionReportStruct finderLbsCardActionReportStruct, v30 v30Var, int i16);

    void onLoadMore();

    void onRefresh();

    void onRefreshEnd(s65.q3 q3Var);
}
