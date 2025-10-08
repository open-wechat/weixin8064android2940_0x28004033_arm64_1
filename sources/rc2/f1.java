package rc2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import md2.n4;

/* loaded from: classes.dex */
public final class f1 extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final View.OnClickListener H;
    public TextView I;

    /* JADX WARN: Illegal instructions before constructor call */
    public f1(Context context, View.OnClickListener onAddClick, n4 n4Var, int i16, kotlin.jvm.internal.i iVar) {
        n4 uiMode = (i16 & 4) != 0 ? n4.f304134d : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onAddClick, "onAddClick");
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        super(context, false, uiMode, 0.0f, 8, null);
        this.H = onAddClick;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.fii);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.I = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.fik);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        sj.a((TextView) viewFindViewById2);
        TextView textView = this.I;
        if (textView != null) {
            sj.a(textView);
        } else {
            kotlin.jvm.internal.o.o("addBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void I(com.tencent.mm.plugin.finder.live.widget.d0 d0Var, boolean z16, int i16) throws Resources.NotFoundException {
        super.I(d0Var, z16, i16);
        TextView textView = this.I;
        if (textView != null) {
            textView.setOnClickListener(this.H);
        } else {
            kotlin.jvm.internal.o.o("addBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.ams;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 8;
    }
}
