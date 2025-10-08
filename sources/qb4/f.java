package qb4;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f335267d;

    public f(k kVar) {
        this.f335267d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f335267d.f335320q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/MultiEditAddMusicPlugin$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
