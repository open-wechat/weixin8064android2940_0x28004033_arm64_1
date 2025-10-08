package xf4;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f423030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f423031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f423032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r1 f423033g;

    public d(k kVar, EditText editText, Context context, com.tencent.mm.ui.widget.dialog.r1 r1Var) {
        this.f423030d = kVar;
        this.f423031e = editText;
        this.f423032f = context;
        this.f423033g = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f423030d;
        if (kVar != null) {
            ((com.tencent.mm.plugin.remittance.ui.v0) kVar).a(true, this.f423031e.getText().toString().trim(), null, null, null);
        }
        l.a(this.f423032f, this.f423033g.f198589c);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
