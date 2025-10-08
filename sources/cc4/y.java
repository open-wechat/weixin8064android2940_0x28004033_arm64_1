package cc4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z f22913d;

    /* renamed from: e */
    public final /* synthetic */ b0 f22914e;

    public y(z zVar, b0 b0Var) {
        this.f22913d = zVar;
        this.f22914e = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f22913d;
        int i16 = zVar.f22920g;
        zVar.f22920g = this.f22914e.getAdapterPosition();
        String str = zVar.f22919f;
        if (i16 != zVar.f22920g) {
            zVar.notifyItemChanged(i16);
            zVar.notifyItemChanged(zVar.f22920g);
            ((q0) zVar.f22918e).a((jb0.y) zVar.f22917d.get(zVar.f22920g), zVar.f22920g);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/MediaThumbAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
