package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f114912d;

    /* renamed from: e, reason: collision with root package name */
    public Object f114913e;

    /* renamed from: f, reason: collision with root package name */
    public int f114914f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f114915g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f114916h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f114917i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ug2.c f114918m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(WxRecyclerView wxRecyclerView, t tVar, ug2.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f114916h = wxRecyclerView;
        this.f114917i = tVar;
        this.f114918m = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f114916h, this.f114917i, this.f114918m, continuation);
        oVar.f114915g = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fe A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0099 -> B:25:0x009d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ed -> B:29:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00f2 -> B:31:0x00f3). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
