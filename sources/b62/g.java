package b62;

import android.view.View;
import android.widget.Button;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pp2.qa;
import yc2.q1;

/* loaded from: classes.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Button f12772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f12773e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f12774f;

    public g(Button button, di5.a aVar, h hVar) {
        this.f12772d = button;
        this.f12773e = aVar;
        this.f12774f = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/box/FinderLiveBoxHintBottomSheet$btnTextView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Button button = this.f12772d;
        boolean zB = o.b(button.getText(), button.getContext().getString(R.string.f47444dg5));
        h hVar = this.f12774f;
        if (zB) {
            q1 q1Var = q1.f434333x1;
            m2.j("FinderLiveBoxReportUtils", "boxClickReport elementId: group_chat_button", null);
            m mVarC = n0.c(qa.class);
            o.f(mVarC, "getService(...)");
            qa.j5((qa) mVarC, q1Var, null, null, null, null, null, false, 126, null);
            this.f12773e.invoke();
            hVar.f12779e.f389042c.o();
        } else {
            hVar.f12779e.f389042c.o();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/box/FinderLiveBoxHintBottomSheet$btnTextView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
