package qb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f335309d;

    public j(k kVar) {
        this.f335309d = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin$updateMusicTipsBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f335309d.L();
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin$updateMusicTipsBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
