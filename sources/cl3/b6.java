package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f24771f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f24772g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f24773h;

    public b6(RepairerUploadTestUI repairerUploadTestUI, MMEditText mMEditText, String str, String str2, String str3) {
        this.f24769d = repairerUploadTestUI;
        this.f24770e = mMEditText;
        this.f24771f = str;
        this.f24772g = str2;
        this.f24773h = str3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerUploadTestUI repairerUploadTestUI = this.f24769d;
        repairerUploadTestUI.h = com.tencent.mm.ui.widget.dialog.r3.g(repairerUploadTestUI, "\u6b63\u5728\u53d1\u9001...", true, 0, null);
        RepairerUploadTestUI repairerUploadTestUI2 = this.f24769d;
        us4.i.d(repairerUploadTestUI2.f, null, new a6(this.f24770e, this.f24771f, this.f24772g, this.f24773h, repairerUploadTestUI2, null), 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
