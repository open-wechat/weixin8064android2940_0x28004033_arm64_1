package qz0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f341045d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f341046e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f341047f;

    public i1(BindMContactIntroUI bindMContactIntroUI, int i16, String str) {
        this.f341047f = bindMContactIntroUI;
        this.f341045d = i16;
        this.f341046e = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMContactIntroUI bindMContactIntroUI = this.f341047f;
        bindMContactIntroUI.f68747u = !bindMContactIntroUI.f68747u;
        TextView textView = bindMContactIntroUI.f68735f;
        String string = bindMContactIntroUI.getString(this.f341045d);
        Object[] objArr = new Object[1];
        objArr[0] = bindMContactIntroUI.f68747u ? bindMContactIntroUI.f68742p : this.f341046e;
        textView.setText(String.format(string, objArr));
        bindMContactIntroUI.f68738i.setText(bindMContactIntroUI.getString(bindMContactIntroUI.f68747u ? R.string.agi : R.string.agy));
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactIntroUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
