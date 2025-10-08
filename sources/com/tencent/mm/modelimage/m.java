package com.tencent.mm.modelimage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class m implements com.tencent.mm.modelbase.u0, com.tencent.mm.modelbase.v0, d30.b0 {

    /* renamed from: f, reason: collision with root package name */
    public k f66981f = null;

    /* renamed from: g, reason: collision with root package name */
    public c1 f66982g = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f66983h = false;

    /* renamed from: d, reason: collision with root package name */
    public final List f66979d = Collections.synchronizedList(new LinkedList());

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f66980e = new HashSet();

    public m() {
        rg0.j1.n().f345592b.a(109, this);
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        k kVar;
        Iterator it;
        m mVar = this;
        if (mVar.f66982g != n1Var || (kVar = mVar.f66981f) == null || kVar.f66958f == null) {
            return;
        }
        Iterator it5 = new ArrayList(mVar.f66981f.f66958f).iterator();
        while (it5.hasNext()) {
            l lVar = (l) it5.next();
            d30.a0 a0Var = lVar.f66964a;
            if (a0Var != null) {
                k kVar2 = mVar.f66981f;
                it = it5;
                a0Var.q(kVar2.f66953a, kVar2.f66954b, kVar2.f66955c, kVar2.f66956d, kVar2.f66957e, lVar.f66965b, (int) j16, (int) j17, n1Var);
            } else {
                it = it5;
            }
            mVar = this;
            it5 = it;
        }
    }

    public final void a(k kVar) {
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "task is null", null);
            return;
        }
        List<l> list = kVar.f66958f;
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "task callback list is null", null);
            return;
        }
        for (l lVar : list) {
            d30.a0 a0Var = lVar.f66964a;
            if (a0Var != null) {
                a0Var.p(kVar.f66953a, kVar.f66954b, kVar.f66955c, kVar.f66956d, kVar.f66957e, lVar.f66965b);
            }
        }
    }

    public int b(long j16, g73.a aVar, int i16, Object obj, int i17, d30.a0 a0Var, int i18, boolean z16) {
        if (a0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "listener is null", null);
            return -1;
        }
        k kVar = new k(j16, aVar.f236580a, aVar.a(), i16);
        kVar.f66957e = i17;
        if (this.f66980e.contains(kVar)) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "[" + a0Var.hashCode() + "] add failed, task already done", null);
            return -2;
        }
        k kVar2 = this.f66981f;
        if (kVar2 != null && kVar.equals(kVar2)) {
            return this.f66981f.a(a0Var, obj) ? 0 : -3;
        }
        List list = this.f66979d;
        int iIndexOf = list.indexOf(kVar);
        if (-1 < iIndexOf && iIndexOf < list.size()) {
            return ((k) list.get(iIndexOf)).a(a0Var, obj) ? 0 : -4;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "[" + a0Var.hashCode() + "] no found task, create a new task(" + j16 + " " + aVar.f236580a + " " + aVar.a() + " " + i16 + ") mLockStart: %s callbackDuration %s", Boolean.valueOf(this.f66983h), Integer.valueOf(i18));
        kVar.a(a0Var, obj);
        if (!z16 || list.size() <= 0) {
            list.add(kVar);
        } else {
            list.add(0, kVar);
        }
        i(i18);
        return 0;
    }

    public boolean c(long j16, g73.a aVar, int i16, Object obj, int i17, d30.a0 a0Var) {
        return b(j16, aVar, i16, obj, i17, a0Var, -1, false) >= 0;
    }

    public void d(d30.a0 a0Var) {
        if (a0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "listener is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "[" + a0Var.hashCode() + "] cancel all tasks of listener", null);
        this.f66983h = true;
        if (this.f66981f != null) {
            com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "cancelAllTaskByListener CurTaskInfo %s mTodoList %s mLockStart %s", this.f66981f.f66953a + ", " + this.f66981f.f66954b + ", " + this.f66981f.f66956d, Integer.valueOf(this.f66979d.size()), Boolean.valueOf(this.f66983h));
            f(this.f66981f);
        }
        LinkedList<k> linkedList = new LinkedList();
        synchronized (this.f66979d) {
            linkedList.addAll(this.f66979d);
        }
        for (k kVar : linkedList) {
            if (kVar != null) {
                l lVar = new l(a0Var, null);
                if (kVar.f66958f.contains(lVar)) {
                    kVar.f66958f.remove(lVar);
                }
                if (kVar.f66958f.size() <= 0) {
                    f(kVar);
                }
            }
        }
        this.f66983h = false;
        i(-1);
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(a0Var.hashCode());
        objArr[1] = this.f66981f == null ? "mCurTaskInfo is null" : this.f66981f.f66953a + ", " + this.f66981f.f66954b + ", " + this.f66981f.f66956d;
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "[ %s ] cancelAllTaskByListener done mCurTaskInfo %s", objArr);
    }

    public boolean e(long j16, g73.a aVar, int i16) {
        return f(new k(j16, aVar.f236580a, aVar.a(), i16));
    }

    public final boolean f(k kVar) {
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "task is null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("cancel scene, (");
        sb6.append(kVar.f66953a);
        sb6.append(", ");
        long j16 = kVar.f66954b;
        sb6.append(j16);
        sb6.append(", ");
        int i16 = kVar.f66956d;
        sb6.append(i16);
        sb6.append(")");
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", sb6.toString(), null);
        k kVar2 = this.f66981f;
        if (kVar2 == null || !kVar2.equals(kVar)) {
            List list = this.f66979d;
            if (!list.contains(kVar)) {
                return false;
            }
            if (list.remove(kVar)) {
                a(kVar);
            }
            return true;
        }
        rg0.j1.n().f345592b.d(this.f66982g);
        this.f66982g = null;
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "cancelNetScene reset curTaskInfo (%s %s %s)", Long.valueOf(kVar.f66953a), Long.valueOf(j16), Integer.valueOf(i16));
        a(this.f66981f);
        this.f66981f = null;
        i(-1);
        return true;
    }

    public boolean g(long j16, g73.a aVar, int i16, d30.a0 a0Var) {
        k kVar;
        if (a0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "listener is null", null);
            return false;
        }
        k kVar2 = new k(j16, aVar.f236580a, aVar.a(), i16);
        k kVar3 = this.f66981f;
        if (kVar3 == null || !kVar3.equals(kVar2)) {
            List list = this.f66979d;
            int iIndexOf = list.indexOf(kVar2);
            kVar = -1 != iIndexOf ? (k) list.get(iIndexOf) : null;
        } else {
            kVar = this.f66981f;
        }
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("ModelImage.DownloadImgService", "[" + a0Var.hashCode() + "] task no found, (" + j16 + ", " + aVar + ", " + i16 + ")", null);
            return false;
        }
        l lVar = new l(a0Var, null);
        if (kVar.f66958f.contains(lVar)) {
            kVar.f66958f.remove(lVar);
        }
        if (kVar.f66958f.size() <= 0) {
            f(kVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "[" + a0Var.hashCode() + "] task has been canceled, (" + j16 + ", " + aVar + ", " + i16 + ")", null);
        return true;
    }

    public boolean h(long j16, g73.a aVar, int i16) {
        k kVar = new k(j16, aVar.f236580a, aVar.a(), i16);
        k kVar2 = this.f66981f;
        return (kVar2 != null && kVar2.equals(kVar)) || this.f66979d.indexOf(kVar) >= 0;
    }

    public final void i(int i16) {
        String str;
        synchronized (this.f66979d) {
            if (this.f66981f == null && this.f66979d.size() > 0 && true != this.f66983h) {
                k kVar = (k) this.f66979d.remove(0);
                this.f66981f = kVar;
                if (kVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("ModelImage.DownloadImgService", "null == mCurTaskInfo", null);
                    return;
                }
                k kVar2 = this.f66981f;
                this.f66982g = new c1(kVar2.f66953a, kVar2.f66954b, kVar2.f66955c, kVar2.f66956d, this, i16);
                int i17 = this.f66981f.f66957e;
                com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "do scene, (" + this.f66981f.f66953a + ", " + this.f66981f.f66954b + ", " + this.f66981f.f66956d + ")", null);
                rg0.j1.n().f345592b.g(this.f66982g);
                return;
            }
            Object[] objArr = new Object[3];
            if (this.f66981f == null) {
                str = "mCurTaskInfo is null";
            } else {
                str = this.f66981f.f66953a + ", " + this.f66981f.f66954b + ", " + this.f66981f.f66956d;
            }
            objArr[0] = str;
            objArr[1] = Integer.valueOf(this.f66979d.size());
            objArr[2] = Boolean.valueOf(this.f66983h);
            com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "mCurTaskInfo %s mTodoList %s mLockStart %s", objArr);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        k kVar;
        Iterator it;
        HashSet hashSet;
        if (this.f66982g != n1Var || (kVar = this.f66981f) == null || kVar.f66958f == null) {
            return;
        }
        HashSet hashSet2 = this.f66980e;
        hashSet2.add(new k(kVar.f66953a, kVar.f66954b, kVar.f66955c, kVar.f66956d));
        Object obj = null;
        com.tencent.mm.sdk.platformtools.m2.j("ModelImage.DownloadImgService", "scene end, (" + this.f66981f.f66953a + ", " + this.f66981f.f66954b + ", " + this.f66981f.f66956d + ")", null);
        Iterator it5 = new ArrayList(this.f66981f.f66958f).iterator();
        while (it5.hasNext()) {
            l lVar = (l) it5.next();
            d30.a0 a0Var = lVar.f66964a;
            if (a0Var != null) {
                k kVar2 = this.f66981f;
                it = it5;
                hashSet = hashSet2;
                a0Var.f(kVar2.f66953a, kVar2.f66954b, kVar2.f66955c, kVar2.f66956d, kVar2.f66957e, lVar.f66965b, i16, i17, str, n1Var);
            } else {
                it = it5;
                hashSet = hashSet2;
            }
            hashSet2 = hashSet;
            it5 = it;
            obj = null;
        }
        hashSet2.remove(this.f66981f);
        this.f66981f = null;
        this.f66982g = null;
        i(-1);
    }
}
