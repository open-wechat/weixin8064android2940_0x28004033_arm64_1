package ow0;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f322713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f322714b;

    public c(g gVar, String str) {
        this.f322713a = gVar;
        this.f322714b = str;
    }

    @Override // mw0.g
    public void a() {
        this.f322713a.j(this.f322714b, d.f322715d);
    }

    @Override // mw0.g
    public void b(String templateId, mw0.h result) {
        o.g(templateId, "templateId");
        o.g(result, "result");
        g.i(this.f322713a, templateId, result);
    }
}
