package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.gu2;
import wq4.jp1;

/* loaded from: classes.dex */
public final class f8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m8 f109939a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f109940b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderContact f109941c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f109942d;

    public f8(m8 m8Var, View view, FinderContact finderContact, View view2) {
        this.f109939a = m8Var;
        this.f109940b = view;
        this.f109941c = finderContact;
        this.f109942d = view2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 jp1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j(this.f109939a.H, "CgiFinderLivePrepare: errCode=" + fVar.f66521b + ", errType=" + fVar.f66520a, null);
        if (fVar.f66521b == 0 && fVar.f66520a == 0) {
            q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
            gu2 gu2Var = bVarV2 != null ? (gu2) bVarV2.D0().getCustom(22) : null;
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na naVar = (dz0.na) mVarC;
            Context context = this.f109940b.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            Intent intent = new Intent();
            intent.putExtra("KEY_FINDER_LIVE_NOTICE_IS_FROM_LIVE", true);
            FinderContact finderContact = this.f109941c;
            tb2.e eVar = qb2.nc.E;
            dz0.na.g4(naVar, activity, intent, finderContact, 1012, true, gu2Var, Boolean.valueOf(((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0)) > 0), null, false, null, y61.h.CTRL_INDEX, null);
        } else {
            tw4.u7.makeText(this.f109942d.getContext(), R.string.msg_net_error, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
