package com.tencent.mm.plugin.notification.base;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NotificationSendFailMsgFinishEvent;
import com.tencent.mm.autogen.events.UpdateFailedMsgIdEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.sz;
import hd3.p;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s3.j0;

/* loaded from: classes13.dex */
public abstract class j {

    /* renamed from: a */
    public k f143614a;

    /* renamed from: b */
    public final com.tencent.mm.plugin.notification.ui.a f143615b;

    /* renamed from: c */
    public boolean f143616c;

    /* renamed from: d */
    public final Context f143617d;

    /* renamed from: e */
    public final ArrayList f143618e;

    /* renamed from: f */
    public final ArrayList f143619f;

    /* renamed from: g */
    public final ArrayList f143620g;

    /* renamed from: h */
    public final ArrayList f143621h = new ArrayList();

    /* renamed from: i */
    public e4 f143622i;

    /* renamed from: j */
    public final IListener f143623j;

    public j() {
        this.f143614a = null;
        this.f143615b = null;
        this.f143616c = false;
        this.f143617d = null;
        this.f143618e = null;
        this.f143619f = null;
        this.f143620g = null;
        this.f143622i = null;
        final b0 b0Var = b0.f50648d;
        this.f143623j = new IListener<UpdateFailedMsgIdEvent>(b0Var) { // from class: com.tencent.mm.plugin.notification.base.AbstractSendMsgFailNotification$1
            {
                this.__eventId = -1487136588;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                sz szVar = ((UpdateFailedMsgIdEvent) iEvent).f52255g;
                g73.a aVar = new g73.a(szVar.f214132a, szVar.f214134c);
                g73.a aVar2 = new g73.a(szVar.f214133b, szVar.f214135d);
                j jVar = this.f143602d;
                jVar.getClass();
                m2.j("MicroMsg.AbstractSendMsgFailNotification", "updateMsgIdInMsgList, oldMsgId:%s, newMsgId:%s", aVar.toString(), aVar2.toString());
                if (!jVar.f143614a.f143624a.contains(aVar)) {
                    return false;
                }
                k kVar = jVar.f143614a;
                int iIndexOf = kVar.f143624a.indexOf(aVar);
                if (iIndexOf == -1) {
                    return false;
                }
                kVar.f143624a.set(iIndexOf, aVar2);
                return false;
            }
        };
        this.f143614a = new k();
        com.tencent.mm.plugin.notification.ui.a aVar = new com.tencent.mm.plugin.notification.ui.a(l());
        this.f143615b = aVar;
        this.f143616c = false;
        this.f143617d = a3.f181960a;
        this.f143618e = new ArrayList();
        this.f143619f = new ArrayList();
        this.f143620g = new ArrayList();
        aVar.f143633e = new c(this);
        aVar.f143634f = new d(this);
        aVar.f143635g = new e(this);
        this.f143622i = new e4(Looper.getMainLooper(), (d4) new f(this), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() throws java.lang.Throwable {
        /*
            r9 = this;
            com.tencent.mm.plugin.notification.base.k r0 = r9.f143614a
            if (r0 == 0) goto La
            int r0 = r0.b()
            if (r0 != 0) goto Le7
        La:
            int r0 = r9.l()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = hd3.f.a()
            r0.append(r3)
            java.lang.String r3 = "/normalMsg"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            goto L42
        L28:
            r3 = 2
            if (r0 != r3) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = hd3.f.a()
            r0.append(r3)
            java.lang.String r3 = "/snsMsg"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            goto L42
        L41:
            r0 = r2
        L42:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r4 = 0
            java.lang.String r5 = "MicroMsg.FailMsgFileCache"
            if (r3 == 0) goto L51
            java.lang.String r0 = "extractFromDisk error, cannot find filename"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r2)
            goto L69
        L51:
            java.lang.String r0 = com.tencent.mm.vfs.w6.N(r0)     // Catch: java.io.IOException -> L5e
            hd3.e r3 = new hd3.e     // Catch: java.io.IOException -> L5e
            r3.<init>()     // Catch: java.io.IOException -> L5e
            r3.a(r0)     // Catch: java.io.IOException -> L5e
            goto L6a
        L5e:
            r0 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r6 = ""
            com.tencent.mm.sdk.platformtools.m2.n(r5, r0, r6, r3)
            r0.toString()
        L69:
            r3 = r2
        L6a:
            if (r3 != 0) goto L75
            java.lang.String r0 = "MicroMsg.AbstractSendMsgFailNotification"
            java.lang.String r1 = "resetNotificationAfterCrash, cacheObj is null"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
            goto Le7
        L75:
            com.tencent.mm.sdk.platformtools.e4 r0 = r9.f143622i
            if (r0 != 0) goto L89
            com.tencent.mm.sdk.platformtools.e4 r0 = new com.tencent.mm.sdk.platformtools.e4
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            com.tencent.mm.plugin.notification.base.f r5 = new com.tencent.mm.plugin.notification.base.f
            r5.<init>(r9)
            r0.<init>(r2, r5, r1)
            r9.f143622i = r0
        L89:
            int r0 = r3.f260681b
            java.util.ArrayList r1 = r3.f260682c
            boolean r2 = r1.isEmpty()
            java.util.ArrayList r5 = r9.f143619f
            java.util.ArrayList r6 = r9.f143618e
            com.tencent.mm.plugin.notification.base.k r7 = r3.f260680a
            java.util.ArrayList r3 = r3.f260683d
            if (r2 == 0) goto Lb8
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto Lb8
            if (r0 != 0) goto Lb8
            com.tencent.mm.plugin.notification.base.k r0 = r9.f143614a
            java.util.ArrayList r1 = r0.f143624a
            r1.clear()
            r0.f143625b = r4
            r9.f143614a = r7
            r6.clear()
            r5.clear()
            r9.x()
            goto Le7
        Lb8:
            int r2 = r1.size()
            int r8 = r3.size()
            int r2 = r2 + r8
            int r8 = r7.b()
            if (r2 < r8) goto Lcb
            r9.u()
            goto Le7
        Lcb:
            com.tencent.mm.plugin.notification.base.k r2 = r9.f143614a
            java.util.ArrayList r8 = r2.f143624a
            r8.clear()
            r2.f143625b = r4
            r9.f143614a = r7
            r7.f143625b = r0
            r6.clear()
            r6.addAll(r1)
            r5.clear()
            r5.addAll(r3)
            r9.z()
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.notification.base.j.a():void");
    }

    public abstract boolean b(String str, long j16);

    public String c() {
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < this.f143614a.b(); i16++) {
            sb6.append(((g73.a) this.f143614a.f143624a.get(i16)).toString() + ", ");
        }
        return sb6.toString();
    }

    public void d() throws JSONException {
        String str;
        int i16;
        String string;
        k kVar = this.f143614a;
        int i17 = kVar.f143625b;
        ArrayList arrayList = this.f143618e;
        ArrayList arrayList2 = this.f143619f;
        new ArrayList();
        new ArrayList();
        new ArrayList();
        int iL = l();
        if (iL == 1) {
            str = hd3.f.a() + "/normalMsg";
        } else if (iL == 2) {
            str = hd3.f.a() + "/snsMsg";
        } else {
            str = null;
        }
        if (x8.K0(str)) {
            m2.e("MicroMsg.FailMsgFileCache", "flushToDisk error, cannot find filename", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (int i18 = 0; i18 < kVar.b(); i18++) {
                g73.a aVar = (g73.a) kVar.f143624a.get(i18);
                jSONArray.put(aVar.f236580a + "|" + aVar.a());
            }
            kVar.b();
            jSONObject.put("msg_list", jSONArray);
            jSONObject.put("current_send_index", i17);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                g73.a aVar2 = (g73.a) it.next();
                jSONArray2.put(aVar2.f236580a + "|" + aVar2.a());
            }
            arrayList.size();
            jSONObject.put("success_msg_list", jSONArray2);
            JSONArray jSONArray3 = new JSONArray();
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                g73.a aVar3 = (g73.a) it5.next();
                jSONArray3.put(aVar3.f236580a + "|" + aVar3.a());
            }
            arrayList2.size();
            jSONObject.put("fail_msg_list", jSONArray3);
            string = jSONObject.toString();
            i16 = 0;
        } catch (JSONException e16) {
            i16 = 0;
            m2.n("MicroMsg.FailMsgFileCache", e16, "", new Object[0]);
            string = null;
        }
        if (x8.K0(string)) {
            return;
        }
        w6.T(str, string.getBytes(), i16, string.length());
    }

    public abstract ArrayList e(Object obj);

    public abstract String f(int i16);

    public abstract long g(Object obj);

    public abstract g73.a h(Object obj);

    public abstract String i(int i16, int i17, int i18);

    public abstract String j(int i16, int i17, int i18);

    public abstract String k(int i16, int i17);

    public abstract int l();

    public void m() {
        this.f143614a.b();
        if (this.f143614a.b() > 0) {
            k kVar = this.f143614a;
            kVar.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = kVar.f143624a.iterator();
            while (it.hasNext()) {
                g73.a aVar = (g73.a) it.next();
                arrayList.add(new g73.a(aVar.f236580a, aVar.a()));
            }
            n(arrayList);
        }
    }

    public abstract void n(ArrayList arrayList);

    public void o() {
    }

    public abstract void p();

    public void q(Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        g(obj);
        c();
        if (!this.f143616c) {
            ArrayList arrayList = this.f143620g;
            if (arrayList.contains(h(obj))) {
                arrayList.remove(h(obj));
                return;
            }
            ArrayList arrayListE = e(obj);
            if (arrayListE == null || arrayListE.size() <= 0) {
                m2.e("MicroMsg.AbstractSendMsgFailNotification", "showNotificationAfterSendFail, cannot get history fail msg", null);
                return;
            }
            w();
            k kVar = this.f143614a;
            kVar.getClass();
            if (!arrayListE.isEmpty()) {
                kVar.f143624a.addAll(arrayListE);
            }
            d();
            m2.j("MicroMsg.AbstractSendMsgFailNotification", "showNotificationAfterSendFail, msgList.size:%d, msgList:%s", Integer.valueOf(this.f143614a.b()), c());
            g0.INSTANCE.c(11426, Integer.valueOf(l()));
            x3.i(new g(this), 1000L);
            return;
        }
        k kVar2 = this.f143614a;
        boolean zContains = kVar2.f143624a.contains(h(obj));
        ArrayList arrayList2 = this.f143619f;
        if (zContains && !arrayList2.contains(h(obj))) {
            arrayList2.add(h(obj));
        }
        k kVar3 = this.f143614a;
        if (!kVar3.f143624a.contains(h(obj))) {
            k kVar4 = this.f143614a;
            g73.a aVarH = h(obj);
            kVar4.getClass();
            long j16 = aVarH.f236580a;
            kVar4.f143624a.size();
            kVar4.f143624a.add(aVarH);
        }
        z();
        ArrayList arrayList3 = this.f143618e;
        arrayList3.size();
        arrayList2.size();
        if (arrayList3.size() + arrayList2.size() >= this.f143614a.b()) {
            u();
            return;
        }
        g73.a aVarA = this.f143614a.a();
        if (aVarA.f236580a == -1) {
            m2.e("TAG", "resend error, next msg id is -1", null);
        } else {
            d();
            x3.i(new h(this, aVarA), 200L);
        }
    }

    public void r(Object obj) throws JSONException {
        g(obj);
        c();
        k kVar = this.f143614a;
        if (kVar.f143624a.contains(h(obj))) {
            g73.a aVarH = h(obj);
            ArrayList arrayList = this.f143620g;
            boolean zContains = arrayList.contains(aVarH);
            ArrayList arrayList2 = this.f143619f;
            if (zContains && arrayList2.contains(aVarH)) {
                m2.j("MicroMsg.AbstractSendMsgFailNotification", "receive send msg success event from a timout message, remvoe it from the fail list", null);
                arrayList.remove(aVarH);
                arrayList2.remove(aVarH);
            }
            if (!this.f143616c) {
                k kVar2 = this.f143614a;
                kVar2.f143624a.remove(h(obj));
                int iB = this.f143614a.b();
                com.tencent.mm.plugin.notification.ui.a aVar = this.f143615b;
                if (iB != 0) {
                    aVar.e(f(this.f143614a.b()));
                    return;
                }
                aVar.a();
                w();
                hd3.f.b(l());
                return;
            }
            ArrayList arrayList3 = this.f143618e;
            arrayList3.add(aVarH);
            z();
            arrayList3.size();
            arrayList2.size();
            if (arrayList3.size() + arrayList2.size() >= this.f143614a.b()) {
                u();
                return;
            }
            g73.a aVarA = this.f143614a.a();
            if (aVarA.f236580a == -1) {
                m2.e("TAG", "resend error, next msg id is -1", null);
                return;
            }
            aVarA.toString();
            d();
            x3.i(new h(this, aVarA), 200L);
        }
    }

    public final void s() {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < this.f143614a.b(); i16++) {
            g73.a aVar = (g73.a) this.f143614a.f143624a.get(i16);
            if (!b(aVar.a(), aVar.f236580a)) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f143614a.f143624a.remove((g73.a) it.next());
        }
    }

    public void t() {
        this.f143614a.b();
        this.f143616c = true;
        com.tencent.mm.plugin.notification.ui.a aVar = this.f143615b;
        aVar.getClass();
        aVar.f143630b = new j0(aVar.f143631c, po4.a.b());
        aVar.c();
        aVar.d();
        aVar.f143630b.h(2, true);
        aVar.d();
        aVar.e(k(this.f143614a.b(), 0));
        this.f143614a.f143625b = 0;
        y();
        IListener iListener = this.f143623j;
        iListener.dead();
        iListener.alive();
        x3.i(new h(this, this.f143614a.a()), 200L);
        e4 e4Var = this.f143622i;
        if (e4Var != null) {
            e4Var.c(300000L, 300000L);
        } else {
            m2.e("MicroMsg.AbstractSendMsgFailNotification", "startCheckMsgExistTimer error, timer is null", null);
        }
    }

    public final void u() throws JSONException {
        this.f143616c = false;
        this.f143614a.b();
        ArrayList arrayList = this.f143619f;
        arrayList.size();
        ArrayList arrayList2 = this.f143618e;
        arrayList2.size();
        this.f143614a.b();
        arrayList2.size();
        arrayList.size();
        s();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            g73.a aVar = (g73.a) it.next();
            if (!b(aVar.a(), aVar.f236580a)) {
                arrayList3.add(aVar);
            }
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList2.remove((g73.a) it5.next());
        }
        arrayList3.clear();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            g73.a aVar2 = (g73.a) it6.next();
            if (!b(aVar2.a(), aVar2.f236580a)) {
                arrayList3.add(aVar2);
            }
        }
        Iterator it7 = arrayList3.iterator();
        while (it7.hasNext()) {
            arrayList.remove((g73.a) it7.next());
        }
        this.f143614a.b();
        arrayList2.size();
        arrayList.size();
        if (arrayList.isEmpty()) {
            hd3.f.b(l());
        }
        g0.INSTANCE.c(11425, Integer.valueOf(l()), 0, Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()));
        com.tencent.mm.plugin.notification.ui.a aVar3 = this.f143615b;
        aVar3.f143630b.h(2, false);
        aVar3.d();
        aVar3.f143637i = f(this.f143614a.b());
        aVar3.e(i(this.f143614a.b(), arrayList2.size(), arrayList.size()));
        aVar3.f143641m = false;
        if (!arrayList.isEmpty()) {
            aVar3.f143630b = new j0(aVar3.f143631c, po4.a.b());
            aVar3.b();
            aVar3.c();
            aVar3.d();
            this.f143614a.f143625b = 0;
            if (!arrayList2.isEmpty()) {
                Iterator it8 = arrayList2.iterator();
                while (it8.hasNext()) {
                    this.f143614a.f143624a.remove((g73.a) it8.next());
                }
            }
            arrayList2.clear();
            arrayList.clear();
            d();
        }
        NotificationSendFailMsgFinishEvent notificationSendFailMsgFinishEvent = new NotificationSendFailMsgFinishEvent();
        notificationSendFailMsgFinishEvent.f51882g.f213044a = l();
        notificationSendFailMsgFinishEvent.e();
        e4 e4Var = this.f143622i;
        if (e4Var != null) {
            e4Var.d();
        } else {
            m2.e("MicroMsg.AbstractSendMsgFailNotification", "stopCheckMsgExistTimer error, timer is null", null);
        }
        y();
        this.f143623j.dead();
        o();
    }

    public abstract void v(String str, long j16);

    public final void w() {
        k kVar = this.f143614a;
        kVar.f143624a.clear();
        kVar.f143625b = 0;
        this.f143616c = false;
        this.f143618e.clear();
        this.f143619f.clear();
        y();
    }

    public final void x() {
        p.aa().getClass();
        String strF = f(this.f143614a.b());
        com.tencent.mm.plugin.notification.ui.a aVar = this.f143615b;
        aVar.f143637i = strF;
        aVar.f143630b = new j0(aVar.f143631c, po4.a.b());
        aVar.b();
        aVar.c();
        p.aa().getClass();
        boolean z16 = aVar.f143640l;
        IListener iListener = this.f143623j;
        if (!z16) {
            aVar.f143636h = f(this.f143614a.b());
            aVar.f143630b.h(2, false);
            aVar.d();
            aVar.f143641m = false;
            aVar.d();
            iListener.dead();
            iListener.alive();
            return;
        }
        if (!z16) {
            p.aa().getClass();
            return;
        }
        aVar.f143630b.h(2, false);
        aVar.d();
        aVar.f143641m = false;
        aVar.e(f(this.f143614a.b()));
        iListener.dead();
        iListener.alive();
    }

    public final void y() {
        ArrayList arrayList = this.f143621h;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e4) it.next()).d();
        }
        arrayList.clear();
        this.f143620g.clear();
    }

    public final void z() {
        String strF = f(this.f143614a.b());
        com.tencent.mm.plugin.notification.ui.a aVar = this.f143615b;
        aVar.f143637i = strF;
        ArrayList arrayList = this.f143619f;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.f143618e;
        if (zIsEmpty) {
            aVar.e(k(this.f143614a.b(), arrayList2.size() + arrayList.size()));
        } else {
            aVar.e(j(this.f143614a.b(), arrayList2.size() + arrayList.size(), arrayList.size()));
        }
    }
}
