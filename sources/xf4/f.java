package xf4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f423048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f423049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f423050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f423051g;

    public f(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.f423048d = linearLayout;
        this.f423049e = linearLayout2;
        this.f423050f = textView;
        this.f423051g = textView2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f423048d.setVisibility(0);
        this.f423049e.setVisibility(8);
        this.f423050f.setText("");
        this.f423051g.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/view/AlertWithMMEditText$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
