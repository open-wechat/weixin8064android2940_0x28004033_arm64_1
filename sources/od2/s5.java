package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderTagFlowLayout;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class s5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f318542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f318543e;

    public s5(u5 u5Var, LinkedList linkedList) {
        this.f318542d = u5Var;
        this.f318543e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u5 u5Var = this.f318542d;
        int size = ((ArrayList) u5Var.f318615h.f123653d).size();
        if (size > 1) {
            LinkedList linkedList = new LinkedList();
            for (int i16 = 1; i16 < size; i16++) {
                Object obj = ((ArrayList) u5Var.f318615h.f123653d).get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                for (View view : (Iterable) obj) {
                    u5Var.f318615h.removeView(view);
                    linkedList.add(view);
                }
            }
            u5Var.f318615h.setOnClickListener(new r5(u5Var, this.f318543e, linkedList));
            FinderTagFlowLayout finderTagFlowLayout = u5Var.f318615h;
            ((TextView) finderTagFlowLayout.getChildAt(finderTagFlowLayout.getChildCount() - 1).findViewById(R.id.fkg)).setText("...");
        }
    }
}
