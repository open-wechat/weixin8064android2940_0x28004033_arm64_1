package ki3;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f290254d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290255e;

    /* renamed from: f, reason: collision with root package name */
    public final String f290256f;

    public s(View view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290254d = view;
        this.f290255e = status;
        this.f290256f = "MicroMsg.EditFinishPlugin";
        view.setOnClickListener(this);
        Button button = view instanceof Button ? (Button) view : null;
        if (button != null) {
            button.setTextSize(0, is4.a.f(view.getContext(), R.dimen.f36708ia) * is4.a.m(view.getContext()));
        }
    }

    public final void a(Integer num, Integer num2, String str, Integer num3) {
        int iIntValue;
        com.tencent.mm.sdk.platformtools.m2.j(this.f290256f, str + ' ' + num3, null);
        View view = this.f290254d;
        if (num != null && num.intValue() != 0) {
            view.setBackgroundResource(num.intValue());
        }
        if (num3 != null && (iIntValue = num3.intValue()) > 0) {
            view.getLayoutParams().height = iIntValue;
        }
        if (num2 != null && num2.intValue() != 0 && (view instanceof TextView)) {
            TextView textView = (TextView) view;
            Context context = textView.getContext();
            int iIntValue2 = num2.intValue();
            Object obj = u3.j.f369215a;
            textView.setTextColor(u3.f.a(context, iIntValue2));
        }
        if ((str == null || str.length() == 0) || !(view instanceof TextView)) {
            return;
        }
        ((TextView) view).setText(str);
    }

    @Override // ki3.r2
    public void onAttach() {
        View view = this.f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "onAttach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j(this.f290256f, "on click edit finish", null);
        yi3.h.f437076a.b(12);
        yi3.h.f437079d.f57953i = System.currentTimeMillis();
        gi3.e eVar = gi3.e.f247261c;
        Context context = this.f290254d.getContext();
        r rVar = new r(this);
        gi3.c cVar = eVar.f247262a;
        if (!(cVar != null ? cVar.F0(context, eVar.f247263b, rVar) : false)) {
            ui3.z.p(this.f290255e, ui3.y.f373248u1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void onDetach() {
        View view = this.f290254d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/EditFinishPlugin", "onDetach", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
