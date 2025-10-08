package cl3;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerTestConfigUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f24767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerTestConfigUI f24768e;

    public b5(EditText editText, RepairerTestConfigUI repairerTestConfigUI) {
        this.f24767d = editText;
        this.f24768e = repairerTestConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerTestConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yy0.o1.f440462l = Integer.parseInt(this.f24767d.getText().toString());
        co.a.makeText((Context) this.f24768e, R.string.f46451w9, 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerTestConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
