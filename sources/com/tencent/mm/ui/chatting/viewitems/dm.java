package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class dm implements View.OnClickListener {
    public dm(nj njVar) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$LineDataClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gt gtVar = (gt) view.getTag();
        if (gtVar == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$LineDataClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (gtVar instanceof im) {
            while (view != null && (view.getParent() instanceof View) && view.getId() != R.id.bn6 && view.getId() != R.id.bn9) {
                view = (View) view.getParent();
            }
            if (view != null && (view.getId() == R.id.bn6 || view.getId() == R.id.bn9)) {
                view.performClick();
            }
        } else if (gtVar instanceof bm) {
            while (view != null && (view.getParent() instanceof View) && view.getId() != R.id.bn8) {
                view = (View) view.getParent();
            }
            if (view != null && view.getId() == R.id.bn8) {
                view.performClick();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemDyeingTemplate$LineDataClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
