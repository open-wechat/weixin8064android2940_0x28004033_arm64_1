package cf1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import java.util.List;
import vj.ka;
import yt.j2;
import yt.k2;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes9.dex */
public final class e0 extends bv4.w implements k2 {

    /* renamed from: d, reason: collision with root package name */
    public a0 f23321d;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void aa(cf1.e0 r7, do5.a r8, int r9) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cf1.e0.aa(cf1.e0, do5.a, int):void");
    }

    public void Ba(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e ext) {
        kotlin.jvm.internal.o.g(ext, "ext");
        if (ext.f421297c == 0) {
            m2.o("MicroMsg.BizAudioServicesImpl", "playWithCategory with fromScene 0", new Object[0]);
        }
        if (kb0Var == null && list == null && jxVar == null) {
            m2.o("MicroMsg.BizAudioServicesImpl", "playWithCategory with invalid params", new Object[0]);
        } else {
            ah0.v.V(new c0(list, kb0Var, jxVar, nb0Var, ext, this));
        }
    }

    public ka da() {
        return ka.f383150e.a(if1.h.f269747a.c().c());
    }

    public j2 fa() {
        if (this.f23321d == null) {
            this.f23321d = new a0();
        }
        a0 a0Var = this.f23321d;
        kotlin.jvm.internal.o.d(a0Var);
        return a0Var;
    }

    public boolean ga() {
        return da() == ka.f383152g || da() == ka.f383153h;
    }

    public boolean ma() {
        return da() == ka.f383154i;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        m2.j("MicroMsg.BizAudioServicesImpl", "TingServicesImpl init", null);
        synchronized (e0.class) {
            com.tencent.wechat.iam.biz.c.f202997b.a();
            m2.j("MicroMsg.BizAudioServicesImpl", "setInitialized", null);
        }
    }

    public boolean sa(String str) {
        do5.m mVarC = if1.h.f269747a.c();
        if (!ma()) {
            return false;
        }
        kb0 kb0VarR0 = ((do5.n) mVarC).r0();
        return kotlin.jvm.internal.o.b(kb0VarR0 != null ? kb0VarR0.b() : null, str);
    }

    public boolean ya(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        do5.m mVarC = if1.h.f269747a.c();
        if (!ga()) {
            return false;
        }
        kb0 kb0VarR0 = ((do5.n) mVarC).r0();
        return kotlin.jvm.internal.o.b(kb0VarR0 != null ? kb0VarR0.b() : null, id6);
    }
}
