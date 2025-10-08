package cl3;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.platformtools.Test$CDN;
import com.tencent.mm.plugin.repairer.ui.CDNGroupKeyConfigUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f24862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CDNGroupKeyConfigUI f24863e;

    public k(EditText editText, CDNGroupKeyConfigUI cDNGroupKeyConfigUI) {
        this.f24862d = editText;
        this.f24863e = cDNGroupKeyConfigUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/CDNGroupKeyConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Editable text = this.f24862d.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        Test$CDN.cdnSingleSignGroupKey = wk5.n0.q0(text).toString();
        CDNGroupKeyConfigUI cDNGroupKeyConfigUI = this.f24863e;
        cDNGroupKeyConfigUI.e.edit().putString("cdnSingleSignGroupKey", Test$CDN.cdnSingleSignGroupKey).apply();
        co.a.makeText((Context) cDNGroupKeyConfigUI, R.string.f46451w9, 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/CDNGroupKeyConfigUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
