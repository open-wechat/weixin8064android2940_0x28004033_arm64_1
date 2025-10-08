package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;

/* loaded from: classes10.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f163394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163395e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, Context context) {
        super(1);
        this.f163394d = qVar;
        this.f163395e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String topicId = (String) obj;
        kotlin.jvm.internal.o.g(topicId, "topicId");
        this.f163394d.p(this.f163395e, topicId);
        return oh5.f0.f319900a;
    }
}
