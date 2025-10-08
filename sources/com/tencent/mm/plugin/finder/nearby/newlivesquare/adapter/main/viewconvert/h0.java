package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114761d;

    /* renamed from: e, reason: collision with root package name */
    public int f114762e;

    /* renamed from: f, reason: collision with root package name */
    public int f114763f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ug2.e f114764g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f114765h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f114766i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ug2.e eVar, WxRecyclerView wxRecyclerView, i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f114764g = eVar;
        this.f114765h = wxRecyclerView;
        this.f114766i = i0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f114764g, this.f114765h, this.f114766i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0066 -> B:21:0x0069). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.h0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
