package pg1;

import aw0.u2;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.pluginsdk.model.app.g0;
import com.tencent.mm.pluginsdk.model.app.z;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.i9;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.r2;
import nt0.n7;
import s53.e0;
import s53.j0;
import xu4.a0;

/* loaded from: classes7.dex */
public class n {

    /* renamed from: a */
    public r2 f327008a;

    /* renamed from: b */
    public h7 f327009b;

    /* renamed from: c */
    public e0 f327010c;

    /* renamed from: d */
    public o7 f327011d;

    /* renamed from: e */
    public o0 f327012e;

    /* renamed from: f */
    public uu4.l f327013f;

    /* renamed from: g */
    public j0 f327014g;

    /* renamed from: h */
    public u2 f327015h;

    /* renamed from: i */
    public n7 f327016i;

    /* renamed from: j */
    public g0 f327017j;

    /* renamed from: k */
    public z f327018k;

    /* renamed from: l */
    public com.tencent.mm.pluginsdk.model.app.e f327019l;

    /* renamed from: m */
    public i9 f327020m;

    /* renamed from: p */
    public String f327023p;

    /* renamed from: n */
    public a0 f327021n = null;

    /* renamed from: o */
    public int f327022o = 0;

    /* renamed from: q */
    public Boolean f327024q = null;

    public void a() {
        Boolean bool = this.f327024q;
        a0 a0Var = this.f327021n;
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BakOldTempStorage", "closeDB isTempDb:%s datadb:%s memdb:%s %s", bool, a0Var, null, new c4());
        Boolean bool2 = this.f327024q;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f327024q = null;
            return;
        }
        a0 a0Var2 = this.f327021n;
        if (a0Var2 != null) {
            m2.j("MicroMsg.BakOldTempStorage", "closeDB true DB[%s]!!! ", a0Var2);
            this.f327021n.o();
            this.f327021n = null;
        }
        this.f327024q = null;
    }

    public String b() {
        if (this.f327022o == 0) {
            throw new nt0.c();
        }
        return this.f327023p + "emoji/";
    }

    public com.tencent.mm.pluginsdk.model.app.e c() {
        if (this.f327022o != 0) {
            return this.f327019l;
        }
        throw new nt0.c();
    }

    public o7 d() {
        if (this.f327022o != 0) {
            return this.f327011d;
        }
        throw new nt0.c();
    }

    public uu4.l e() {
        if (this.f327022o != 0) {
            return this.f327013f;
        }
        throw new nt0.c();
    }

    public o0 f() {
        if (this.f327022o != 0) {
            return this.f327012e;
        }
        throw new nt0.c();
    }

    public e0 g() {
        if (this.f327022o != 0) {
            return this.f327010c;
        }
        throw new nt0.c();
    }
}
