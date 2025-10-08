package uw0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgDetailUI f376341d;

    public n(SubscribeMsgDetailUI subscribeMsgDetailUI) {
        this.f376341d = subscribeMsgDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SubscribeMsgDetailUI subscribeMsgDetailUI = this.f376341d;
        View viewInflate = LayoutInflater.from(subscribeMsgDetailUI).inflate(R.layout.cng, (ViewGroup) null);
        ((LinearLayout) viewInflate.findViewById(R.id.cg7)).addView(ww0.i.f417750a.a(subscribeMsgDetailUI, subscribeMsgDetailUI.f67739f.f67686i, 0));
        TextView textView = (TextView) viewInflate.findViewById(R.id.m9l);
        View viewFindViewById = viewInflate.findViewById(R.id.bzv);
        textView.setText(subscribeMsgDetailUI.f67739f.f67682e);
        o3 o3Var = new o3(subscribeMsgDetailUI);
        o3Var.k(viewInflate, 0, 0);
        o3Var.A();
        viewFindViewById.setOnClickListener(new m(this, o3Var));
        viewFindViewById.setContentDescription(subscribeMsgDetailUI.getResources().getString(R.string.f46327so));
        ie0.a.h(this, "com/tencent/mm/msgsubscription/ui/SubscribeMsgDetailUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
