package com.tencent.mm.plugin.finder.member.all;

import android.content.Context;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f114154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f114155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f114157g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, s0 s0Var, BaseFinderFeed baseFinderFeed, int i16) {
        super(0);
        this.f114154d = mVar;
        this.f114155e = s0Var;
        this.f114156f = baseFinderFeed;
        this.f114157g = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, IllegalAccessException, IllegalArgumentException {
        Context context = this.f114155e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        m mVar = this.f114154d;
        mVar.c(context, this.f114156f, mVar.f114164e, this.f114157g);
        return f0.f319900a;
    }
}
