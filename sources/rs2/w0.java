package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public final class w0 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ b1 f349169b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(b1 b1Var) {
        super(b1Var);
        this.f349169b = b1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0230  */
    @Override // js2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.content.Context r25, js2.e r26, js2.g r27, java.lang.Object... r28) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs2.w0.b(android.content.Context, js2.e, js2.g, java.lang.Object[]):void");
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bcy, viewGroup, false);
        b1 b1Var = this.f349169b;
        t0 t0VarM = b1Var.m();
        kotlin.jvm.internal.o.e(t0VarM, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.item.FTSRelevantSearchDataItem.FTSRelevantSearchViewHolder");
        hl.x xVar = new hl.x(viewInflate);
        t0VarM.f349160a = xVar;
        if (xVar.f263037b == null) {
            xVar.f263037b = (WeImageView) viewInflate.findViewById(R.id.tro);
        }
        WeImageView weImageView = xVar.f263037b;
        if (qy1.d.g().l("clicfg_android_use_search_global_sug_feedback", false, true, true)) {
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            if (weImageView != null) {
                weImageView.setOnClickListener(new u0(b1Var));
            }
        } else if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        viewInflate.setTag(t0VarM);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... extraData) {
        kotlin.jvm.internal.o.g(extraData, "extraData");
        return false;
    }
}
