package f45;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f225896d;

    public b(e eVar) {
        this.f225896d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/uic/preview/ForwardMsgPreviewAppBrandUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e eVar = this.f225896d;
        eVar.f285550e = 1;
        v1 v1Var = new v1(eVar.getContext());
        View viewInflate = View.inflate(eVar.getContext(), R.layout.d1g, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.oe_);
        if (k2.j()) {
            imageView.setImageResource(R.drawable.cgl);
        } else {
            imageView.setImageResource(R.drawable.cgm);
        }
        ((Button) viewInflate.findViewById(R.id.oed)).setOnClickListener(new d(v1Var));
        v1Var.k(viewInflate);
        v1Var.q();
        ie0.a.h(this, "com/tencent/mm/ui/transmit/uic/preview/ForwardMsgPreviewAppBrandUIC$onCreate$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
