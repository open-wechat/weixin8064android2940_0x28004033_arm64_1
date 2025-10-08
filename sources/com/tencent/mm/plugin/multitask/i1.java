package com.tencent.mm.plugin.multitask;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.MulitTaskEvent;
import com.tencent.mm.autogen.events.MultiTaskTabChangedEvent;
import com.tencent.mm.autogen.mmdata.rpt.MultiTaskItemAddStruct;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.repairer.config.multitask.RepairerConfigGlobalDirectToMultiTask;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import dl.dk;
import dl.zj;
import gl.d4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dg4;
import wq4.eg4;
import wq4.xf4;

@cv4.b
/* loaded from: classes9.dex */
public final class i1 extends bv4.w implements j0, androidx.lifecycle.m1 {

    /* renamed from: w */
    public static w0 f141634w;

    /* renamed from: e */
    public volatile d93.b f141637e;

    /* renamed from: f */
    public volatile boolean f141638f;

    /* renamed from: q */
    public final PluginMultiTask$multiTaskTabChangeListener$1 f141646q;

    /* renamed from: r */
    public com.tencent.mm.ipcinvoker.r f141647r;

    /* renamed from: s */
    public final oh5.g f141648s;

    /* renamed from: t */
    public boolean f141649t;

    /* renamed from: u */
    public final androidx.lifecycle.l1 f141650u;

    /* renamed from: v */
    public static final HashMap f141633v = new HashMap();

    /* renamed from: x */
    public static final CopyOnWriteArrayList f141635x = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final String f141636d = "MicroMsg.MultiTask.PluginMultiTask";

    /* renamed from: g */
    public final CopyOnWriteArrayList f141639g = new CopyOnWriteArrayList();

    /* renamed from: h */
    public final String f141640h = "multitask_star";

    /* renamed from: i */
    public final String f141641i = "multitask_star_enable";

    /* renamed from: m */
    public final String f141642m = "multitask_star_init_sync_enable";

    /* renamed from: n */
    public final String f141643n = "multi_task_storage";

    /* renamed from: o */
    public final MultiTaskCallBackBroadcast f141644o = new MultiTaskCallBackBroadcast();

    /* renamed from: p */
    public final x0 f141645p = new x0(this);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.multitask.PluginMultiTask$multiTaskTabChangeListener$1] */
    public i1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f141646q = new IListener<MultiTaskTabChangedEvent>(b0Var) { // from class: com.tencent.mm.plugin.multitask.PluginMultiTask$multiTaskTabChangeListener$1
            {
                this.__eventId = 1772888173;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MultiTaskTabChangedEvent event = (MultiTaskTabChangedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = this.f141594d.f141636d;
                StringBuilder sb6 = new StringBuilder("MultiTaskTabChangedEvent callback, event.data.curIndex: ");
                dk dkVar = event.f51852g;
                sb6.append(dkVar.f212608a);
                m2.j(str, sb6.toString(), null);
                if (dkVar.f212608a == 0) {
                    m0.d(((p1) ((l0) bv4.n0.c(l0.class))).ma(), null, Boolean.TRUE, 1, null);
                } else {
                    m0.b(((p1) ((l0) bv4.n0.c(l0.class))).ma(), Boolean.TRUE, null, 2, null);
                }
                return true;
            }
        };
        this.f141648s = oh5.h.a(z0.f141801d);
        this.f141650u = new androidx.lifecycle.l1();
    }

    public String Ba() {
        if (!a3.q()) {
            IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, IPCVoid.f64407d, g0.class);
            String str = iPCString != null ? iPCString.f64406d : null;
            return str == null ? "" : str;
        }
        StringBuilder sb6 = new StringBuilder();
        String strValueOf = String.valueOf(rg0.j1.b().h());
        boolean z16 = x8.f182599a;
        sb6.append(strValueOf != null ? strValueOf : "");
        sb6.append(System.currentTimeMillis());
        return z2.a(sb6.toString()).toString();
    }

    public void Ca(c93.b bVar) {
        m2.j(this.f141636d, "getMultiTaskInfoList", null);
        if (!a3.q()) {
            com.tencent.mm.ipcinvoker.extension.l.c(this.f141647r);
            a1 a1Var = new a1(bVar, this);
            this.f141647r = a1Var;
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, IPCVoid.f64407d, f0.class, a1Var);
            return;
        }
        int i16 = l0.B0;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var != null) {
            ((j1) k0Var).Fa(bVar);
            return;
        }
        d93.b bVarFa = Fa();
        if (bVarFa != null) {
            bVarFa.N3(bVar);
        }
    }

    public final d93.b Fa() {
        if (this.f141637e == null) {
            synchronized (this) {
                if (this.f141637e == null) {
                    this.f141637e = new d93.b(new ug0.l());
                }
            }
        }
        return this.f141637e;
    }

    public MultiTaskInfo Ia(String id6, int i16) {
        kotlin.jvm.internal.o.g(id6, "id");
        if (a3.q()) {
            return ya(id6, i16);
        }
        Bundle bundle = new Bundle();
        bundle.putString(d4.COL_ID, id6);
        bundle.putInt("type", i16);
        return (MultiTaskInfo) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, h0.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean Ka(MultiTaskInfo multiTaskInfo) throws JSONException {
        MultiTaskInfo multiTaskInfo2;
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        String str = multiTaskInfo.field_id;
        boolean z16 = false;
        z16 = false;
        if ((str == null || str.length() == 0) == true) {
            return false;
        }
        String field_id = multiTaskInfo.field_id;
        kotlin.jvm.internal.o.f(field_id, "field_id");
        int i16 = multiTaskInfo.field_type;
        if (rg0.j1.a()) {
            requireAccountInitialized();
        }
        String strS = r4.H(this.f141643n).s(this.f141640h);
        if (x8.K0(strS) && !this.f141638f) {
            if (a3.q()) {
                return Ma(field_id, i16);
            }
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_ID, field_id);
            bundle.putInt("type", i16);
            IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, i0.class);
            if (iPCBoolean != null) {
                return iPCBoolean.f64400d;
            }
            return false;
        }
        try {
            JSONArray jSONArray = new JSONArray(strS);
            if (jSONArray.length() > 0) {
                int length = jSONArray.length();
                boolean z17 = false;
                for (int i17 = 0; i17 < length; i17++) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                        if (jSONObjectOptJSONObject != null) {
                            ht4.e0 e0Var = MultiTaskInfo.A;
                            try {
                                String string = jSONObjectOptJSONObject.getString("field_id");
                                int i18 = jSONObjectOptJSONObject.getInt("field_type");
                                multiTaskInfo2 = new MultiTaskInfo();
                                multiTaskInfo2.field_id = string;
                                multiTaskInfo2.field_type = i18;
                            } catch (Exception e16) {
                                m2.n("MicroMsg.MultiTaskInfo", e16, "convertJSONObjectToMultiTaskInfo fail, exception:%s", e16);
                                multiTaskInfo2 = null;
                            }
                            if (multiTaskInfo2 != null && TextUtils.equals(multiTaskInfo2.field_id, field_id) && multiTaskInfo2.field_type == i16) {
                                z17 = true;
                            }
                        }
                    } catch (JSONException e17) {
                        e = e17;
                        z16 = z17;
                        m2.n(this.f141636d, e, "load fail, exception:%s", e);
                        m2.j(this.f141636d, "load, hasTaskInfoByMMKV: " + z16, null);
                        return z16;
                    }
                }
                z16 = z17;
            }
        } catch (JSONException e18) {
            e = e18;
        }
        m2.j(this.f141636d, "load, hasTaskInfoByMMKV: " + z16, null);
        return z16;
    }

    public final boolean Ma(String multiTaskId, int i16) {
        MultiTaskInfo multiTaskInfoCa;
        h93.h hVarA;
        kotlin.jvm.internal.o.g(multiTaskId, "multiTaskId");
        w0 w0Var = f141634w;
        boolean z16 = false;
        MultiTaskInfo multiTaskInfoM3 = null;
        if (w0Var != null) {
            MultiTaskUIC multiTaskUIC = (MultiTaskUIC) w0Var;
            if (multiTaskUIC.K3()) {
                q93.i iVar = multiTaskUIC.f141775f;
                if (iVar != null && (hVarA = iVar.a(0, "MultiTaskForMinusScreen")) != null) {
                    Iterator it = ((r93.e0) hVarA).f343566g.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        if (((m93.a) next).f303648d.field_id.equals(multiTaskId)) {
                            z16 = true;
                            break;
                        }
                        i17 = i18;
                    }
                }
                m2.j("MicroMsg.MultiTask.MultiTaskUIC", "hasCurrentMultiInfo, id:%s, ret:%b", multiTaskId, Boolean.valueOf(z16));
                return z16;
            }
        }
        int i19 = l0.B0;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var == null || (multiTaskInfoCa = ((j1) k0Var).Ca(multiTaskId, i16)) == null) {
            d93.b bVarFa = Fa();
            if (bVarFa != null) {
                multiTaskInfoM3 = bVarFa.M3(multiTaskId, i16);
            }
        } else {
            multiTaskInfoM3 = multiTaskInfoCa;
        }
        return multiTaskInfoM3 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Na(java.lang.String r13, int r14, boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.i1.Na(java.lang.String, int, boolean):void");
    }

    public boolean Pa() {
        h93.h hVarA;
        if (rg0.j1.a()) {
            requireAccountInitialized();
        }
        if (this.f141638f) {
            return this.f141639g.isEmpty();
        }
        w0 w0Var = f141634w;
        if (w0Var != null) {
            q93.i iVar = ((MultiTaskUIC) w0Var).f141775f;
            if ((iVar == null || (hVarA = iVar.a(0, "MultiTaskForMinusScreen")) == null) ? false : ((r93.e0) hVarA).f343565f) {
                return !r0.K3();
            }
        }
        String strS = r4.H(this.f141643n).s(this.f141640h);
        if (!x8.K0(strS) || this.f141638f) {
            try {
                return new JSONArray(strS).length() <= 0;
            } catch (JSONException e16) {
                m2.n(this.f141636d, e16, "load fail, exception:%s", e16);
                return true;
            }
        }
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var != null) {
            j1 j1Var = (j1) k0Var;
            if (!ug0.g.class.isAssignableFrom(a93.q.class)) {
                throw new IllegalArgumentException(j1.class.getName().concat(" must extends FeatureServiceComponent"));
            }
            androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(j1Var.getViewModel(), new ug0.e(j1Var)).a(a93.q.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            d93.b bVarJ3 = ((a93.q) ((ug0.g) c1VarA)).J3();
            if ((bVarJ3 != null ? bVarJ3.N3(null).isEmpty() : false) && !com.tencent.wechat.aff.star.d.f202965b.d()) {
                return true;
            }
        } else {
            d93.b bVarFa = Fa();
            List listN3 = bVarFa != null ? bVarFa.N3(null) : null;
            if (listN3 == null || listN3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public void Ra(int i16, Class cls) {
        m2.j(this.f141636d, "registerMultiTaskUIC type:" + i16 + " clazzUic:" + cls, null);
        f141633v.put(Integer.valueOf(i16), cls);
    }

    public void Sa(String str, int i16, boolean z16) {
        if (str != null) {
            if (a3.q()) {
                Na(str, i16, z16);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_ID, str);
            bundle.putInt("type", i16);
            bundle.putBoolean("starOpt", z16);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, i2.class, c1.f141616d);
        }
    }

    public final void Ta() {
        m2.j(this.f141636d, "restore data from storage", null);
        if (!rg0.j1.a()) {
            m2.j(this.f141636d, "account not ready!", null);
            return;
        }
        if (this.f141638f) {
            m2.j(this.f141636d, "restoreData already done!", null);
            return;
        }
        d1 d1Var = new d1(this);
        int i16 = l0.B0;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var != null) {
            ((j1) k0Var).Fa(d1Var);
            return;
        }
        d93.b bVarFa = Fa();
        if (bVarFa != null) {
            bVarFa.N3(d1Var);
        }
    }

    public void aa(String id6, int i16, eg4 showData, byte[] bArr, e93.a multiTaskAddExtarParams) throws JSONException {
        xf4 xf4Var;
        xf4 xf4Var2;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(showData, "showData");
        kotlin.jvm.internal.o.g(multiTaskAddExtarParams, "multiTaskAddExtarParams");
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.field_id = id6;
        multiTaskInfo.field_type = i16;
        multiTaskInfo.field_createTime = kc.c();
        multiTaskInfo.field_updateTime = kc.c();
        multiTaskInfo.field_showData = showData;
        multiTaskInfo.field_data = bArr;
        d93.b bVarFa = Fa();
        Boolean boolValueOf = bVarFa != null ? Boolean.valueOf(bVarFa.L3(multiTaskInfo)) : null;
        if (multiTaskAddExtarParams.f219886a == null && multiTaskAddExtarParams.f219888c) {
            dg4 dg4Var = new dg4();
            dg4Var.set(6, new xf4());
            boolean zSa = ((p1) ((l0) bv4.n0.c(l0.class))).sa(multiTaskInfo);
            xf4 xf4Var3 = (xf4) dg4Var.getCustom(6);
            if (xf4Var3 != null) {
                xf4Var3.set(1, Long.valueOf(zSa ? 1L : 2L));
            }
            dg4Var.set(3, Integer.valueOf(multiTaskInfo.field_type));
            xf4 xf4Var4 = (xf4) dg4Var.getCustom(6);
            if (xf4Var4 != null) {
                xf4Var4.set(0, 11L);
            }
            multiTaskAddExtarParams.f219886a = dg4Var;
        }
        f93.d dVar = f93.d.f227531a;
        dg4 dg4Var2 = multiTaskAddExtarParams.f219886a;
        MultiTaskItemAddStruct multiTaskItemAddStruct = new MultiTaskItemAddStruct();
        multiTaskItemAddStruct.f56471d = multiTaskItemAddStruct.b("ItemId", multiTaskInfo.field_id, true);
        multiTaskItemAddStruct.f56472e = dVar.a(multiTaskInfo.field_type);
        multiTaskItemAddStruct.f56473f = (dg4Var2 == null || (xf4Var2 = (xf4) dg4Var2.getCustom(6)) == null) ? 0L : xf4Var2.getLong(0);
        multiTaskItemAddStruct.f56474g = (dg4Var2 == null || (xf4Var = (xf4) dg4Var2.getCustom(6)) == null) ? 0L : xf4Var.getLong(1);
        multiTaskItemAddStruct.f56475h = multiTaskItemAddStruct.b("ContextId", dg4Var2 != null ? dg4Var2.getString(0) : null, true);
        multiTaskItemAddStruct.f56476i = multiTaskItemAddStruct.b("ItemSubId", dg4Var2 != null ? dg4Var2.getString(4) : null, true);
        multiTaskItemAddStruct.k();
        Boolean bool = Boolean.TRUE;
        boolean zB = kotlin.jvm.internal.o.b(boolValueOf, bool);
        CopyOnWriteArrayList copyOnWriteArrayList = this.f141639g;
        if (zB && !fa(id6, i16)) {
            copyOnWriteArrayList.add(0, new a93.r(id6, i16));
            cb();
            ((mx2.i) bv4.n0.c(mx2.i.class)).Ue(multiTaskInfo);
        }
        if (multiTaskAddExtarParams.f219887b) {
            k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
            ft4.f fVarDa = k0Var != null ? ((j1) k0Var).da() : null;
            if (fVarDa != null) {
                fVarDa.v(new a93.e(false, multiTaskInfo));
            }
        }
        boolean zB2 = kotlin.jvm.internal.o.b(boolValueOf, bool);
        String str = this.f141636d;
        if (zB2) {
            boolean z16 = r4.H("multitask_tips_config").getBoolean("multitask_first_add_flag", false);
            m2.j("MicroMsg.MultiTaskTipsHelper", "isMultiTaskFirstAdd, flag: " + z16, null);
            if (!z16) {
                m2.j(str, "[enterTips] first Add!", null);
                m2.j("MicroMsg.MultiTaskTipsHelper", "setMultiTaskFirstAdd, flag: true", null);
                r4.H("multitask_tips_config").putBoolean("multitask_first_add_flag", true);
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.MultiTaskTipsHelper", "setMultiTaskFirstAddTime, time: " + jCurrentTimeMillis, null);
                r4.H("multitask_tips_config").putLong("multitask_first_add_time", jCurrentTimeMillis);
            }
        }
        m2.j(str, "addTaskInfo, starOpt:" + multiTaskAddExtarParams + ".starOpt, id:" + id6 + ", type:" + i16 + ", success:" + boolValueOf + ", multiTask: " + multiTaskInfo.toJSON() + ", size: " + copyOnWriteArrayList.size(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void cb() throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.concurrent.CopyOnWriteArrayList r1 = r5.f141639g
            r2 = 0
            if (r1 == 0) goto L14
            boolean r3 = r1.isEmpty()     // Catch: org.json.JSONException -> L12
            if (r3 != 0) goto L14
            r3 = 1
            goto L15
        L12:
            r1 = move-exception
            goto L38
        L14:
            r3 = r2
        L15:
            if (r3 == 0) goto L44
            java.util.Iterator r1 = r1.iterator()     // Catch: org.json.JSONException -> L12
        L1b:
            boolean r3 = r1.hasNext()     // Catch: org.json.JSONException -> L12
            if (r3 == 0) goto L44
            java.lang.Object r3 = r1.next()     // Catch: org.json.JSONException -> L12
            a93.r r3 = (a93.r) r3     // Catch: org.json.JSONException -> L12
            java.lang.String r4 = r3.f1796a     // Catch: org.json.JSONException -> L12
            int r3 = r3.f1797b     // Catch: org.json.JSONException -> L12
            org.json.JSONObject r3 = com.tencent.mm.plugin.multitask.model.MultiTaskInfo.D0(r4, r3)     // Catch: org.json.JSONException -> L12
            if (r3 == 0) goto L1b
            int r4 = r2 + 1
            r0.put(r2, r3)     // Catch: org.json.JSONException -> L12
            r2 = r4
            goto L1b
        L38:
            java.lang.Object[] r2 = new java.lang.Object[]{r1}
            java.lang.String r3 = r5.f141636d
            java.lang.String r4 = "saveMultiTaskToMMKV fail, exception:%s"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r1, r4, r2)
        L44:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            boolean r1 = rg0.j1.a()
            if (r1 == 0) goto L57
            r5.requireAccountInitialized()
        L57:
            java.lang.String r1 = r5.f141643n
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.H(r1)
            java.lang.String r2 = r5.f141640h
            r1.A(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.i1.cb():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void da(java.lang.String r18, int r19, wq4.eg4 r20, android.graphics.Bitmap r21, byte[] r22, e93.a r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.i1.da(java.lang.String, int, wq4.eg4, android.graphics.Bitmap, byte[], e93.a):void");
    }

    public final boolean fa(String str, int i16) {
        Object next;
        Iterator it = this.f141639g.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            a93.r rVar = (a93.r) next;
            if (rVar.f1797b == i16 && kotlin.jvm.internal.o.b(rVar.f1796a, str)) {
                break;
            }
        }
        return next != null;
    }

    public boolean ga() {
        if (a3.q()) {
            return ma();
        }
        return r4.H(this.f141643n).getBoolean(this.f141641i, qy1.d.g().c(new RepairerConfigGlobalDirectToMultiTask()) == 1);
    }

    @Override // androidx.lifecycle.m1
    /* renamed from: getViewModelStore */
    public androidx.lifecycle.l1 getViewModel() {
        return this.f141650u;
    }

    public void hb(int i16, String id6, int i17) {
        kotlin.jvm.internal.o.g(id6, "id");
        if (!a3.q()) {
            Bundle bundle = new Bundle();
            bundle.putString(d4.COL_ID, id6);
            bundle.putInt("type", i17);
            bundle.putInt("event_type", i16);
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, p0.class, new e1(this));
            return;
        }
        MulitTaskEvent mulitTaskEvent = new MulitTaskEvent();
        zj zjVar = mulitTaskEvent.f51848g;
        zjVar.f214748c = i16;
        zjVar.f214747b = i17;
        zjVar.f214746a = id6;
        mulitTaskEvent.e();
    }

    public final void lb(String id6, int i16, eg4 showData, byte[] bArr) {
        MultiTaskInfo multiTaskInfoCa;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(showData, "showData");
        int i17 = l0.B0;
        MultiTaskInfo multiTaskInfoM3 = null;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var == null || (multiTaskInfoCa = ((j1) k0Var).Ca(id6, i16)) == null) {
            d93.b bVarFa = Fa();
            if (bVarFa != null) {
                multiTaskInfoM3 = bVarFa.M3(id6, i16);
            }
        } else {
            multiTaskInfoM3 = multiTaskInfoCa;
        }
        if (multiTaskInfoM3 != null) {
            multiTaskInfoM3.field_updateTime = kc.c();
            multiTaskInfoM3.field_type = i16;
            multiTaskInfoM3.field_showData = showData;
            if (bArr != null) {
                multiTaskInfoM3.field_data = bArr;
            }
            d93.b bVarFa2 = Fa();
            if (bVarFa2 != null) {
                MvvmStorage.K3(bVarFa2, multiTaskInfoM3, false, false, 6, null);
            }
            ((mx2.i) bv4.n0.c(mx2.i.class)).ba(multiTaskInfoM3);
        }
    }

    public final boolean ma() {
        return ((Boolean) ((oh5.n) this.f141648s).getValue()).booleanValue();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f141636d, "onAccountInitialized", null);
        this.f141638f = false;
        Ta();
        if ((this.f141649t || !ma()) && !r4.H(this.f141643n).getBoolean(this.f141642m, false)) {
            return;
        }
        r4.H(this.f141643n).putBoolean(this.f141642m, true);
        long jNextInt = new Random().nextInt(300) * 1000;
        rd5.u0 u0Var = rd5.t0.f344539d;
        f1 f1Var = new f1(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(f1Var, jNextInt, null);
        m2.j(this.f141636d, "doStarSync delay: " + jNextInt, null);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(this.f141636d, "onAccountRelease", null);
        this.f141637e = null;
        f141634w = null;
        f141635x.clear();
        this.f141638f = false;
        dead();
        String str = this.f141636d;
        try {
            a3.f181960a.unregisterReceiver(this.f141644o);
            m2.j(str, "unregisterMultiTaskBroadcastReceiver", null);
        } catch (IllegalArgumentException unused) {
            m2.e(str, "unregisterMultiTaskBroadcastReceiver error", null);
        } catch (Exception unused2) {
            m2.e(str, "unregisterMultiTaskBroadcastReceiver error", null);
        }
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Application");
        ((Application) context2).unregisterActivityLifecycleCallbacks(this.f141645p);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        MultiTaskCallBackBroadcast multiTaskCallBackBroadcast = this.f141644o;
        kotlin.jvm.internal.o.g(context, "context");
        String str = this.f141636d;
        m2.j(str, "onCreate", null);
        super.onCreate(context);
        IntentFilter intentFilter = new IntentFilter("com.tencent.mm.multitask");
        try {
            a3.f181960a.unregisterReceiver(multiTaskCallBackBroadcast);
            m2.j(str, "unregisterMultiTaskBroadcastReceiver", null);
        } catch (IllegalArgumentException unused) {
            m2.e(str, "unregisterMultiTaskBroadcastReceiver error", null);
        } catch (Exception unused2) {
            m2.e(str, "unregisterMultiTaskBroadcastReceiver error", null);
        }
        try {
            if (eo.h.a(33)) {
                a3.f181960a.registerReceiver(multiTaskCallBackBroadcast, intentFilter);
            } else {
                a3.f181960a.registerReceiver(multiTaskCallBackBroadcast, intentFilter, 4);
            }
        } catch (Exception unused3) {
            m2.e(str, "registerMultiTaskBroadcastReceiver error", null);
        }
        alive();
        if (a3.q()) {
            ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
            int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
            if (((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) || y8.b(com.tencent.mm.sdk.platformtools.z.f182623h)) {
                com.tencent.wechat.aff.star.e.f202967b.b(qy1.d.g().c(new RepairerConfigGlobalDirectToMultiTask()) == 1);
            }
            String str2 = this.f141643n;
            r4 r4VarH = r4.H(str2);
            String str3 = this.f141641i;
            this.f141649t = r4VarH.getBoolean(str3, false);
            r4.H(str2).putBoolean(str3, ma());
            m2.j(str, "starModeEnable: " + ma() + ", lastStarModeEnable: " + this.f141649t, null);
        }
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Application");
        ((Application) context2).registerActivityLifecycleCallbacks(this.f141645p);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String sa(java.lang.String r5, int r6, int r7, int r8) {
        /*
            r4 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.plugin.multitask.w0 r0 = com.tencent.mm.plugin.multitask.i1.f141634w
            r1 = 0
            if (r0 == 0) goto L71
            com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC r0 = (com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC) r0
            q93.i r0 = r0.f141775f
            if (r0 == 0) goto L6e
            r2 = 0
            java.lang.String r3 = "MultiTaskForMinusScreen"
            h93.h r0 = r0.a(r2, r3)
            if (r0 == 0) goto L6e
            r93.e0 r0 = (r93.e0) r0
            int r5 = r0.O3(r5, r6)
            if (r7 == r5) goto L6e
            if (r5 < 0) goto L6e
            java.util.ArrayList r6 = r0.f343566g
            int r7 = r6.size()
            if (r5 >= r7) goto L6e
            r7 = 4
            r2 = 1
            if (r8 != r7) goto L58
            int r5 = r6.size()
            r6 = 2
            if (r5 > r6) goto L4c
            com.tencent.mm.view.recyclerview.WxRecyclerView r5 = r0.f343568i
            if (r5 == 0) goto L67
            androidx.recyclerview.widget.h3 r5 = r5.o0(r2)
            if (r5 == 0) goto L67
            android.view.View r5 = r5.itemView
            if (r5 == 0) goto L67
            r6 = 2131313856(0x7f0944c0, float:1.824612E38)
            android.view.View r1 = r5.findViewById(r6)
            goto L67
        L4c:
            android.view.View r5 = r0.getRootView()
            r6 = 2131313852(0x7f0944bc, float:1.8246112E38)
            android.view.View r1 = r5.findViewById(r6)
            goto L67
        L58:
            com.tencent.mm.view.recyclerview.WxRecyclerView r6 = r0.f343568i
            if (r6 == 0) goto L62
            int r5 = r5 + r2
            androidx.recyclerview.widget.h3 r5 = r6.o0(r5)
            goto L63
        L62:
            r5 = r1
        L63:
            if (r5 == 0) goto L67
            android.view.View r1 = r5.itemView
        L67:
            s93.g r5 = s93.g.f354108a
            java.lang.String r5 = r5.a(r1)
            goto L70
        L6e:
            java.lang.String r5 = ""
        L70:
            r1 = r5
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.i1.sa(java.lang.String, int, int, int):java.lang.String");
    }

    public final MultiTaskInfo ya(String id6, int i16) {
        MultiTaskInfo multiTaskInfoCa;
        kotlin.jvm.internal.o.g(id6, "id");
        int i17 = l0.B0;
        k0 k0Var = ((p1) ((l0) bv4.n0.c(l0.class))).da() ? (k0) bv4.n0.c(k0.class) : null;
        if (k0Var != null && (multiTaskInfoCa = ((j1) k0Var).Ca(id6, i16)) != null) {
            return multiTaskInfoCa;
        }
        d93.b bVarFa = Fa();
        if (bVarFa != null) {
            return bVarFa.M3(id6, i16);
        }
        return null;
    }
}
