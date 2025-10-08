package di4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class d extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f211745d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View v16) {
        super(v16);
        kotlin.jvm.internal.o.g(v16, "v");
        View viewFindViewById = v16.findViewById(R.id.t98);
        kotlin.jvm.internal.o.d(viewFindViewById);
        ((TextView) viewFindViewById).setText(R.string.nv6);
        List listI = ph5.c0.i(Integer.valueOf(R.id.t79), Integer.valueOf(R.id.t78));
        ArrayList arrayList = new ArrayList(ph5.d0.q(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            View viewFindViewById2 = v16.findViewById(((Number) it.next()).intValue());
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/websearch/teach/base/box/FTSGlobalTeachHotSearchTitleViewHolder", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/websearch/teach/base/box/FTSGlobalTeachHotSearchTitleViewHolder", "<init>", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            arrayList.add(oh5.f0.f319900a);
        }
        this.f211745d = oh5.h.a(new c(v16));
    }
}
