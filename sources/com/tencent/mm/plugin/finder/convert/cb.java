package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Map;

/* loaded from: classes2.dex */
public final class cb implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97509a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97510b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f97511c;

    public cb(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, String str) {
        this.f97509a = s0Var;
        this.f97510b = baseFinderFeed;
        this.f97511c = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        fk2.x1 x1Var = fk2.x1.f230685a;
        Context context = this.f97509a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapC = x1Var.c(context);
        mapC.putAll(ph5.c1.j(new oh5.l("feed_id", ah0.v.t(this.f97510b.getItemId())), new oh5.l("bubble_text", this.f97511c)));
        return mapC;
    }
}
