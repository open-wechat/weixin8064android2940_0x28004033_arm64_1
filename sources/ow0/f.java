package ow0;

import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f implements mw0.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f322718a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgTmpItem f322719b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ mw0.g f322720c;

    public f(g gVar, SubscribeMsgTmpItem subscribeMsgTmpItem, mw0.g gVar2) {
        this.f322718a = gVar;
        this.f322719b = subscribeMsgTmpItem;
        this.f322720c = gVar2;
    }

    @Override // mw0.g
    public void a() {
        this.f322718a.j(this.f322719b.f67683f, d.f322715d);
        mw0.g gVar = this.f322720c;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // mw0.g
    public void b(String templateId, mw0.h result) {
        o.g(templateId, "templateId");
        o.g(result, "result");
        SubscribeMsgTmpItem subscribeMsgTmpItem = this.f322719b;
        g.i(this.f322718a, subscribeMsgTmpItem.f67683f, result);
        mw0.g gVar = this.f322720c;
        if (gVar != null) {
            gVar.b(subscribeMsgTmpItem.f67683f, result);
        }
    }
}
