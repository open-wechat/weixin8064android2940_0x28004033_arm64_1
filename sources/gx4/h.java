package gx4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f256959d;

    public h(l lVar) {
        this.f256959d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/compat/ChattingCompat$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f256959d;
        if (!lVar.f256977o) {
            lVar.f256983u.removeCallbacks(lVar.f256988z);
            wm.r rVar = lVar.f256985w;
            if (rVar != null) {
                rVar.onFinish();
            }
            lVar.f256969d.finish();
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/compat/ChattingCompat$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
