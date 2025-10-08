package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import org.json.JSONException;
import wq4.s12;

/* loaded from: classes9.dex */
public final class m extends c75.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder f191749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s12 f191750b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191751c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f191752d;

    public m(ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder, s12 s12Var, com.tencent.mm.storage.i8 i8Var, nx4.c cVar) {
        this.f191749a = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder;
        this.f191750b = s12Var;
        this.f191751c = i8Var;
        this.f191752d = cVar;
    }

    @Override // c75.v
    public long c(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f191751c.getMsgId() + view.hashCode();
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        ChatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder = this.f191749a;
        di5.p onViewExposedListener = chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getOnViewExposedListener();
        if (onViewExposedListener != null) {
            onViewExposedListener.invoke(Boolean.valueOf(z16), Long.valueOf(j18));
        }
        if (z16) {
            zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
            s12 s12Var = this.f191750b;
            String string = s12Var.getString(1);
            View viewFindViewById = view.findViewById(R.id.f4x);
            x xVar = z.f193157a;
            boolean zCa = ((v52.y4) i0Var).Ca(string, viewFindViewById, xVar.i(view), chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder.getLiveId());
            com.tencent.mm.storage.i8 i8Var = this.f191751c;
            if (zCa) {
                xVar.m(s12Var, com.tencent.mm.storage.d3.E4(i8Var.V0()));
            }
            x.b(xVar, i8Var, this.f191752d, s12Var, x.a(xVar, chatingItemAppMsgFinderLiveFeed$AppMsgFinderLiveFeedHolder));
        }
    }
}
