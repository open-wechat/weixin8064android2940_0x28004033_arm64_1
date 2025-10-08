package tm1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ViewGroup f365835d;

    /* renamed from: e */
    public final /* synthetic */ v f365836e;

    public s(v vVar, ViewGroup viewGroup) {
        this.f365836e = vVar;
        this.f365835d = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        v vVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ViewGroup viewGroup = this.f365835d;
        Button button = (Button) viewGroup.findViewById(R.id.c08);
        View viewFindViewById = viewGroup.findViewById(R.id.c0o);
        if (button.getVisibility() == 0 && viewFindViewById.getVisibility() == 0) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int visibility = viewFindViewById.getVisibility();
        v vVar2 = this.f365836e;
        if (visibility != 0) {
            str = "(Landroid/view/View;)V";
            vVar = vVar2;
        } else {
            if (!um1.a0.x(vVar2.f365825b.getContext())) {
                MMActivity mMActivity = vVar2.f365825b;
                um1.r.e(mMActivity, mMActivity.getString(R.string.ase), false);
                ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            str = "(Landroid/view/View;)V";
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = viewGroup.findViewById(R.id.c0m);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            vVar = vVar2;
        }
        vVar.f365824a.l(um1.e.CARDCODEREFRESHACTION_DOREFRESH);
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/view/CardDynamicQrCodeController$1", "android/view/View$OnClickListener", "onClick", str);
    }
}
