package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f25009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f25010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMEditText f25011f;

    public x5(RepairerUploadTestUI repairerUploadTestUI, MMEditText mMEditText, MMEditText mMEditText2) {
        this.f25009d = repairerUploadTestUI;
        this.f25010e = mMEditText;
        this.f25011f = mMEditText2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerUploadTestUI repairerUploadTestUI = this.f25009d;
        repairerUploadTestUI.h = com.tencent.mm.ui.widget.dialog.r3.g(repairerUploadTestUI, "\u6b63\u5728\u53d1\u9001...", true, 0, null);
        us4.i.d(repairerUploadTestUI.f, null, new w5(this.f25010e, this.f25011f, repairerUploadTestUI, null), 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
