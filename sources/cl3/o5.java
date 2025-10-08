package cl3;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24915f;

    public o5(MMEditText mMEditText, MMEditText mMEditText2, RepairerUploadTestUI repairerUploadTestUI) {
        this.f24913d = mMEditText;
        this.f24914e = mMEditText2;
        this.f24915f = repairerUploadTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = this.f24913d.getText().toString();
        MMEditText mMEditText = this.f24914e;
        Editable text = mMEditText.getText();
        long j16 = !(text == null || wk5.n0.K(text)) ? Long.parseLong(mMEditText.getText().toString()) : 0L;
        if (!wk5.n0.K(string)) {
            RepairerUploadTestUI repairerUploadTestUI = this.f24915f;
            us4.i.d(repairerUploadTestUI.f, null, new n5(j16, string, repairerUploadTestUI, null), 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
