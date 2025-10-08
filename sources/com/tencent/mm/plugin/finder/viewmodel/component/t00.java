package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class t00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f127819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m10 f127821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127822g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127823h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t00(boolean z16, BaseFinderFeed baseFinderFeed, m10 m10Var, c75.s0 s0Var, MMActivity mMActivity) {
        super(0);
        this.f127819d = z16;
        this.f127820e = baseFinderFeed;
        this.f127821f = m10Var;
        this.f127822g = s0Var;
        this.f127823h = mMActivity;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f127819d;
        BaseFinderFeed baseFinderFeed = this.f127820e;
        if (z16) {
            zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
            if (object_extend != null) {
                object_extend.set(30, Long.valueOf(object_extend.getLong(30) & (-2049)));
            }
            baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(baseFinderFeed.getFeedObject().getFeedObject().getPermissionFlag() | 2048);
        } else {
            baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(baseFinderFeed.getFeedObject().getFeedObject().getPermissionFlag() & (-2049));
        }
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f127821f.f127068h;
        c75.s0 s0Var = this.f127822g;
        if (j8Var != null) {
            MMActivity activity = this.f127823h;
            kotlin.jvm.internal.o.g(activity, "activity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            w5 w5Var = FinderBulletUIC.B;
            ((FinderBulletUIC) c1VarA).B3(s0Var, j8Var, true);
        }
        e32.b0 b0Var = e32.b0.f218143a;
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        e32.c0 c0VarA = b0Var.a(itemView);
        if (c0VarA != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            androidx.lifecycle.c1 c1VarA2 = d05.z.f207384a.a((AppCompatActivity) context).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            Object obj = s0Var.f20435i;
            kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
            w5 w5Var2 = FinderBulletUIC.B;
            ((FinderBulletUIC) c1VarA2).S3(s0Var, (BaseFinderFeed) obj, false);
            c0VarA.a(true);
        }
        return oh5.f0.f319900a;
    }
}
