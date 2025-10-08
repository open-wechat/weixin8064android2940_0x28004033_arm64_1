package dt;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f215871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xn4.c0 f215872e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f215873f;

    public j(m mVar, xn4.c0 c0Var, Context context) {
        this.f215871d = mVar;
        this.f215872e = c0Var;
        this.f215873f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        xn4.c0 c0Var;
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert$onBindQuoteView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f215871d;
        Iterator it = mVar.f215886f.f143239o.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            c0Var = this.f215872e;
            if (!zHasNext) {
                next = null;
                break;
            } else {
                next = it.next();
                if (c0Var.k() == ((rs.b) next).f348870e.D()) {
                    break;
                }
            }
        }
        rs.b bVar = (rs.b) next;
        if (bVar == null) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(this.f215873f);
            b4Var.d(R.string.o3p);
            b4Var.c();
            lw.f0 f0Var = (lw.f0) bv4.n0.c(lw.f0.class);
            lw.k0 k0Var = lw.k0.f301133i;
            int type = c0Var.getType();
            ((l73.q) f0Var).getClass();
            ((rd5.t0) rd5.t0.f344539d).b(new l73.p(k0Var, type), "MicroMsg.msgquote.MsgReportManager");
            ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert$onBindQuoteView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o1 o1Var = o1.f215895a;
        m mVarA = o1Var.a(o1Var.b(bVar.f348870e), mVar.f215885e, mVar.f215886f);
        kotlin.jvm.internal.o.d(view);
        mVarA.o(view, bVar);
        lw.f0 f0Var2 = (lw.f0) bv4.n0.c(lw.f0.class);
        lw.k0 k0Var2 = lw.k0.f301129e;
        int type2 = c0Var.getType();
        ((l73.q) f0Var2).getClass();
        ((rd5.t0) rd5.t0.f344539d).b(new l73.p(k0Var2, type2), "MicroMsg.msgquote.MsgReportManager");
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert$onBindQuoteView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
