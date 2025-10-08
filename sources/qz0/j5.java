package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.StartUnbindQQ;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StartUnbindQQ f341055d;

    public j5(StartUnbindQQ startUnbindQQ) {
        this.f341055d = startUnbindQQ;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/StartUnbindQQ$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartUnbindQQ startUnbindQQ = this.f341055d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = startUnbindQQ.f68862g;
        if (g0Var == null) {
            startUnbindQQ.f68862g = tw4.e1.t(startUnbindQQ, startUnbindQQ.getString(R.string.inz), null, new h5(this), new i5(this));
        } else {
            g0Var.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/StartUnbindQQ$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
