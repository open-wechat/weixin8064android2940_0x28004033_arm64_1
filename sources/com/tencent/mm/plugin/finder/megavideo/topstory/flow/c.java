package com.tencent.mm.plugin.finder.megavideo.topstory.flow;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.pr2;
import wq4.qr2;

/* loaded from: classes2.dex */
public final class c extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public final pr2 f113980a;

    /* renamed from: b, reason: collision with root package name */
    public final qr2 f113981b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(pr2 req, qr2 resp, int i16, int i17, String str) {
        super(i16, i17, str);
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(resp, "resp");
        this.f113980a = req;
        this.f113981b = resp;
    }

    public String toString() {
        return "req type=" + this.f113980a.getInteger(10) + '\t' + j42.i0.j(this.f113981b.getList(1));
    }
}
