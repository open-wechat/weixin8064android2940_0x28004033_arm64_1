package a62;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f f1399d;

    public c(f fVar) {
        this.f1399d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager$tryTipImmediate$$inlined$addSingleClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager$tryTipImmediate$$inlined$addSingleClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        o.d(view);
        j jVar = (j) this.f1399d;
        jVar.getClass();
        m2.j("StayLiveExchangeFloatMsgTip", "onClick", null);
        jVar.a();
        g gVar = jVar.f1408b;
        if (gVar == null) {
            o.o("partHost");
            throw null;
        }
        ((d) gVar).a();
        jVar.f1414f.d();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager$tryTipImmediate$$inlined$addSingleClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
