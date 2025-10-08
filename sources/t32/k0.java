package t32;

import android.widget.AdapterView;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.plugin.finder.storage.rc0;
import dz0.w6;
import nt0.g9;

/* loaded from: classes9.dex */
public final class k0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f360450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f360451b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdapterView.AdapterContextMenuInfo f360452c;

    public k0(t tVar, l0 l0Var, AdapterView.AdapterContextMenuInfo adapterContextMenuInfo) {
        this.f360450a = tVar;
        this.f360451b = l0Var;
        this.f360452c = adapterContextMenuInfo;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            a30 a30VarJc = ((w6) bv4.n0.c(w6.class)).Jc();
            t tVar = this.f360450a;
            boolean zDeleteNotify = a30VarJc.deleteNotify(tVar.systemRowid, false);
            if (zDeleteNotify) {
                rc0 rc0VarPe = ((w6) bv4.n0.c(w6.class)).pe();
                String field_sessionId = tVar.field_sessionId;
                kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
                rc0VarPe.x0(field_sessionId, false);
                ((w6) bv4.n0.c(w6.class)).Jc().doNotify(tVar.field_sessionId, 6, tVar);
                di5.a aVar = this.f360451b.f360455d;
                if (aVar != null) {
                }
            }
            g9.h(tVar.field_sessionId, new j0(zDeleteNotify, this.f360452c));
        }
        return oh5.f0.f319900a;
    }
}
