package cl3;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24970f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24971g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24972h;

    public t5(MMEditText mMEditText, MMEditText mMEditText2, MMEditText mMEditText3, MMEditText mMEditText4, RepairerUploadTestUI repairerUploadTestUI) {
        this.f24968d = mMEditText;
        this.f24969e = mMEditText2;
        this.f24970f = mMEditText3;
        this.f24971g = mMEditText4;
        this.f24972h = repairerUploadTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string3 = this.f24968d.getText().toString();
        MMEditText mMEditText = this.f24969e;
        Editable text = mMEditText.getText();
        long j16 = !(text == null || wk5.n0.K(text)) ? Long.parseLong(mMEditText.getText().toString()) : 0L;
        Editable text2 = this.f24970f.getText();
        String str = (text2 == null || (string2 = text2.toString()) == null) ? "" : string2;
        Editable text3 = this.f24971g.getText();
        String str2 = (text3 == null || (string = text3.toString()) == null) ? "" : string;
        if (!wk5.n0.K(string3)) {
            RepairerUploadTestUI repairerUploadTestUI = this.f24972h;
            us4.i.d(repairerUploadTestUI.f, null, new s5(str2, j16, str, string3, repairerUploadTestUI, null), 1, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerUploadTestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
