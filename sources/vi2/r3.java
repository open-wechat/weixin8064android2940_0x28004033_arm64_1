package vi2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382372d;

    public r3(PostMainUIC postMainUIC) {
        this.f382372d = postMainUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        Integer num;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostMainUIC$initDelMediaBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PostMainUIC postMainUIC = this.f382372d;
        postMainUIC.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) postMainUIC.getContext(), 1, true);
        View viewInflate = ad.b(postMainUIC.getContext()).inflate(R.layout.b5o, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fvy);
        Integer num2 = postMainUIC.N3().f264204e;
        String string = ((num2 != null && num2.intValue() == 2) || (num = postMainUIC.N3().f264204e) == null || num.intValue() != 4) ? postMainUIC.getContext().getResources().getString(R.string.eva) : postMainUIC.getContext().getResources().getString(R.string.evb);
        textView.setText(string);
        i1Var.r(viewInflate, false);
        i1Var.f198461i = new h4(postMainUIC);
        i1Var.f198469q = new i4(postMainUIC);
        i1Var.f198453d = new j4(postMainUIC);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostMainUIC$initDelMediaBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
