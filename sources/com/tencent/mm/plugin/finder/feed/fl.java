package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class fl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f100871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kl f100873f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100874g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(boolean z16, BaseFinderFeed baseFinderFeed, kl klVar, c75.s0 s0Var) {
        super(0);
        this.f100871d = z16;
        this.f100872e = baseFinderFeed;
        this.f100873f = klVar;
        this.f100874g = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f100871d;
        BaseFinderFeed baseFinderFeed = this.f100872e;
        if (z16) {
            baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(baseFinderFeed.getFeedObject().getFeedObject().getPermissionFlag() | 2048);
        } else {
            baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(baseFinderFeed.getFeedObject().getFeedObject().getPermissionFlag() & (-2049));
        }
        kl klVar = this.f100873f;
        MMActivity activity = klVar.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        androidx.lifecycle.c1 c1VarA = zVar.a(activity).a(FinderBulletUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.w5 w5Var = FinderBulletUIC.B;
        c75.s0 s0Var = this.f100874g;
        ((FinderBulletUIC) c1VarA).B3(s0Var, klVar, true);
        e32.b0 b0Var = e32.b0.f218143a;
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        e32.c0 c0VarA = b0Var.a(itemView);
        if (c0VarA != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            androidx.lifecycle.c1 c1VarA2 = zVar.a((AppCompatActivity) context).a(FinderBulletUIC.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            Object obj = s0Var.f20435i;
            kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
            ((FinderBulletUIC) c1VarA2).S3(s0Var, (BaseFinderFeed) obj, false);
            c0VarA.a(klVar.b0());
        }
        return oh5.f0.f319900a;
    }
}
