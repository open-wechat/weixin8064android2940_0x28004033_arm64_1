package f74;

import android.content.Context;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import vj.e9;
import vj.ka;
import vj.r9;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes9.dex */
public final class a extends bv4.w implements vj.o6 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f226583d;

    /* renamed from: e, reason: collision with root package name */
    public vj.n6 f226584e;

    public void Ba(String taskId, kb0 item, x74.e ext) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ext, "ext");
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(null, item.d().getListenId(), item.d(), null)) {
                n6Var.k(taskId, item, ext);
                return;
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            ((h) n6Var2).k(taskId, item, ext);
        } else {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
    }

    public void Ca(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e ext) {
        fz fzVarD;
        kotlin.jvm.internal.o.g(ext, "ext");
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(null, (kb0Var == null || (fzVarD = kb0Var.d()) == null) ? null : fzVarD.getListenId(), kb0Var != null ? kb0Var.d() : null, jxVar != null ? jxVar.c() : null)) {
                n6Var.v(kb0Var, list, jxVar, nb0Var, ext);
                return;
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            ((h) n6Var2).v(kb0Var, list, jxVar, nb0Var, ext);
        } else {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
    }

    public kb0 Fa(r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.i();
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).i();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    public int aa(r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.j();
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).j();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    public int da(r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.a();
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).a();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    public e9 fa(r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.A();
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).A();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    public ka ga(r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.c();
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).c();
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    public JSONObject ma(kb0 playingItem, float f16, r9 r9Var, String str, fz fzVar, String str2) {
        kotlin.jvm.internal.o.g(playingItem, "playingItem");
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.w(playingItem, f16);
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).w(playingItem, f16);
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        this.f226584e = new h();
        vj.n6[] n6VarArr = new vj.n6[2];
        n6VarArr[0] = new f();
        vj.n6 n6Var = this.f226584e;
        if (n6Var == null) {
            kotlin.jvm.internal.o.o("mFallbackImpl");
            throw null;
        }
        n6VarArr[1] = n6Var;
        this.f226583d = ph5.c0.d(n6VarArr);
    }

    public String sa(int i16, r9 r9Var, String str, fz fzVar, String str2) {
        ArrayList arrayList = this.f226583d;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("mImplList");
            throw null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vj.n6 n6Var = (vj.n6) it.next();
            if (n6Var.m(r9Var, str, fzVar, str2)) {
                return n6Var.f(i16);
            }
        }
        vj.n6 n6Var2 = this.f226584e;
        if (n6Var2 != null) {
            return ((h) n6Var2).f(i16);
        }
        kotlin.jvm.internal.o.o("mFallbackImpl");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ya(android.content.Context r13, boolean r14, gf5.kb0 r15, x74.e r16, gf5.jx r17, android.os.Bundle r18, gf5.vc0 r19, vj.a r20, java.lang.Boolean r21, di5.a r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.a.ya(android.content.Context, boolean, gf5.kb0, x74.e, gf5.jx, android.os.Bundle, gf5.vc0, vj.a, java.lang.Boolean, di5.a, java.lang.String):void");
    }
}
