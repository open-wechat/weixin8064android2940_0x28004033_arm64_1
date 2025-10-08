package u32;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w0 f369441d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369442e;

    /* renamed from: f */
    public final /* synthetic */ sf2.y0 f369443f;

    public q0(w0 w0Var, c75.s0 s0Var, sf2.y0 y0Var) {
        this.f369441d = w0Var;
        this.f369442e = s0Var;
        this.f369443f = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$bindThumbLike$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w0 w0Var = this.f369441d;
        w0Var.getClass();
        jm2.m1 m1Var = jm2.m1.f281151h;
        FinderItem finderItem = w0Var.f369523e;
        long j16 = finderItem.field_id;
        sf2.y0 y0Var = this.f369443f;
        ld0 ld0Var = y0Var.f355659d;
        int i16 = w0Var.f369524f;
        boolean zI = m1Var.i(j16, ld0Var, i16);
        boolean zIsCommentClose = finderItem.isCommentClose();
        c75.s0 s0Var = this.f369442e;
        if (zIsCommentClose) {
            int i17 = zI ? R.string.m7l : R.string.m7j;
            Context context = s0Var.f20431e;
            int i18 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(i17);
            b4Var.c();
        } else {
            w0Var.f369526h.invoke(Integer.valueOf(s0Var.getAdapterPosition()));
            w0Var.r(s0Var, !zI, m1Var.b(finderItem.field_id, y0Var.f355659d, i16));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageFlowConvert$bindThumbLike$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
