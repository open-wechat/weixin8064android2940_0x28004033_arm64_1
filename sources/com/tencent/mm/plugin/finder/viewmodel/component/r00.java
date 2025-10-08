package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class r00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f127581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f127582e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127583f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m10 f127584g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127585h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r00(MMActivity mMActivity, boolean z16, BaseFinderFeed baseFinderFeed, m10 m10Var, c75.s0 s0Var) {
        super(0);
        this.f127581d = mMActivity;
        this.f127582e = z16;
        this.f127583f = baseFinderFeed;
        this.f127584g = m10Var;
        this.f127585h = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        MMActivity mMActivity = this.f127581d;
        Resources resources = mMActivity.getResources();
        BaseFinderFeed baseFinderFeed = this.f127583f;
        boolean z16 = this.f127582e;
        tw4.u7.h(mMActivity, resources.getString(z16 ? R.string.ne_ : j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject()) ? R.string.npu : R.string.npt));
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null) {
            if (z16) {
                object_extend.set(30, Long.valueOf(object_extend.getLong(30) & (-2049)));
            } else {
                object_extend.set(30, Long.valueOf(object_extend.getLong(30) | 2048));
                baseFinderFeed.getFeedObject().getFeedObject().setPermissionFlag(baseFinderFeed.getFeedObject().getFeedObject().getPermissionFlag() & (-2049));
            }
        }
        com.tencent.mm.plugin.finder.feed.j8 j8Var = this.f127584g.f127068h;
        c75.s0 s0Var = this.f127585h;
        if (j8Var != null) {
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(mMActivity).a(FinderBulletUIC.class);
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
