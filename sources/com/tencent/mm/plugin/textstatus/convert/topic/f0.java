package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;

/* loaded from: classes10.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f163373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163374e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(p0 p0Var, Context context) {
        super(1);
        this.f163373d = p0Var;
        this.f163374e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String topicId = (String) obj;
        kotlin.jvm.internal.o.g(topicId, "topicId");
        this.f163373d.p(this.f163374e, topicId);
        return oh5.f0.f319900a;
    }
}
