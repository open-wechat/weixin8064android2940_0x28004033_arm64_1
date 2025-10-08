package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.d6;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lz4.c f308509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f308510e;

    public q0(lz4.c cVar, i8 i8Var) {
        this.f308509d = cVar;
        this.f308510e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strJ;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ForwardTingMusicView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lz4.c cVar = this.f308509d;
        if (cVar.getBoolean(cVar.f25376d + 6)) {
            ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingMusicView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        d6 d6Var = d6.f188462a;
        Context context = a3.f181960a;
        qn4.c cVarK = cVar.k();
        i8 i8Var = this.f308510e;
        if (cVarK == null || (strJ = cVarK.toXml()) == null) {
            strJ = i8Var != null ? i8Var.j() : null;
        }
        d6Var.c(context, i8Var, rn0.q.u(strJ));
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingMusicView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
