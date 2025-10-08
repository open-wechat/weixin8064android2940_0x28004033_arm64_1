package m22;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.FlowLayoutManager;
import java.util.ArrayList;
import s65.a1;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f302047d;

    public c(h hVar) {
        this.f302047d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        h hVar = this.f302047d;
        a aVar = hVar.f302056e;
        if (!((aVar == null || (arrayList2 = aVar.f302045c) == null || !(arrayList2.isEmpty() ^ true)) ? false : true)) {
            FlowLayoutManager flowLayoutManager = hVar.f302060i;
            if (flowLayoutManager == null) {
                return;
            }
            flowLayoutManager.f116384q = false;
            return;
        }
        TextView textView = (TextView) hVar.findViewById(R.id.e4c);
        if (textView != null) {
            textView.setTextSize(1, is4.a.q(hVar.f302055d) * 14.0f);
            a1.h(textView, new d(hVar));
            FlowLayoutManager flowLayoutManager2 = hVar.f302060i;
            if (flowLayoutManager2 != null) {
                a aVar2 = hVar.f302056e;
                if (((aVar2 == null || (arrayList = aVar2.f302045c) == null) ? 0 : arrayList.size()) > flowLayoutManager2.o(0)) {
                    textView.setVisibility(0);
                }
            }
            textView.setOnClickListener(new e(hVar, textView));
        }
    }
}
