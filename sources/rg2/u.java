package rg2;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f345828d;

    public u(v vVar) {
        this.f345828d = vVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$showSearchEntrance$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f345828d;
        AppCompatActivity activity = vVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        String str = ((jz) d05.z.f207384a.a(activity).a(jz.class)).f126832o;
        if (str == null) {
            str = "";
        }
        Intent intent = new Intent();
        intent.putExtra("key_context_id", str);
        intent.putExtra("key_click_tab_context_id", hg2.a.f261457c);
        new ig2.a(vVar.getActivity()).a(intent);
        vVar.E3("main_page_search", false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/LiveEntranceFragmentUICMoreIcon$showSearchEntrance$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
