package xd2;

import android.content.Intent;
import android.os.Bundle;
import b32.i1;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import pp2.f5;
import qb2.k4;
import s00.x0;
import wq4.a04;
import wq4.c22;
import wq4.cj1;
import wq4.ct0;
import wq4.o15;
import wq4.rw1;
import wq4.x61;
import wq4.xz3;
import wq4.y71;
import zd2.v0;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: n */
    public static final HashMap f422703n = new HashMap();

    /* renamed from: o */
    public static int f422704o = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: b */
    public int f422706b;

    /* renamed from: c */
    public q f422707c;

    /* renamed from: f */
    public k4 f422710f;

    /* renamed from: g */
    public int f422711g;

    /* renamed from: j */
    public rw1 f422714j;

    /* renamed from: k */
    public Bundle f422715k;

    /* renamed from: m */
    public o15 f422717m;

    /* renamed from: a */
    public final String f422705a = "FinderLiveDataModel@" + hashCode();

    /* renamed from: d */
    public final ArrayList f422708d = new ArrayList();

    /* renamed from: e */
    public ArrayList f422709e = new ArrayList();

    /* renamed from: h */
    public HashMap f422712h = new HashMap();

    /* renamed from: i */
    public ArrayList f422713i = new ArrayList();

    /* renamed from: l */
    public String f422716l = "";

    public final int a(List list, s sVar) {
        String str;
        List listG = g(this.f422709e, list == null ? new ArrayList() : list);
        ArrayList arrayList = new ArrayList();
        for (m mVar : this.f422709e) {
            if (mVar.f422698o && !mVar.f422697n) {
                arrayList.add(mVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str = this.f422705a;
            if (!zHasNext) {
                break;
            }
            m mVar2 = (m) it.next();
            int iIndexOf = this.f422709e.indexOf(mVar2);
            if (iIndexOf > -1) {
                this.f422709e.remove(mVar2);
                m2.j(str, "removeNotExposedBackUpLive removeDataIndex=" + iIndexOf + " name=" + mVar2.f422690d.K, null);
                if (sVar != null) {
                    sVar.e(iIndexOf, 1);
                }
            }
        }
        this.f422709e.addAll(listG);
        StringBuilder sb6 = new StringBuilder("#appendLiveData remoteSize=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(", after filter size ");
        LinkedList linkedList = (LinkedList) listG;
        sb6.append(linkedList.size());
        sb6.append(", now liveDataList.size=");
        sb6.append(this.f422709e.size());
        m2.j(str, sb6.toString(), null);
        return linkedList.size();
    }

    public final Intent b(Intent intent) {
        if (intent == null) {
            intent = new Intent();
        }
        m mVarC = c();
        if (mVarC != null) {
            intent.putExtra("key_enter_live_param_share_username", mVarC.f422690d.G);
            intent.putExtra("key_enter_live_param_from_share_scene_new", mVarC.f422690d.I);
            intent.putExtra("KEY_ENTER_LIVE_PARAM_TO_USERNAME", mVarC.f422690d.f64538J);
        }
        return intent;
    }

    public final m c() {
        int size = this.f422709e.size();
        int iD = d();
        boolean z16 = false;
        if (iD >= 0 && iD < size) {
            z16 = true;
        }
        if (z16) {
            return (m) n0.Y(this.f422709e, d());
        }
        return null;
    }

    public final int d() {
        m2.j(this.f422705a, "get curPos:" + this.f422706b, null);
        return this.f422706b;
    }

    public final Bundle e() {
        return this.f422715k;
    }

    public final a04 f() {
        k4 k4Var = this.f422710f;
        if (k4Var != null) {
            return k4Var.f334560z;
        }
        return null;
    }

    public final List g(List list, List list2) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            Iterator it5 = list.iterator();
            int i16 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((m) it5.next()).d(mVar) == 0) {
                    break;
                }
                i16++;
            }
            Iterator it6 = linkedList.iterator();
            int i17 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    i17 = -1;
                    break;
                }
                if (((m) it6.next()).d(mVar) == 0) {
                    break;
                }
                i17++;
            }
            if (i16 == -1 && i17 == -1) {
                linkedList.add(mVar);
            }
        }
        return linkedList;
    }

    public final void h(k4 finderLiveConfig) {
        LinkedList linkedList;
        tb2.e eVar;
        LinkedList<cj1> list;
        kotlin.jvm.internal.o.g(finderLiveConfig, "finderLiveConfig");
        this.f422710f = finderLiveConfig;
        this.f422711g = finderLiveConfig.f334552r;
        this.f422712h = finderLiveConfig.f334554t;
        this.f422713i = finderLiveConfig.f334553s;
        this.f422715k = finderLiveConfig.f334556v;
        i(finderLiveConfig.f334541g);
        int i16 = finderLiveConfig.f334542h;
        int i17 = finderLiveConfig.f334543i;
        int i18 = finderLiveConfig.f334546l;
        y71 y71Var = finderLiveConfig.f334548n;
        FinderObject finderObject = finderLiveConfig.f334550p;
        ct0 ct0Var = finderLiveConfig.f334551q;
        int i19 = finderLiveConfig.f334552r;
        String str = finderLiveConfig.f334549o;
        c22 c22Var = finderLiveConfig.f334555u;
        a04 a04Var = finderLiveConfig.f334560z;
        String string = a04Var != null ? a04Var.getString(32) : null;
        oh5.l lVarC3 = ((to2.c0) ((i1) d05.u.f207372a.e(f5.class).c(i1.class))).C3();
        q qVar = new q(null, 0L, null, null, null, 0, null, 0, 0.0f, 0.0f, 0, 0, null, null, 0, null, 0, null, false, null, 1048575, null);
        qVar.f422753i = ((Number) lVarC3.f319907d).floatValue();
        qVar.f422754j = ((Number) lVarC3.f319908e).floatValue();
        qVar.f422752h = 7;
        qVar.f422755k = i17;
        qVar.f422750f = i16;
        qVar.f422756l = i18;
        qVar.f422748d = y71Var;
        qVar.f422757m = str;
        qVar.f422749e = finderObject;
        qVar.f422758n = ct0Var;
        qVar.f422759o = i19;
        qVar.f422762r = c22Var;
        qVar.f422764t = string;
        this.f422707c = qVar;
        ArrayList arrayList = finderLiveConfig.f334544j;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new m((LiveConfig) it.next()));
        }
        this.f422709e = new ArrayList(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        a04 a04Var2 = finderLiveConfig.f334560z;
        String str2 = this.f422705a;
        if (a04Var2 != null && (list = a04Var2.getList(31)) != null) {
            for (cj1 cj1Var : list) {
                x0 x0Var = (x0) bv4.n0.c(x0.class);
                kotlin.jvm.internal.o.d(cj1Var);
                m mVar = new m(((v4) x0Var).zf(cj1Var));
                mVar.f422698o = true;
                m2.j(str2, "parseLiveConfigList name=" + cj1Var.getString(3), null);
                arrayList3.add(mVar);
            }
        }
        if (this.f422709e.size() > 0 && finderLiveConfig.f334548n != null) {
            x61 x61Var = new x61();
            y71 y71Var2 = finderLiveConfig.f334548n;
            x61Var.set(0, Long.valueOf(y71Var2 != null ? y71Var2.getLong(0) : 0L));
            y71 y71Var3 = finderLiveConfig.f334548n;
            x61Var.set(1, y71Var3 != null ? y71Var3.getByteString(2) : null);
            ((m) this.f422709e.get(0)).f422694h = x61Var;
            ((v0) ((m) this.f422709e.get(0)).f422691e.a(v0.class)).Y4 = x61Var;
            ((v0) ((m) this.f422709e.get(0)).f422691e.a(v0.class)).f444188n4 = ((m) this.f422709e.get(0)).f422690d.F;
        }
        if (!arrayList3.isEmpty()) {
            this.f422709e.addAll(arrayList3);
        }
        m mVarC = c();
        v0 v0Var = (mVarC == null || (eVar = mVarC.f422691e) == null) ? null : (v0) eVar.a(v0.class);
        if (v0Var != null) {
            a04 a04Var3 = finderLiveConfig.f334560z;
            if (a04Var3 != null) {
                LinkedList<xz3> list2 = a04Var3.getList(20);
                if (list2 != null) {
                    linkedList = null;
                    for (xz3 xz3Var : list2) {
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        kotlin.jvm.internal.o.d(xz3Var);
                        xz3 xz3Var2 = new xz3();
                        xz3Var2.set(0, xz3Var.getString(0));
                        xz3Var2.set(1, Long.valueOf(xz3Var.getLong(1)));
                        linkedList.add(xz3Var2);
                    }
                } else {
                    linkedList = null;
                }
                a04Var3.set(20, null);
            } else {
                linkedList = null;
            }
            v0Var.f444160h6 = linkedList;
        }
        StringBuilder sb6 = new StringBuilder("parseLiveConfigList liveDataListSize=");
        sb6.append(this.f422709e.size());
        sb6.append(" backupLiveDataListSize=");
        sb6.append(arrayList3.size());
        sb6.append(' ');
        a04 a04VarF = f();
        sb6.append(a04VarF != null ? Integer.valueOf(a04VarF.hashCode()) : null);
        m2.j(str2, sb6.toString(), null);
    }

    public final void i(int i16) {
        this.f422706b = i16;
        m2.j(this.f422705a, "set curPos :" + this.f422706b, null);
    }

    public final String j(List list) {
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append("******" + i16 + ':');
            sb6.append(((m) obj).c());
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("FinderLiveDataModel(" + hashCode() + "):");
        sb6.append("init pos:" + d() + ';');
        StringBuilder sb7 = new StringBuilder("loaderParams:tab:");
        q qVar = this.f422707c;
        sb7.append(qVar != null ? Integer.valueOf(qVar.f422750f) : null);
        sb7.append(",objectId:");
        q qVar2 = this.f422707c;
        sb7.append(qVar2 != null ? Long.valueOf(qVar2.f422746b) : null);
        sb7.append(",lastBuf is null:");
        q qVar3 = this.f422707c;
        sb7.append((qVar3 != null ? qVar3.f422745a : null) == null);
        sb7.append(",columnVMKey:");
        q qVar4 = this.f422707c;
        sb7.append(qVar4 != null ? qVar4.f422764t : null);
        sb7.append(';');
        sb6.append(sb7.toString());
        int size = this.f422709e.size();
        if (size <= 0) {
            sb6.append("live data is empty");
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append("live_" + i16 + ':' + this.f422709e.get(i16));
        }
        String string2 = sb6.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }
}
