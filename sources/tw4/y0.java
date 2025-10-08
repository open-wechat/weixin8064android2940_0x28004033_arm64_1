package tw4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f367874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f367875e;

    public y0(LinearLayout linearLayout, z0 z0Var) {
        this.f367874d = linearLayout;
        this.f367875e = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMAlert$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = 0;
        while (true) {
            LinearLayout linearLayout = this.f367874d;
            if (i16 >= linearLayout.getChildCount()) {
                ((TextView) view).setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_on, 0, 0, 0);
                view.post(new x0(this, ((Integer) view.getTag()).intValue()));
                ie0.a.h(this, "com/tencent/mm/ui/base/MMAlert$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                TextView textView = (TextView) linearLayout.getChildAt(i16);
                if (textView.getId() != R.id.f43513ob5) {
                    textView.setCompoundDrawablesWithIntrinsicBounds(R.raw.radio_off, 0, 0, 0);
                }
                i16++;
            }
        }
    }
}
