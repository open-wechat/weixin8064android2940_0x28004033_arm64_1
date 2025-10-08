package cb3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f21760d;

    /* renamed from: e */
    public final /* synthetic */ b f21761e;

    public a(d dVar, b bVar) {
        this.f21760d = dVar;
        this.f21761e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/adapter/MusicLyricAdapter$MusicLyricViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f21760d.f21763d.l(this.f21761e.getAdapterPosition());
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/adapter/MusicLyricAdapter$MusicLyricViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
