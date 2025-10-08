package qb2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f335097d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(e4 e4Var) {
        super(0);
        this.f335097d = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        e4 e4Var = this.f335097d;
        Iterator it = e4Var.f334294e.iterator();
        while (it.hasNext()) {
            oh5.l lVar = (oh5.l) it.next();
            View view = (View) lVar.f319907d;
            int iIntValue = ((Number) lVar.f319908e).intValue();
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant$resumeViewVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/model/FinderLiveAssistant$resumeViewVisibility$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "resume view:" + view.getClass().getSimpleName() + " visibility:" + iIntValue, null);
        }
        e4Var.f334294e.clear();
        return oh5.f0.f319900a;
    }
}
