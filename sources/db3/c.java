package db3;

import android.view.View;
import android.widget.ImageView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mv.ui.uic.d3;
import com.tencent.mm.plugin.mv.ui.uic.f3;
import com.tencent.mm.plugin.mv.ui.uic.g3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f209773d;

    /* renamed from: e */
    public final /* synthetic */ int f209774e;

    /* renamed from: f */
    public final /* synthetic */ xa3.q f209775f;

    /* renamed from: g */
    public final /* synthetic */ s0 f209776g;

    public c(d dVar, int i16, xa3.q qVar, s0 s0Var) {
        this.f209773d = dVar;
        this.f209774e = i16;
        this.f209775f = qVar;
        this.f209776g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d3 d3Var = this.f209773d.f209778e;
        View itemView = this.f209776g.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        f3 f3Var = (f3) d3Var;
        f3Var.getClass();
        xa3.q item = this.f209775f;
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder("onEdit: ");
        int i16 = this.f209774e;
        sb6.append(i16);
        m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", sb6.toString(), null);
        ImageView imageView = (ImageView) itemView.findViewById(R.id.k1o);
        if (imageView != null) {
            xa3.w wVarA = xa3.x.a(imageView);
            g3 g3Var = f3Var.f142309a.f142356r;
            if (g3Var != null) {
                ((bb3.c0) g3Var).a(i16, item, false, wVarA);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
