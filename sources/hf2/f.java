package hf2;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f261121d;

    public f(g gVar) {
        this.f261121d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        g gVar = this.f261121d;
        intent.setClass(gVar.getContext(), FinderMemberSearchUI.class);
        intent.putExtra("key_author_finder_name", gVar.B);
        Activity context = gVar.getContext();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(1000);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaActionBarUIC$onCreate$1", "onClick", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/area/uic/FinderMemberAreaActionBarUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
