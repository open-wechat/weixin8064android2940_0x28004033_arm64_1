package vz4;

import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes7.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f387633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f387634e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ju0.h f387635f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f387636g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rn0.q f387637h;

    public d0(i8 i8Var, com.tencent.mm.pluginsdk.model.app.d dVar, ju0.h hVar, kotlin.jvm.internal.f0 f0Var, rn0.q qVar) {
        this.f387633d = i8Var;
        this.f387634e = dVar;
        this.f387635f = hVar;
        this.f387636g = f0Var;
        this.f387637h = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("progressPB(msgId:");
        i8 i8Var = this.f387633d;
        sb6.append(i8Var.getMsgId());
        sb6.append(") click, status:");
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f387634e;
        sb6.append(dVar.field_status);
        sb6.append(", progressPB:");
        ju0.h hVar = this.f387635f;
        sb6.append(hVar.f284190n);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFileMvvm", sb6.toString(), null);
        if (!hVar.f284190n) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iFa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Fa(i8Var, dVar);
        kotlin.jvm.internal.f0 f0Var = this.f387636g;
        f0Var.f292775d = iFa;
        int i16 = f0Var.f292775d;
        rn0.q qVar = this.f387637h;
        if (i16 == 3) {
            i8 i8VarN = sn0.g0.U0.n(i8Var.V0(), i8Var.getMsgId());
            bv4.m mVarC = bv4.n0.c(hs.y.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            hs.y.sf((hs.y) mVarC, this.f387633d, null, 0, false, 8, null);
            ((k8) n8.b().v()).sb(i8Var.getMsgId(), i8VarN);
            f0.a(i8Var, qVar.f347459o);
        } else if (i16 != 4) {
            if (dVar.field_status == 102) {
                f0.a(i8Var, qVar.f347459o);
            } else {
                f0.b(i8Var, qVar);
                int i17 = qVar.f347435i;
                if (6 == i17 || 74 == i17) {
                    long jP0 = i8Var.P0();
                    tn0.b bVar = (tn0.b) qVar.x(tn0.b.class);
                    if (bVar != null) {
                        long j16 = bVar.f365970b;
                        if (j16 != 0) {
                            jP0 = j16;
                        }
                    }
                    ph3.a.f327337a.a(i8Var, qVar, 15, jP0);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgFileMvvmKt$createFileViewModel$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
