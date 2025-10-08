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
public final class qv {

    /* renamed from: i */
    public static final ux3 f112959i;

    /* renamed from: a */
    public final RelativeLayout f112960a;

    /* renamed from: b */
    public kotlinx.coroutines.x0 f112961b;

    /* renamed from: c */
    public final RecyclerView f112962c;

    /* renamed from: d */
    public final jv f112963d;

    /* renamed from: e */
    public final ArrayList f112964e;

    /* renamed from: f */
    public ov f112965f;

    /* renamed from: g */
    public nv f112966g;

    /* renamed from: h */
    public di5.a f112967h;

    static {
        new fv(null);
        ux3 ux3Var = new ux3();
        ux3Var.set(0, "-1");
        f112959i = ux3Var;
    }

    public qv(RelativeLayout panelRoot) {
        kotlin.jvm.internal.o.g(panelRoot, "panelRoot");
        this.f112960a = panelRoot;
        RecyclerView recyclerView = (RecyclerView) panelRoot.findViewById(R.id.oiv);
        this.f112962c = recyclerView;
        RelativeLayout relativeLayout = (RelativeLayout) panelRoot.findViewById(R.id.esh);
        this.f112963d = new jv(this);
        this.f112964e = new ArrayList();
        this.f112965f = new ov(f112959i, "");
        panelRoot.setOnClickListener(new dv(this));
        panelRoot.setTranslationY(com.tencent.mm.ui.nk.b(panelRoot.getContext()).y);
        relativeLayout.setOnClickListener(new ev(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(panelRoot.getContext(), 0, false));
    }

    public static /* synthetic */ void b(qv qvVar, int i16, String str, String str2, long j16, int i17, Object obj) throws JSONException {
        String str3 = (i17 & 2) != 0 ? "" : str;
        String str4 = (i17 & 4) != 0 ? "" : str2;
        if ((i17 & 8) != 0) {
            j16 = 0;
        }
        qvVar.a(i16, str3, str4, j16);
    }

    public final void a(int i16, String str, String str2, long j16) throws JSONException {
        boolean z16 = false;
        if (i16 == 6 || !kotlin.jvm.internal.o.b(str, f112959i.getString(0))) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i16);
            if (i16 != 1 && i16 != 2) {
                jSONObject.put("effects_id", str);
                jSONObject.put("effects_name", str2);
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
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.E1, jSONObject.toString(), null, 4, null);
            } else {
                bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.a1 a1Var = yc2.a1.f433727e;
                pp2.qa.wf((pp2.qa) mVarC2, 46L, jSONObject.toString(), null, 4, null);
            }
            StringBuilder sb6 = new StringBuilder("#reportAnchorElement living=");
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.W4()) : null);
            sb6.append(' ');
            sb6.append(jSONObject);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveScreenEffectWidget", sb6.toString(), null);
        }
    }

    public final void c(ov ovVar) throws JSONException {
        sh0.f fVar;
        sh0.f fVar2;
        ov ovVar2 = this.f112965f;
        if (!(!kotlin.jvm.internal.o.b(ovVar2.f112759a.getString(0), ovVar.f112759a.getString(0)))) {
            ovVar2 = null;
        }
        ux3 ux3Var = ovVar.f112759a;
        if (ovVar2 != null) {
            ux3 ux3Var2 = ovVar2.f112759a;
            if (!kotlin.jvm.internal.o.b(ux3Var2.getString(0), f112959i.getString(0))) {
                a(7, ux3Var2.getString(0), ux3Var2.getString(1), System.currentTimeMillis() - qb2.nc.f334708t);
                if (kotlin.jvm.internal.o.b(ux3Var.getString(0), "-1")) {
                    b(this, 6, ux3Var2.getString(0), ux3Var2.getString(1), 0L, 8, null);
                }
            }
        }
        this.f112965f = ovVar;
        qb2.nc ncVar = qb2.nc.f334681a;
        ncVar.e0(ovVar);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveScreenEffectWidget", "#curSelectedFilter set " + ux3Var.getString(0), null);
        if (kotlin.jvm.internal.o.b(ux3Var.getString(0), "-1")) {
            th0.q qVarE = ncVar.e();
            if (qVarE != null && (fVar2 = qVarE.f221503t) != null) {
                ((sh0.t) fVar2).h(ph5.p0.f327427d);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            String string = ux3Var.getString(0);
            if (string == null) {
                string = "";
            }
            arrayList.add(new oh5.l(string, ovVar.f112760b));
            th0.q qVarE2 = ncVar.e();
            if (qVarE2 != null && (fVar = qVarE2.f221503t) != null) {
                ((sh0.t) fVar).h(arrayList);
            }
        }
        String string2 = this.f112965f.f112759a.getString(0);
        String str = string2 != null ? string2 : "";
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h0.f433913i.a("effects_id_list", str);
    }
}
