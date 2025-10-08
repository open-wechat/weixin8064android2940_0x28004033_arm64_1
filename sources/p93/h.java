package p93;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.i1;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.Iterator;
import r93.e0;
import wq4.dg4;
import wq4.gx6;

/* loaded from: classes9.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f325851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m93.a f325852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f325853f;

    public h(i iVar, m93.a aVar, s0 s0Var) {
        this.f325851d = iVar;
        this.f325852e = aVar;
        this.f325853f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MultiTaskInfo multiTaskInfo;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/multitask/ui/minusscreen/view/MinusScreenRoundCornerConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n93.a aVar = this.f325851d.f325855f;
        if (aVar != null) {
            r93.v vVar = (r93.v) aVar;
            s0 holder = this.f325853f;
            kotlin.jvm.internal.o.g(holder, "holder");
            m93.a aVar2 = this.f325852e;
            if (aVar2 != null && (multiTaskInfo = aVar2.f303648d) != null) {
                bv4.m mVarC = n0.c(i1.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                j0.Bd((j0) mVarC, multiTaskInfo.field_id, multiTaskInfo.field_type, false, 4, null);
                z80.e eVar = (z80.e) n0.c(z80.e.class);
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                dg4 dg4Var = (dg4) ((y80.e) eVar).aa(context, 5);
                e0 e0Var = vVar.f343636a;
                if (dg4Var != null) {
                    long jO3 = e0Var.O3(multiTaskInfo.field_id, multiTaskInfo.field_type);
                    String string2 = dg4Var.getString(4);
                    int i16 = multiTaskInfo.field_type;
                    if (i16 == 2 || i16 == 26) {
                        gx6 gx6Var = new gx6();
                        try {
                            gx6Var.parseFrom(multiTaskInfo.field_data);
                        } catch (Exception unused) {
                        }
                        string = gx6Var.getString(1);
                    } else {
                        string = string2;
                    }
                    f93.d.f227531a.c(aVar2.f303648d, jO3, 3L, string, dg4Var);
                }
                if (((i1) n0.c(i1.class)).ga()) {
                    Activity context2 = e0Var.getContext();
                    int i17 = c4.f198366n;
                    b4 b4Var = new b4(context2);
                    b4Var.d(R.string.o0_);
                    b4Var.c();
                }
            }
            if (holder.getAdapterPosition() <= 1 && ((i1) n0.c(i1.class)).ga()) {
                bv4.m mVarC2 = n0.c(i1.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                j0.ce((j0) mVarC2, 6, null, 0, 6, null);
            }
            j0 j0Var = (j0) n0.c(j0.class);
            MultiTaskInfo multiTaskInfo2 = aVar2 != null ? aVar2.f303648d : null;
            ((i1) j0Var).getClass();
            Iterator it = i1.f141635x.iterator();
            while (it.hasNext()) {
                ((b93.d) it.next()).a(1, multiTaskInfo2);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/multitask/ui/minusscreen/view/MinusScreenRoundCornerConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
