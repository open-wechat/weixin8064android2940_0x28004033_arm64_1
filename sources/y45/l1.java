package y45;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class l1 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMNeat7extView f429874d;

    public l1(MMNeat7extView mMNeat7extView) {
        this.f429874d = mMNeat7extView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/MMNeat7extView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        boolean z16 = MMNeat7extView.S;
        MMNeat7extView mMNeat7extView = this.f429874d;
        if (z16) {
            Context context = mMNeat7extView.getContext();
            String string = mMNeat7extView.a().toString();
            mMNeat7extView.getClass();
            String strReplaceAll = string.replaceAll(MMNeat7extView.T, "*");
            StringBuilder sb6 = new StringBuilder(strReplaceAll);
            sb6.append("\n[");
            for (char c16 : strReplaceAll.toCharArray()) {
                if (c16 != '*') {
                    sb6.append("{\\u");
                    sb6.append(String.format("%x", Integer.valueOf(c16)));
                    sb6.append("}");
                }
            }
            sb6.append(']');
            co.a.makeText(context, sb6.toString(), 1).show();
        }
        View.OnLongClickListener onLongClickListener = mMNeat7extView.N;
        if (onLongClickListener == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/MMNeat7extView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        boolean zOnLongClick = onLongClickListener.onLongClick(view);
        ie0.a.i(zOnLongClick, this, "com/tencent/mm/ui/widget/MMNeat7extView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zOnLongClick;
    }
}
