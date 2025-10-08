package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import ah0.v;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176805e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(gj4.j jVar, y2 y2Var) {
        super(1);
        this.f176804d = jVar;
        this.f176805e = y2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCLong result = (IPCLong) obj;
        kotlin.jvm.internal.o.g(result, "result");
        String strT = v.t(result.f64405d);
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderPlayInfo callback localFeedId: ".concat(strT), null);
        gj4.g gVar = this.f176804d.f247399d;
        y2 y2Var = this.f176805e;
        String str = y2Var.f247558c;
        String str2 = y2Var.f247564i + ":ok";
        HashMap map = new HashMap();
        map.put("localFeedId", strT);
        gVar.c(str, str2, map);
        return f0.f319900a;
    }
}
