package xf4;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f423038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f423039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f423040f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f423041g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f423042h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f423043i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r1 f423044m;

    public e(k kVar, EditText editText, String str, String str2, TextView textView, Context context, com.tencent.mm.ui.widget.dialog.r1 r1Var) {
        this.f423038d = kVar;
        this.f423039e = editText;
        this.f423040f = str;
        this.f423041g = str2;
        this.f423042h = textView;
        this.f423043i = context;
        this.f423044m = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f423038d;
        if (kVar != null) {
            ((com.tencent.mm.plugin.remittance.ui.v0) kVar).a(false, this.f423039e.getText().toString().trim(), this.f423040f, this.f423041g, this.f423042h.getText().toString().trim());
        }
        l.a(this.f423043i, this.f423044m.f198589c);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
