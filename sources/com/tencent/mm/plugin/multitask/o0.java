package com.tencent.mm.plugin.multitask;

import com.tencent.mm.autogen.events.MulitTaskEvent;
import dl.zj;

/* loaded from: classes9.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f141664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f141665e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f141666f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(int i16, String str, int i17) {
        super(0);
        this.f141664d = i16;
        this.f141665e = str;
        this.f141666f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        MulitTaskEvent mulitTaskEvent = new MulitTaskEvent();
        zj zjVar = mulitTaskEvent.f51848g;
        zjVar.f214747b = this.f141664d;
        zjVar.f214746a = this.f141665e;
        zjVar.f214748c = this.f141666f;
        mulitTaskEvent.e();
        return oh5.f0.f319900a;
    }
}
