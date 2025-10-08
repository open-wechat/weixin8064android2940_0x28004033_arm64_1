package b92;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes14.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h1 f13268d;

    public d1(h1 h1Var) {
        this.f13268d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/ktv/view/KtvNoSingerWidget$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h1 h1Var = this.f13268d;
        if (h1Var.f13287d.Y().E()) {
            Context context = a3.f181960a;
            u7.makeText(context, context.getResources().getString(R.string.njj), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KtvNoSingerWidget$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            h1Var.f13286c.d(true);
            h1Var.f13286c.i();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/ktv/view/KtvNoSingerWidget$onBind$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
