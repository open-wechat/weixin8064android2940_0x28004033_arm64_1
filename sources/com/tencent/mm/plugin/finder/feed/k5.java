package com.tencent.mm.plugin.finder.feed;

import java.io.IOException;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParserException;
import wq4.pt0;
import wq4.qp0;

/* loaded from: classes2.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f101307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f101308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f101309f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qp0 f101310g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(b7 b7Var, String str, long j16, qp0 qp0Var) {
        super(0);
        this.f101307d = b7Var;
        this.f101308e = str;
        this.f101309f = j16;
        this.f101310g = qp0Var;
    }

    @Override // di5.a
    public Object invoke() throws XmlPullParserException, JSONException, IOException {
        pt0 pt0Var;
        z2 z2Var = new z2(this.f101308e, this.f101309f, (pt0) this.f101310g.getCustom(1));
        b7 b7Var = this.f101307d;
        b7Var.f100498w = z2Var;
        StringBuilder sb6 = new StringBuilder("refresh title wording: ");
        z2 z2Var2 = b7Var.f100498w;
        sb6.append((z2Var2 == null || (pt0Var = z2Var2.f105357c) == null) ? null : pt0Var.getString(0));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        b7Var.v0();
        return oh5.f0.f319900a;
    }
}
