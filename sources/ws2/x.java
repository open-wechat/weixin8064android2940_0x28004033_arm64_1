package ws2;

import android.content.Context;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import nt0.kc;
import rg0.j1;
import rs2.b1;
import wq4.gk0;
import wq4.x46;

/* loaded from: classes9.dex */
public final class x extends is2.b {

    /* renamed from: g */
    public HashSet f416920g;

    /* renamed from: h */
    public q2 f416921h;

    /* renamed from: i */
    public String f416922i;

    /* renamed from: m */
    public long f416923m;

    /* renamed from: n */
    public boolean f416924n;

    /* renamed from: o */
    public long f416925o;

    /* renamed from: p */
    public LinkedList f416926p;

    /* renamed from: q */
    public final AtomicBoolean f416927q;

    /* renamed from: r */
    public String f416928r;

    /* renamed from: s */
    public int f416929s;

    /* renamed from: t */
    public int f416930t;

    /* renamed from: u */
    public b1 f416931u;

    /* renamed from: v */
    public di5.l f416932v;

    /* JADX WARN: Multi-variable type inference failed */
    public x(Context context, is2.j jVar, int i16) {
        ft4.f stateCenter;
        super(context, jVar, i16);
        this.f416920g = new HashSet();
        this.f416924n = true;
        this.f416927q = new AtomicBoolean(false);
        this.f416928r = "";
        this.f416929s = 3;
        if ((context instanceof BaseMvvmActivity) && (stateCenter = ((BaseMvvmActivity) context).getStateCenter()) != null) {
            stateCenter.l3((androidx.lifecycle.y) context, new u(this, context, jVar));
        }
        this.f416930t = Integer.MAX_VALUE;
    }

    @Override // is2.k
    public void a() {
        q2 q2Var = this.f416921h;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }

    @Override // is2.k
    public js2.g b(int i16) {
        if (i16 != this.f416930t) {
            return null;
        }
        b1 b1Var = new b1(18, i16);
        String str = this.f416922i;
        if (str == null) {
            str = "";
        }
        int i17 = 0;
        b1Var.f283907e = fs2.q.b(str, false);
        this.f416931u = b1Var;
        LinkedList linkedList = this.f416926p;
        if (linkedList != null) {
            String sugTitle = this.f416928r;
            int i18 = this.f416929s;
            kotlin.jvm.internal.o.g(sugTitle, "sugTitle");
            b1Var.f348981s = sugTitle;
            b1Var.f348980r = i18;
            LinkedList linkedList2 = b1Var.f348979q;
            linkedList2.clear();
            for (Object obj : linkedList) {
                int i19 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                gk0 gk0Var = new gk0();
                gk0Var.f399999f = es2.p.f223688d;
                gk0Var.f399998e = i17;
                gk0Var.f399997d = (x46) obj;
                linkedList2.add(gk0Var);
                i17 = i19;
            }
        }
        di5.l lVar = this.f416932v;
        if (lVar != null) {
            lVar.invoke(b1Var);
        }
        return b1Var;
    }

    @Override // is2.k
    public void c() {
        this.f416930t = Integer.MAX_VALUE;
        this.f416920g.clear();
        this.f416920g = new HashSet();
        this.f416924n = true;
        this.f416922i = null;
        this.f416923m = 0L;
        this.f416925o = 0L;
        this.f416931u = null;
        this.f416932v = null;
    }

    @Override // is2.k
    public long d() {
        return this.f416925o;
    }

    @Override // is2.k
    public int e() {
        int size;
        b1 b1Var = this.f416931u;
        if (b1Var != null) {
            size = b1Var.f348979q.size();
            if (size > 3) {
                size = 3;
            }
        } else {
            size = 0;
        }
        if (size == 0) {
            LinkedList linkedList = this.f416926p;
            if (!(linkedList == null || linkedList.isEmpty())) {
                LinkedList linkedList2 = this.f416926p;
                if (linkedList2 != null) {
                    return linkedList2.size();
                }
                return 0;
            }
        }
        return size;
    }

    @Override // is2.k
    public void g(String str, q3 q3Var, HashSet hashSet, long j16) {
        a();
        this.f416922i = str;
        this.f416923m = j16;
        if (hashSet != null) {
            this.f416920g.addAll(hashSet);
        }
        this.f416927q.set(false);
        this.f416926p = null;
        this.f416928r = "";
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        this.f416921h = lifecycleScope != null ? us4.i.d(lifecycleScope, null, new w(this, j16, str, null), 1, null) : null;
    }

    @Override // is2.k
    public int getType() {
        return 256;
    }

    @Override // is2.k
    public LinkedList h() {
        return new LinkedList();
    }

    @Override // is2.k
    public List i(long j16) {
        ArrayList arrayList = new ArrayList();
        fs2.e eVar = new fs2.e();
        long jC = kc.c();
        eVar.f233052g = "SOSItemRelevant:" + this.f416922i;
        eVar.f233047b = this.f416930t;
        eVar.f233046a = 0;
        eVar.f233048c = 0;
        long j17 = jC - j16;
        eVar.f233051f = j17;
        eVar.f233050e = j17;
        eVar.f233056k = jC;
        eVar.f233049d = 1;
        arrayList.add(eVar);
        return arrayList;
    }

    @Override // is2.k
    public int j(int i16) {
        if (this.f416924n) {
            this.f416930t = Integer.MAX_VALUE;
            return i16;
        }
        this.f416930t = i16;
        return i16 + 1;
    }
}
