package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.EllipsizedTextView;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.widget.FlowTextMixView;

/* loaded from: classes2.dex */
public final class b0 extends b {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.j8 f97408g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f97409h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c75.s0 holder, BaseFinderFeed currentItem, com.tencent.mm.plugin.finder.feed.j8 contract, Context context, int i16, kotlin.jvm.internal.i iVar) {
        super(holder, currentItem);
        if ((i16 & 8) != 0) {
            context = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(currentItem, "currentItem");
        kotlin.jvm.internal.o.g(contract, "contract");
        kotlin.jvm.internal.o.g(context, "context");
        this.f97408g = contract;
        this.f97409h = context;
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.n0
    public void a() {
    }

    @Override // com.tencent.mm.plugin.finder.convert.b, com.tencent.mm.plugin.finder.convert.o0
    public void b() {
        FinderAuthInfo finderAuthInfo;
        FinderAuthInfo finderAuthInfoE;
        wq4.mj mjVarA;
        c75.s0 s0Var = this.f97405d;
        FlowTextMixView flowTextMixView = (FlowTextMixView) s0Var.itemView.findViewById(R.id.g9g);
        if (flowTextMixView != null) {
            flowTextMixView.setOneLineMode(true);
        }
        BaseFinderFeed baseFinderFeed = this.f97406e;
        String strN = baseFinderFeed.n();
        boolean zF = b32.d.f(baseFinderFeed.getContact());
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (zF) {
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w("", null, 2, null);
            View viewN = s0Var.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN, "getView(...)");
            dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
        } else {
            fj0.d dVarA2 = p1Var.a();
            oe2.w wVar2 = new oe2.w(strN, null, 2, null);
            View viewN2 = s0Var.n(R.id.a_4);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            dVarA2.c(wVar2, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        }
        ((EllipsizedTextView) s0Var.n(R.id.a8p)).setText(baseFinderFeed.getFeedObject().getNickNameSpan());
        b32.s1 contact = baseFinderFeed.getContact();
        if (contact != null) {
            b32.s1 contact2 = baseFinderFeed.getContact();
            if (contact2 == null || (mjVarA = b32.d.a(contact2, false)) == null || (finderAuthInfoE = b32.d.e(mjVarA)) == null) {
                finderAuthInfoE = contact.field_authInfo;
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.g1 g1Var = b32.g1.f11555a;
            View viewN3 = s0Var.n(R.id.f40027a85);
            kotlin.jvm.internal.o.f(viewN3, "getView(...)");
            pp2.la.a(g1Var, (ImageView) viewN3, finderAuthInfoE, 0, 4, null);
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.dzo);
        if (viewGroup != null) {
            viewGroup.setTag(R.id.e79, baseFinderFeed.getFeedObject().getNickNameSpan());
            b32.s1 contact3 = baseFinderFeed.getContact();
            viewGroup.setTag(R.id.e5i, Integer.valueOf((contact3 == null || (finderAuthInfo = contact3.field_authInfo) == null) ? 0 : finderAuthInfo.getAuthIconType()));
            b32.s1 contact4 = baseFinderFeed.getContact();
            viewGroup.setTag(R.id.e5t, Integer.valueOf(contact4 != null ? contact4.field_friendFollowCount : 0));
        }
        s0Var.itemView.requestLayout();
    }
}
