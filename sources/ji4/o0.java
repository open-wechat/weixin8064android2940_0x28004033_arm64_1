package ji4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mh4.y1;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes9.dex */
public final class o0 implements ci4.h, di4.j, li4.d, ki4.a0 {

    /* renamed from: a */
    public final ki4.y f280296a;

    /* renamed from: b */
    public final MMActivity f280297b;

    /* renamed from: c */
    public ci4.i f280298c;

    /* renamed from: d */
    public ki4.h f280299d;

    /* renamed from: e */
    public ki4.d0 f280300e;

    /* renamed from: f */
    public ki4.a f280301f;

    /* renamed from: g */
    public ki4.q f280302g;

    /* renamed from: h */
    public List f280303h;

    /* renamed from: i */
    public int f280304i;

    /* renamed from: j */
    public final int f280305j;

    /* renamed from: k */
    public final int f280306k;

    /* renamed from: l */
    public boolean f280307l;

    /* renamed from: m */
    public final oh5.g f280308m;

    public o0(ki4.y session, MMActivity context) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(context, "context");
        this.f280296a = session;
        this.f280297b = context;
        this.f280303h = new ArrayList();
        new WeakReference(null);
        this.f280305j = 1;
        this.f280306k = 2;
        this.f280308m = oh5.h.a(new n0(this));
    }

    @Override // ci4.h
    public List a() {
        return this.f280303h;
    }

    @Override // ci4.h
    public void b(ci4.i iVar) {
        this.f280298c = iVar;
    }

    @Override // ci4.h
    public h3 c(ViewGroup parent, ci4.m type) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(type, "type");
        switch (type.ordinal()) {
            case 1:
                View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7p, parent, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                return new d(viewInflate);
            case 2:
                View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e86, parent, false);
                kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                return new j0(viewInflate2);
            case 3:
                View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e81, parent, false);
                kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
                return new y(viewInflate3);
            case 4:
                View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e80, parent, false);
                kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
                return new l(viewInflate4);
            case 5:
                View viewInflate5 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7x, parent, false);
                kotlin.jvm.internal.o.f(viewInflate5, "inflate(...)");
                return new ci4.g(viewInflate5);
            case 6:
            case 7:
            default:
                return new ci4.g(new View(parent.getContext()));
            case 8:
                View viewInflate6 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7t, parent, false);
                kotlin.jvm.internal.o.f(viewInflate6, "inflate(...)");
                return new a0(viewInflate6);
            case 9:
                if (this.f280304i == this.f280306k) {
                    View viewInflate7 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7o, parent, false);
                    kotlin.jvm.internal.o.f(viewInflate7, "inflate(...)");
                    return new b(viewInflate7);
                }
                View viewInflate8 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e7n, parent, false);
                kotlin.jvm.internal.o.f(viewInflate8, "inflate(...)");
                return new b(viewInflate8);
            case 10:
                View viewInflate9 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e81, parent, false);
                kotlin.jvm.internal.o.f(viewInflate9, "inflate(...)");
                return new di4.d(viewInflate9);
            case 11:
                View viewInflate10 = LayoutInflater.from(parent.getContext()).inflate(R.layout.e82, parent, false);
                kotlin.jvm.internal.o.f(viewInflate10, "inflate(...)");
                return new di4.b(viewInflate10);
        }
    }

    public final ki4.z d() {
        return (ki4.z) ((oh5.n) this.f280308m).getValue();
    }

    public ki4.b0 e() {
        ArrayList arrayList = new ArrayList();
        ki4.d0 d0Var = this.f280300e;
        if (d0Var != null) {
            arrayList.add(new ki4.f0(this.f280296a, d0Var.f290367e, d0Var.f290364b, false, 8, null));
            List list = d0Var.f290365c;
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                ki4.y yVar = this.f280296a;
                ki4.e0 e0Var = (ki4.e0) ((fi4.j) obj);
                boolean zC = e0Var.c();
                String str = e0Var.f290373c;
                Integer num = e0Var.f290375e;
                arrayList.add(new ki4.g0(yVar, zC, str, num != null ? num.intValue() : 0, ((ArrayList) list).size(), i16, d0Var.f290367e));
                i16 = i17;
            }
        }
        ki4.h hVar = this.f280299d;
        if (hVar != null) {
            arrayList.add(new ki4.n(this.f280296a, hVar.f290388e, hVar.f290386c, false, 8, null));
        }
        ki4.q qVar = this.f280302g;
        if (qVar != null && (!qVar.f290444c.isEmpty())) {
            arrayList.add(new ki4.u(this.f280296a, qVar.f290458q, qVar.f290457p, false, 8, null));
        }
        return new ki4.b0(arrayList);
    }

    public void f() {
        this.f280307l = true;
        LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
        ArrayList arrayList = new ArrayList();
        ci4.i iVar = this.f280298c;
        y1 y1VarC = iVar != null ? ((ci4.e) ((ci4.p) iVar).f23941e).f23915a.c() : null;
        ki4.y yVar = this.f280296a;
        if (y1VarC != null && y1VarC.f305330a) {
            JSONObject jSONObjectA = yh.l0.a(c1.j(new oh5.l("settingType", 4), new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, y1VarC.f305331b), new oh5.l("isSwitchOn", Boolean.valueOf(!(yVar.a().f290468a.optLong("hideAiSearch", 0L) != 0)))));
            if (jSONObjectA != null) {
                arrayList.add(jSONObjectA);
            }
        }
        ci4.i iVar2 = this.f280298c;
        y1 y1VarB = iVar2 != null ? ((ci4.e) ((ci4.p) iVar2).f23941e).f23915a.b() : null;
        if (y1VarB != null && y1VarB.f305330a) {
            JSONObject jSONObjectA2 = yh.l0.a(c1.j(new oh5.l("settingType", 5), new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, y1VarB.f305331b), new oh5.l("isSwitchOn", Boolean.valueOf(!(yVar.a().f290468a.optLong("hideYuanbaoAd", 0L) != 0)))));
            if (jSONObjectA2 != null) {
                arrayList.add(jSONObjectA2);
            }
        }
        ki4.d0 d0Var = this.f280300e;
        if (d0Var != null) {
            boolean z16 = yVar.a().f290468a.optLong("hideVertical", 0L) != 0;
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("settingType", 1);
            lVarArr[1] = new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, d0Var.f290364b);
            lVarArr[2] = new oh5.l("isSwitchOn", Boolean.valueOf(!z16));
            List list = d0Var.f290365c;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ki4.e0 e0Var = (ki4.e0) ((fi4.j) it.next());
                Iterator it5 = it;
                Map mapK = c1.k(new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, e0Var.f290373c), new oh5.l("visible", Boolean.valueOf(e0Var.c())), new oh5.l("settingType", 2));
                Long l16 = e0Var.f290374d;
                if (l16 != null) {
                    mapK.put("isSwitchOn", Long.valueOf(l16.longValue()));
                }
                Boolean bool = e0Var.f290378h;
                if (bool != null) {
                    mapK.put("isSwitchClosed", Boolean.valueOf(bool.booleanValue()));
                }
                Integer num = e0Var.f290375e;
                if (num != null) {
                    mapK.put("businessType", Integer.valueOf(num.intValue()));
                }
                arrayList2.add(mapK);
                it = it5;
            }
            lVarArr[3] = new oh5.l("items", arrayList2);
            JSONObject jSONObjectA3 = yh.l0.a(c1.j(lVarArr));
            if (jSONObjectA3 != null) {
                arrayList.add(jSONObjectA3);
            }
        }
        ki4.h hVar = this.f280299d;
        if (hVar != null) {
            JSONObject jSONObjectA4 = yh.l0.a(c1.j(new oh5.l("settingType", 3), new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, hVar.f290386c), new oh5.l("isSwitchOn", Boolean.valueOf(!(yVar.a().f290468a.optLong("hidehis", 0L) != 0)))));
            if (jSONObjectA4 != null) {
                arrayList.add(jSONObjectA4);
            }
        }
        ki4.q qVar = this.f280302g;
        if (qVar != null && (!qVar.f290444c.isEmpty())) {
            JSONObject jSONObjectA5 = yh.l0.a(c1.j(new oh5.l("settingType", 6), new oh5.l(FFmpegMetadataRetriever.METADATA_KEY_TITLE, qVar.f290457p), new oh5.l("isSwitchOn", Boolean.valueOf(!(yVar.a().f290468a.optLong("hideHotSearch", 0L) != 0)))));
            if (jSONObjectA5 != null) {
                arrayList.add(jSONObjectA5);
            }
        }
        liteAppReferrerInfo.scene = LiteAppOpenScene.APP;
        liteAppReferrerInfo.extraData = yh.l0.a(c1.j(new oh5.l("sessionId", yVar.f229609a), new oh5.l("items", arrayList)));
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.f135536d = new k0(this);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        MMActivity mMActivity = this.f280297b;
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite292c2ce0ae0ce2b6ff62226ac60ed4b4");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/seach-page-setting/entry");
        bundle.putBoolean("forbidRightGesture", true);
        bundle.putString("minVersion", "2.0.0");
        bundle.putDouble("heightPercent", 0.67d);
        bundle.putBoolean("isHalfScreen", true);
        bundle.putParcelable("liteappReferrerInfo", liteAppReferrerInfo);
        ((com.tencent.mm.feature.lite.i) g0Var).Zd(mMActivity, bundle, true, false, sVar, new l0());
    }

    public void g() {
        ci4.i iVar = this.f280298c;
        if (iVar != null) {
            ((ci4.p) iVar).w(false);
        }
    }

    public final void h() {
        ci4.i iVar = this.f280298c;
        ki4.y session = this.f280296a;
        session.f290471c = iVar;
        m0 m0Var = new m0(d());
        kotlin.jvm.internal.o.g(session, "session");
        MMActivity context = this.f280297b;
        kotlin.jvm.internal.o.g(context, "context");
        this.f280299d = new ki4.h(session, context, m0Var);
        this.f280300e = new ki4.d0(session, context);
        ci4.i iVar2 = this.f280298c;
        int iF = iVar2 != null ? ((ci4.e) ((ci4.p) iVar2).f23941e).f23915a.f() : 0;
        this.f280304i = iF;
        int i16 = this.f280306k;
        int i17 = this.f280305j;
        if (iF == i17 || iF == i16) {
            this.f280301f = new ki4.a(session, context);
        }
        this.f280302g = new ki4.q(session, context);
        ArrayList arrayList = new ArrayList();
        ki4.a aVar = this.f280301f;
        if (aVar != null && this.f280304i == i16) {
            arrayList.add(new di4.e(aVar));
        }
        ki4.d0 d0Var = this.f280300e;
        if (d0Var != null) {
            arrayList.add(new di4.g0(d0Var));
        }
        ki4.h hVar = this.f280299d;
        if (hVar != null) {
            arrayList.add(new di4.k(hVar, this));
        }
        ki4.q qVar = this.f280302g;
        if (qVar != null) {
            arrayList.add(new di4.q(qVar, this));
        }
        ki4.a aVar2 = this.f280301f;
        if (aVar2 != null && this.f280304i == i17) {
            arrayList.add(new di4.e(aVar2));
        }
        arrayList.add(new mi4.e(d()));
        this.f280303h = arrayList;
        ArrayList arrayList2 = new ArrayList();
        ki4.d0 d0Var2 = this.f280300e;
        if (d0Var2 != null) {
            arrayList2.add(d0Var2);
        }
        ki4.h hVar2 = this.f280299d;
        if (hVar2 != null) {
            arrayList2.add(hVar2);
        }
        ki4.q qVar2 = this.f280302g;
        if (qVar2 != null) {
            arrayList2.add(qVar2);
        }
        ki4.a aVar3 = this.f280301f;
        if (aVar3 != null) {
            arrayList2.add(aVar3);
        }
        Iterator it = arrayList2.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            fi4.c cVar = (fi4.c) next;
            cVar.c(i19);
            cVar.a();
            i18 = i19;
        }
        ci4.i iVar3 = this.f280298c;
        if (iVar3 != null) {
            ((ci4.p) iVar3).w(false);
        }
    }

    public void i(boolean z16) throws JSONException {
        long jCurrentTimeMillis;
        ki4.h hVar = this.f280299d;
        if (hVar != null) {
            hVar.f290388e = z16;
            hVar.f290391h = false;
            hVar.h(false);
            hVar.f290392i = false;
            ki4.y yVar = hVar.f290384a;
            ki4.v vVarA = yVar.a();
            if (z16) {
                jCurrentTimeMillis = 0;
            } else {
                boolean z17 = x8.f182599a;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            vVarA.f290468a.put("hidehis", jCurrentTimeMillis);
            yVar.a().a();
        }
        g();
    }

    public void j(boolean z16) throws JSONException {
        long jCurrentTimeMillis;
        ki4.q qVar = this.f280302g;
        if (qVar != null) {
            qVar.f290458q = z16;
            ki4.y yVar = qVar.f290442a;
            ki4.v vVarA = yVar.a();
            if (z16) {
                jCurrentTimeMillis = 0;
            } else {
                boolean z17 = x8.f182599a;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            vVarA.f290468a.put("hideHotSearch", jCurrentTimeMillis);
            yVar.a().a();
        }
        g();
    }

    public void k(boolean z16) throws JSONException {
        long jCurrentTimeMillis;
        ki4.d0 d0Var = this.f280300e;
        if (d0Var != null) {
            d0Var.f290367e = z16;
            ki4.y yVar = d0Var.f290363a;
            ki4.v vVarA = yVar.a();
            if (z16) {
                jCurrentTimeMillis = 0;
            } else {
                boolean z17 = x8.f182599a;
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            vVarA.f290468a.put("hideVertical", jCurrentTimeMillis);
            yVar.a().a();
        }
        g();
    }

    public void l(int i16, boolean z16) throws JSONException {
        ki4.d0 d0Var = this.f280300e;
        if (d0Var != null) {
            boolean z17 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ki4.y yVar = d0Var.f290363a;
            JSONObject jSONObjectOptJSONObject = yVar.a().f290468a.optJSONObject("localVerticalSwitchMap");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            Iterator it = ((ArrayList) d0Var.f290365c).iterator();
            while (it.hasNext()) {
                ki4.e0 e0Var = (ki4.e0) ((fi4.j) it.next());
                Integer num = e0Var.f290375e;
                boolean zC = (num != null && num.intValue() == i16) ? z16 : e0Var.c();
                long j16 = zC ? 0L : jCurrentTimeMillis;
                e0Var.f290374d = Long.valueOf(j16);
                Integer num2 = e0Var.f290375e;
                e0Var.f290377g = zC && num2 != null && num2.intValue() == i16;
                if (num2 != null) {
                    jSONObjectOptJSONObject.put(String.valueOf(num2.intValue()), j16);
                }
            }
            m2.j("FTSGlobalTeachVerticalEntryData", "setSubItemVisible: " + i16 + ", " + z16 + ", " + jSONObjectOptJSONObject, null);
            ki4.v vVarA = yVar.a();
            vVarA.getClass();
            vVarA.f290468a.put("localVerticalSwitchMap", jSONObjectOptJSONObject);
            yVar.a().a();
        }
        g();
    }
}
