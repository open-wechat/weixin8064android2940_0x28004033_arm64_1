package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class a extends is2.b implements es2.x {

    /* renamed from: g */
    public long f129687g;

    /* renamed from: h */
    public String f129688h;

    /* renamed from: i */
    public fs2.c f129689i;

    /* renamed from: m */
    public final List f129690m;

    /* renamed from: n */
    public HashSet f129691n;

    public a(Context context, is2.j jVar, int i16) {
        super(context, jVar, i16);
        this.f129690m = Collections.synchronizedList(new LinkedList());
        this.f129691n = new HashSet();
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        int i16 = uVar.f233128c;
        is2.j jVar = this.f272323d;
        fs2.t tVar = uVar.f233126a;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.BaseNativeFTSUIUnit", "onSearchError: type=%d | errorCode=%d | originQuery=%s", Integer.valueOf(getType()), Integer.valueOf(uVar.f233128c), tVar.f233111c);
            if (tVar.f233111c.equals(this.f129688h)) {
                jVar.a(this, tVar.f233111c, false);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.BaseNativeFTSUIUnit", "Native Search: Not Same Query", null);
                return;
            }
        }
        if (i16 != 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.BaseNativeFTSUIUnit", "search type %d | result %d", Integer.valueOf(getType()), Integer.valueOf(uVar.f233130e.size()));
        String str = this.f129688h;
        if (str == null || !str.equals(tVar.f233111c)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.BaseNativeFTSUIUnit", "Native Search: Not Same query origin:%s current:%s", tVar.f233111c, this.f129688h);
            return;
        }
        this.f129687g = System.currentTimeMillis();
        HashSet hashSet = tVar.f233118j;
        this.f129691n = hashSet;
        s(uVar, hashSet);
        jVar.a(this, tVar.f233111c, true);
    }

    @Override // is2.k
    public void a() {
        if (this.f129689i != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(this.f129689i);
            this.f129689i = null;
        }
    }

    @Override // is2.k
    public js2.g b(int i16) {
        List list = this.f129690m;
        int size = list.size();
        int i17 = 0;
        while (true) {
            js2.g gVarO = null;
            if (i17 >= size) {
                return null;
            }
            is2.i iVar = (is2.i) list.get(i17);
            if (iVar.f272329a == i16 && iVar.f272330b) {
                gVarO = m(i16, iVar);
            } else {
                int i18 = iVar.f272331c;
                if (i18 == i16 && iVar.f272332d) {
                    gVarO = n(i16, iVar);
                } else if (i16 <= i18) {
                    gVarO = o(i16, iVar);
                }
            }
            if (gVarO != null) {
                if (gVarO.f283904b == iVar.f272331c) {
                    gVarO.f283906d = false;
                }
                gVarO.f283910h = this.f272325f;
                gVarO.f283907e = iVar.f272335g;
                gVarO.f283909g = iVar.f272333e;
                return gVarO;
            }
            i17++;
        }
    }

    @Override // is2.k
    public void c() {
        this.f129688h = null;
        this.f129691n.clear();
        this.f129690m.clear();
    }

    @Override // is2.k
    public long d() {
        return this.f129687g;
    }

    @Override // is2.k
    public int e() {
        return r();
    }

    @Override // is2.k
    public void g(String str, q3 q3Var, HashSet hashSet, long j16) {
        a();
        c();
        this.f129688h = str;
        this.f129689i = q(q3Var, hashSet);
    }

    @Override // is2.k
    public LinkedList h() {
        LinkedList linkedList = new LinkedList();
        List list = this.f129690m;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            is2.i iVar = (is2.i) list.get(i16);
            int i17 = iVar.f272329a;
            if (i17 != Integer.MAX_VALUE && iVar.f272330b) {
                linkedList.add(Integer.valueOf(i17));
            }
        }
        return linkedList;
    }

    @Override // is2.k
    public List i(long j16) {
        ArrayList arrayList = new ArrayList();
        if (this.f129687g > 0) {
            int i16 = 0;
            while (true) {
                List list = this.f129690m;
                if (i16 >= list.size()) {
                    break;
                }
                is2.i iVar = (is2.i) list.get(i16);
                int size = iVar.f272334f.size() + iVar.f272338j;
                for (int i17 = 0; i17 < size; i17++) {
                    fs2.e eVarL = l(i17, j16, iVar);
                    if (eVarL != null) {
                        eVarL.f233051f = this.f129687g - j16;
                        if (iVar.f272330b) {
                            eVarL.f233047b = iVar.f272329a + i17 + 1;
                        } else {
                            eVarL.f233047b = iVar.f272329a + i17;
                        }
                        eVarL.f233049d = 1;
                        eVarL.f233046a = i17;
                        eVarL.f233057l = m2.b(((fs2.w) iVar.f272334f.get(i17)).f233142b, ((fs2.w) iVar.f272334f.get(i17)).f233143c, ((fs2.w) iVar.f272334f.get(i17)).f233159s);
                        arrayList.add(eVarL);
                    }
                }
                if (iVar.f272332d) {
                    fs2.e eVar = new fs2.e();
                    eVar.f233052g = String.valueOf(iVar.hashCode());
                    eVar.f233049d = 2;
                    eVar.f233046a = size;
                    int i18 = iVar.f272333e;
                    if (i18 == -3) {
                        eVar.f233048c = 4;
                    } else if (i18 == -4) {
                        eVar.f233048c = 3;
                    } else if (i18 == -1) {
                        eVar.f233048c = 12;
                    } else if (i18 == -2) {
                        eVar.f233048c = 11;
                    } else if (i18 == -6) {
                        eVar.f233048c = 10;
                    } else if (i18 == -13) {
                        eVar.f233048c = 19;
                    } else if (i18 == -7 || i18 == -27) {
                        eVar.f233048c = 5;
                    } else if (i18 == -24) {
                        eVar.f233048c = 33;
                    } else if (i18 == -23) {
                        eVar.f233048c = 31;
                    } else if (i18 == -28) {
                        eVar.f233048c = 36;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        eVar.f233051f = this.f129687g - j16;
                        eVar.f233047b = iVar.f272331c;
                        arrayList.add(eVar);
                    }
                }
                i16++;
            }
        }
        return arrayList;
    }

    @Override // is2.k
    public int j(int i16) {
        List list = this.f129690m;
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            is2.i iVar = (is2.i) list.get(i17);
            iVar.f272329a = i16;
            if (iVar.f272330b) {
                i16++;
            }
            i16 += iVar.f272334f.size() + iVar.f272338j;
            iVar.f272331c = i16;
            if (iVar.f272332d) {
                i16++;
            }
        }
        return i16;
    }

    public fs2.e l(int i16, long j16, is2.i iVar) {
        return null;
    }

    public rs2.g0 m(int i16, is2.i iVar) {
        return new rs2.g0(i16);
    }

    public rs2.s0 n(int i16, is2.i iVar) {
        rs2.s0 s0Var = new rs2.s0(i16);
        s0Var.f283912j = iVar.f272331c - iVar.f272329a;
        s0Var.f283917o = true;
        return s0Var;
    }

    public abstract js2.g o(int i16, is2.i iVar);

    public js2.g p(int i16, int i17, fs2.w wVar, is2.i iVar) {
        return null;
    }

    public abstract fs2.c q(q3 q3Var, HashSet hashSet);

    public int r() {
        List list = this.f129690m;
        int size = list.size();
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            Iterator it = ((is2.i) list.get(i17)).f272334f.iterator();
            while (it.hasNext()) {
                String str = ((fs2.w) it.next()).f233145e;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                switch (str) {
                    case "create_chatroom​":
                    case "no_result​":
                    case "create_talker_message​":
                        break;
                    default:
                        i16++;
                        break;
                }
            }
        }
        return i16;
    }

    public abstract void s(fs2.u uVar, HashSet hashSet);
}
