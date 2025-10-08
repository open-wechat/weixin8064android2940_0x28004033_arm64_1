package w14;

import android.os.Message;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.sdk.platformtools.q3;
import dv0.e2;
import java.util.LinkedList;
import rg0.j1;
import tq4.ci;
import v14.w;
import wq4.b20;
import wq4.j26;
import wq4.k26;

/* loaded from: classes4.dex */
public final class k extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f388444a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f388445b;

    public k(l lVar, m mVar) {
        this.f388444a = lVar;
        this.f388445b = mVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (j1.b().m()) {
            l lVar = this.f388444a;
            LinkedList linkedList = lVar.f388446a;
            m mVar = this.f388445b;
            if (linkedList != null) {
                kotlin.jvm.internal.o.d(linkedList);
                if (!linkedList.isEmpty()) {
                    LinkedList linkedList2 = lVar.f388446a;
                    kotlin.jvm.internal.o.d(linkedList2);
                    b20 b20Var = (b20) linkedList2.getFirst();
                    LinkedList linkedList3 = m.f388448h;
                    int i16 = b20Var.f395256d;
                    LinkedList linkedList4 = lVar.f388446a;
                    kotlin.jvm.internal.o.d(linkedList4);
                    linkedList4.removeFirst();
                    int i17 = b20Var.f395256d;
                    if (i17 == 1) {
                        w.f377876t.l().post(new f(mVar, b20Var, this));
                        return;
                    }
                    if (i17 == 2) {
                        w.f377876t.l().post(new g(mVar, b20Var, this));
                        return;
                    }
                    if (i17 == 3) {
                        w.f377876t.l().post(new h(mVar, b20Var, this));
                        return;
                    }
                    if (i17 == 4) {
                        w.f377876t.l().post(new j(mVar, b20Var, this));
                        return;
                    } else if (i17 != 7) {
                        sendEmptyMessage(0);
                        return;
                    } else {
                        w.f377876t.l().post(new i(mVar, b20Var, this));
                        return;
                    }
                }
            }
            com.tencent.mm.modelbase.o oVar = mVar.f388449d;
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncResponse");
            k26 k26Var = (k26) fVar;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.StorySyncRequest");
            j26 j26Var = (j26) fVar2;
            byte[] bArrC = ci.c(j26Var.f402061e.f405660f.g(), k26Var.f402840f.f405660f.g());
            if (bArrC != null && bArrC.length > 0) {
                e2.f216291a.d(bArrC, true);
            }
            j26Var.f402061e.d(bArrC);
            if ((j26Var.f402060d & k26Var.f402839e) == 0) {
                u0 u0Var = mVar.f388452g;
                if (u0Var != null) {
                    u0Var.onSceneEnd(0, 0, "", mVar);
                    return;
                } else {
                    kotlin.jvm.internal.o.o("callback");
                    throw null;
                }
            }
            s sVarDispatcher = mVar.dispatcher();
            kotlin.jvm.internal.o.f(sVarDispatcher, "dispatcher(...)");
            u0 u0Var2 = mVar.f388452g;
            if (u0Var2 != null) {
                mVar.doScene(sVarDispatcher, u0Var2);
            } else {
                kotlin.jvm.internal.o.o("callback");
                throw null;
            }
        }
    }
}
