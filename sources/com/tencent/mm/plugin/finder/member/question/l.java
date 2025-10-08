package com.tencent.mm.plugin.finder.member.question;

import android.content.Context;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f114407d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f114408e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f114409f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s sVar, s0 s0Var, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f114407d = sVar;
        this.f114408e = s0Var;
        this.f114409f = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, IllegalAccessException, IllegalArgumentException {
        Context context = this.f114408e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s sVar = this.f114407d;
        String str = sVar.f114421e;
        int i16 = sVar.f114422f.f101654f;
        sVar.c(context, this.f114409f, str, i16 == 5 || i16 == 6 || i16 == 7 ? 104 : 0);
        return f0.f319900a;
    }
}
