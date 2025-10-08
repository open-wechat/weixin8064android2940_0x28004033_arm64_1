package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.feed.g7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.flow.q2;
import pp2.k9;
import wq4.h47;
import wq4.mt0;

/* loaded from: classes2.dex */
public final class b1 extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f104054d;

    /* renamed from: e, reason: collision with root package name */
    public FinderItem f104055e;

    /* renamed from: f, reason: collision with root package name */
    public int f104056f;

    /* renamed from: g, reason: collision with root package name */
    public long f104057g;

    /* renamed from: h, reason: collision with root package name */
    public g7 f104058h;

    /* renamed from: i, reason: collision with root package name */
    public h47 f104059i;

    /* renamed from: m, reason: collision with root package name */
    public int f104060m;

    /* renamed from: p, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f104063p;

    /* renamed from: r, reason: collision with root package name */
    public final h2 f104065r;

    /* renamed from: s, reason: collision with root package name */
    public final m2 f104066s;

    /* renamed from: t, reason: collision with root package name */
    public final h2 f104067t;

    /* renamed from: u, reason: collision with root package name */
    public final m2 f104068u;

    /* renamed from: v, reason: collision with root package name */
    public final h2 f104069v;

    /* renamed from: w, reason: collision with root package name */
    public final m2 f104070w;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f104061n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public int f104062o = -1;

    /* renamed from: q, reason: collision with root package name */
    public boolean f104064q = true;

    public b1() {
        zk5.u uVar = zk5.u.DROP_OLDEST;
        h2 h2VarB = q2.b(0, 1, uVar, 1, null);
        this.f104065r = h2VarB;
        this.f104066s = kotlinx.coroutines.flow.l.a(h2VarB);
        h2 h2VarB2 = q2.b(0, 1, uVar, 1, null);
        this.f104067t = h2VarB2;
        this.f104068u = kotlinx.coroutines.flow.l.a(h2VarB2);
        h2 h2VarB3 = q2.b(0, Integer.MAX_VALUE, null, 5, null);
        this.f104069v = h2VarB3;
        this.f104070w = kotlinx.coroutines.flow.l.a(h2VarB3);
    }

    public static final void A3(b1 b1Var, Context context, mt0 mt0Var) {
        g42.d dVarR;
        b1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null || (dVarR = k9.R(jzVar, 0, 1, null)) == null) {
            return;
        }
        long id6 = b1Var.B3().getId();
        int i16 = b1Var.f104060m;
        long j16 = mt0Var.getLong(1);
        g42.a aVar = new g42.a(30, id6);
        aVar.f236007g = new g42.c(0, false, false, i16, j16, 0, 36, null);
        dVarR.a(aVar);
    }

    public final FinderItem B3() {
        FinderItem finderItem = this.f104055e;
        if (finderItem != null) {
            return finderItem;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f104063p = null;
    }
}
