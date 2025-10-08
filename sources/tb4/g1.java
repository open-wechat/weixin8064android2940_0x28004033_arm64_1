package tb4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class g1 extends ki3.a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final View f363114f;

    /* renamed from: g, reason: collision with root package name */
    public final String f363115g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(View view, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363114f = view;
        this.f363115g = "MicroMsg.EditFinishPlugin";
        if (view instanceof TextView) {
            vc4.c cVar = vc4.c.f380935a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            float fA = cVar.a(context, 14.0f);
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.setTextSize(1, fA);
            }
        }
        view.setOnClickListener(this);
    }

    @Override // ki3.r2
    public void onAttach() {
        View view = this.f363114f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j(this.f363115g, "on click edit finish", null);
        yi3.h.f437076a.b(12);
        yi3.h.f437079d.f57953i = System.currentTimeMillis();
        gi3.e eVar = gi3.e.f247261c;
        Context context = this.f363114f.getContext();
        f1 f1Var = new f1(this);
        gi3.c cVar = eVar.f247262a;
        if (!(cVar != null ? cVar.F0(context, eVar.f247263b, f1Var) : false)) {
            ui3.z.p(this.f289929d, ui3.y.f373245t1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        View view = this.f363114f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditFinishPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
