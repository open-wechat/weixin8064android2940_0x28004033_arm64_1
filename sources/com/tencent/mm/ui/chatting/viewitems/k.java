package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class k extends c75.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder f191609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pp2.c f191610b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191611c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191612d;

    public k(ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, pp2.c cVar, com.tencent.mm.storage.i8 i8Var, nx4.c cVar2) {
        this.f191609a = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;
        this.f191610b = cVar;
        this.f191611c = i8Var;
        this.f191612d = cVar2;
    }

    @Override // c75.v
    public long c(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f191611c.getMsgId() + view.hashCode();
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder = this.f191609a;
        di5.p onViewExposedListener = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getOnViewExposedListener();
        if (onViewExposedListener != null) {
            onViewExposedListener.invoke(Boolean.valueOf(z16), Long.valueOf(j18));
        }
        if (z16) {
            zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
            pp2.c cVar = this.f191610b;
            String string = cVar.f329411b.getString(1);
            View viewFindViewById = view.findViewById(R.id.f4x);
            x xVar = z.f193157a;
            boolean zCa = ((v52.y4) i0Var).Ca(string, viewFindViewById, xVar.i(view), chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveId());
            com.tencent.mm.storage.i8 i8Var = this.f191611c;
            if (zCa) {
                xVar.m(cVar.f329411b, com.tencent.mm.storage.d3.E4(i8Var.V0()));
            }
            x.b(xVar, i8Var, this.f191612d, cVar.f329411b, x.a(xVar, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder));
        }
    }
}
