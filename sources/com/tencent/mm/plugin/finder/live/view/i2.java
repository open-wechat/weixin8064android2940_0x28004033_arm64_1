package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class i2 extends j2 {

    /* renamed from: h, reason: collision with root package name */
    public final ya2.p f110007h;

    /* renamed from: i, reason: collision with root package name */
    public final xa2.j f110008i;

    /* renamed from: m, reason: collision with root package name */
    public final View f110009m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f110010n;

    /* JADX WARN: Illegal instructions before constructor call */
    public i2(tb2.e liveData, View root, n92.e userInterface, n92.c micLinkPluginAbility) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        kotlin.jvm.internal.o.g(micLinkPluginAbility, "micLinkPluginAbility");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(liveData, context);
        this.f110010n = oh5.h.a(new h2(this, liveData, micLinkPluginAbility));
        View viewInflate = View.inflate(getContext(), R.layout.f44931am1, this);
        View viewFindViewById = viewInflate.findViewById(R.id.qtx);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110009m = viewFindViewById;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.f110008i = new xa2.j(context2, liveData, viewInflate, micLinkPluginAbility, userInterface, new e2(this));
        View viewFindViewById2 = viewInflate.findViewById(R.id.qzr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110007h = new ya2.p(root, viewFindViewById2, liveData, userInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final va2.p getInviteWidget() {
        return (va2.p) ((oh5.n) this.f110010n).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void a(int i16) throws JSONException {
        this.f110040e = this.f110041f == i16;
        if (i16 == 0) {
            qa2.s.b(qa2.s.f334078a, yc2.m2.f434120v, "1", null, 0, 0, 28, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void e() throws Resources.NotFoundException {
        this.f110042g = true;
        this.f110007h.n();
        this.f110008i.r("onBind");
        View view = this.f110009m;
        if (view == null) {
            kotlin.jvm.internal.o.o("inviteListLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveApplyLinkNewVisitorView", "onBind", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (p()) {
            getInviteWidget().f();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void f() {
        this.f110042g = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void g(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveApplyLinkVisitorView", "keyboardChange show:" + z16 + " height:" + i16, null);
        this.f110007h.o(z16, i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void h(long j16) throws Resources.NotFoundException {
        this.f110007h.p(j16);
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void i(tb2.e eVar) {
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void j() {
        this.f110007h.q();
        this.f110008i.r("onNotifyDataChanged");
        if (p()) {
            getInviteWidget().c();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void k(boolean z16, xd2.p pVar) {
        this.f110007h.r(z16, pVar);
        this.f110008i.o(z16, pVar);
        if (p()) {
            getInviteWidget().c();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.view.j2
    public void l(tb2.e eVar) {
        ya2.p pVar = this.f110007h;
        pVar.getClass();
        ah0.v.V(new ya2.l(pVar));
        this.f110008i.r("onTimerUpdateData");
        if (p()) {
            getInviteWidget().c();
        }
    }

    public final boolean p() {
        return (((zd2.x0) getLiveData().a(zd2.x0.class)).O3() || ((zd2.v0) getLiveData().a(zd2.v0.class)).I) && this.f110042g;
    }
}
