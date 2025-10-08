package com.tencent.mm.plugin.finder.live.widget;

import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ux3;

/* loaded from: classes3.dex */
public final class id {

    /* renamed from: i */
    public static final ux3 f112078i;

    /* renamed from: a */
    public final RelativeLayout f112079a;

    /* renamed from: b */
    public kotlinx.coroutines.x0 f112080b;

    /* renamed from: c */
    public final RecyclerView f112081c;

    /* renamed from: d */
    public final bd f112082d;

    /* renamed from: e */
    public final ArrayList f112083e;

    /* renamed from: f */
    public gd f112084f;

    /* renamed from: g */
    public fd f112085g;

    /* renamed from: h */
    public di5.a f112086h;

    static {
        new xc(null);
        ux3 ux3Var = new ux3();
        ux3Var.set(0, "-1");
        f112078i = ux3Var;
    }

    public id(RelativeLayout panelRoot) {
        kotlin.jvm.internal.o.g(panelRoot, "panelRoot");
        this.f112079a = panelRoot;
        RecyclerView recyclerView = (RecyclerView) panelRoot.findViewById(R.id.ese);
        this.f112081c = recyclerView;
        RelativeLayout relativeLayout = (RelativeLayout) panelRoot.findViewById(R.id.esh);
        this.f112082d = new bd(this);
        this.f112083e = new ArrayList();
        this.f112084f = new gd(f112078i, "");
        panelRoot.setOnClickListener(new vc(this));
        panelRoot.setTranslationY(com.tencent.mm.ui.nk.b(panelRoot.getContext()).y);
        relativeLayout.setOnClickListener(new wc(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(panelRoot.getContext(), 0, false));
    }

    public static /* synthetic */ void b(id idVar, int i16, String str, String str2, long j16, int i17, Object obj) throws JSONException {
        String str3 = (i17 & 2) != 0 ? "" : str;
        String str4 = (i17 & 4) != 0 ? "" : str2;
        if ((i17 & 8) != 0) {
            j16 = 0;
        }
        idVar.a(i16, str3, str4, j16);
    }

    public final void a(int i16, String str, String str2, long j16) throws JSONException {
        boolean z16 = false;
        if (i16 == 6 || !kotlin.jvm.internal.o.b(str, f112078i.getString(0))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            if (i16 != 1 && i16 != 2) {
                jSONObject.put("accessories_id", str);
                jSONObject.put("accessories_name", str2);
            }
            if (i16 == 7) {
                jSONObject.put("use_time", j16);
            }
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var != null && v0Var.W4()) {
                z16 = true;
            }
            if (z16) {
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.B1, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.a1 a1Var = yc2.a1.f433727e;
                pp2.qa.wf((pp2.qa) mVarC2, 40L, jSONObject.toString(), null, 4, null);
            }
            StringBuilder sb6 = new StringBuilder("#reportAnchorElement living=");
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.W4()) : null);
            sb6.append(' ');
            sb6.append(jSONObject);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveElementWidget", sb6.toString(), null);
        }
    }

    public final void c(gd gdVar) throws JSONException {
        sh0.f fVar;
        sh0.f fVar2;
        gd gdVar2 = this.f112084f;
        if (!(!kotlin.jvm.internal.o.b(gdVar2.f111892a.getString(0), gdVar.f111892a.getString(0)))) {
            gdVar2 = null;
        }
        ux3 ux3Var = gdVar.f111892a;
        if (gdVar2 != null) {
            ux3 ux3Var2 = gdVar2.f111892a;
            if (!kotlin.jvm.internal.o.b(ux3Var2.getString(0), f112078i.getString(0))) {
                a(7, ux3Var2.getString(0), ux3Var2.getString(1), System.currentTimeMillis() - qb2.nc.f334707s);
                if (kotlin.jvm.internal.o.b(ux3Var.getString(0), "-1")) {
                    b(this, 6, ux3Var2.getString(0), ux3Var2.getString(1), 0L, 8, null);
                }
            }
        }
        this.f112084f = gdVar;
        qb2.nc ncVar = qb2.nc.f334681a;
        ncVar.b0(gdVar);
        StringBuilder sb6 = new StringBuilder("#curSelectedFilter set ");
        sb6.append(ux3Var != null ? ux3Var.getString(0) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveElementWidget", sb6.toString(), null);
        if (kotlin.jvm.internal.o.b(ux3Var.getString(0), "-1")) {
            th0.q qVarE = ncVar.e();
            if (qVarE == null || (fVar2 = qVarE.f221503t) == null) {
                return;
            }
            ((sh0.t) fVar2).d(ph5.p0.f327427d);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String string = ux3Var.getString(0);
        if (string == null) {
            string = "";
        }
        arrayList.add(new oh5.l(string, gdVar.f111893b));
        th0.q qVarE2 = ncVar.e();
        if (qVarE2 == null || (fVar = qVarE2.f221503t) == null) {
            return;
        }
        ((sh0.t) fVar).d(arrayList);
    }
}
