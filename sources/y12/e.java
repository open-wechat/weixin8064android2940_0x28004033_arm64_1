package y12;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;
import oh5.g;
import oh5.h;
import wq4.b51;
import wq4.ur2;
import wq4.vr2;

/* loaded from: classes2.dex */
public class e extends rp2.a {

    /* renamed from: h, reason: collision with root package name */
    public static final g f428737h;

    /* renamed from: g, reason: collision with root package name */
    public final String f428738g;

    static {
        new d(null);
        f428737h = h.a(c.f428736d);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(di5.a initTask, q2 q2Var, y yVar, f fVar, int i16, i iVar) {
        q2Var = (i16 & 2) != 0 ? null : q2Var;
        yVar = (i16 & 4) != 0 ? null : yVar;
        o.g(initTask, "initTask");
        super(initTask, q2Var, yVar);
        this.f428738g = "FinderGetTopicInfoFutureTask";
    }

    @Override // iq1.l
    public jq1.d a() {
        return new b((String) c());
    }

    @Override // iq1.l
    public String f() {
        return this.f428738g;
    }

    @Override // iq1.l
    public void g(Object obj) {
        vr2 vr2Var;
        ur2 ur2Var;
        LinkedList list;
        com.tencent.mm.modelbase.f cgiBack = (com.tencent.mm.modelbase.f) obj;
        o.g(cgiBack, "cgiBack");
        m2.j(this.f428738g, "[onPreloadEnd] topicType:null errType:" + cgiBack.f66520a + " errCode:" + cgiBack.f66521b + " errMsg:" + cgiBack.f66522c, null);
        if (cgiBack.f66520a != 0 || cgiBack.f66521b != 0 || (vr2Var = (vr2) ((b51) cgiBack.f66523d).getCustom(1)) == null || (ur2Var = (ur2) vr2Var.getCustom(20)) == null || (list = ur2Var.getList(0)) == null) {
            return;
        }
    }
}
