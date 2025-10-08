package iq4;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q f272041d;

    public k(q qVar) {
        this.f272041d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d dVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag(R.id.hj1);
        int iIntValue = tag instanceof Integer ? ((Number) tag).intValue() : -1;
        Object tag2 = view.getTag(R.id.hju);
        int iIntValue2 = tag2 instanceof Integer ? ((Number) tag2).intValue() : -1;
        if (iIntValue != -1 && iIntValue2 != -1 && (dVar = this.f272041d.f272057q) != null && dVar != null) {
            dVar.b(iIntValue, view, iIntValue2);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/adapter/AlbumFileAdapter$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
