package fo1;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.choosemsgfile.logic.ui.w;
import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a */
    public final w f232273a;

    /* renamed from: b */
    public final i8 f232274b;

    /* renamed from: c */
    public long f232275c;

    /* renamed from: d */
    public long f232276d;

    /* renamed from: e */
    public int f232277e = 0;

    public a(w wVar) {
        this.f232273a = wVar;
    }

    public go1.b a() {
        return ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) this.f232273a).f90142d.X5();
    }

    public Context b() {
        return ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) this.f232273a).f90142d.getContext();
    }

    public String c() {
        return "";
    }

    public String d() {
        return "";
    }

    public long e() {
        return 0L;
    }

    public boolean equals(Object obj) {
        i8 i8Var = this.f232274b;
        return (i8Var == null || !(obj instanceof i8) || obj == null) ? super.equals(obj) : i8Var.getMsgId() == ((i8) obj).getMsgId();
    }

    public long f() {
        return this.f232274b.getMsgId();
    }

    public long g() {
        return this.f232274b.getCreateTime();
    }

    public abstract int h();

    /* JADX WARN: Removed duplicated region for block: B:30:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i() {
        /*
            r6 = this;
            com.tencent.mm.plugin.choosemsgfile.logic.ui.w r0 = r6.f232273a
            com.tencent.mm.plugin.choosemsgfile.logic.ui.a r0 = (com.tencent.mm.plugin.choosemsgfile.logic.ui.a) r0
            com.tencent.mm.plugin.choosemsgfile.ui.f0 r1 = r0.f90142d
            go1.b r1 = r1.X5()
            java.util.Map r2 = r1.f254801b
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L19
            java.lang.String r1 = "MicroMsg.ChooseMsgFileHelper"
            java.lang.String r2 = "isInvalid() msgIdToMsgFile is null, return"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.e(r1, r2, r5)
            goto L25
        L19:
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            int r2 = r2.size()
            int r1 = r1.f254800a
            if (r2 < r1) goto L25
            r1 = r3
            goto L26
        L25:
            r1 = r4
        L26:
            if (r1 == 0) goto L48
            com.tencent.mm.plugin.choosemsgfile.ui.f0 r0 = r0.f90142d
            go1.b r0 = r0.X5()
            com.tencent.mm.storage.i8 r1 = r6.f232274b
            long r1 = r1.getMsgId()
            java.util.Map r0 = r0.f254801b
            if (r0 != 0) goto L3a
            r0 = r4
            goto L44
        L3a:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            boolean r0 = r0.containsKey(r1)
        L44:
            if (r0 == 0) goto L47
            goto L48
        L47:
            r3 = r4
        L48:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fo1.a.i():boolean");
    }

    public abstract void j(h3 h3Var, int i16, a aVar);

    public void k(View view, a aVar) {
    }

    public void l(h3 h3Var) {
    }

    public String toString() {
        return "MsgItem{msgInfo=" + this.f232274b.getMsgId() + '}';
    }

    public a(w wVar, i8 i8Var) {
        this.f232273a = wVar;
        this.f232274b = i8Var;
    }
}
