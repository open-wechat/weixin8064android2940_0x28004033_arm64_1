package wc2;

import android.widget.CompoundButton;
import android.widget.TextView;
import md2.t4;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class b implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ g f390455a;

    public b(g gVar) {
        this.f390455a = gVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton buttonView, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(buttonView, "buttonView");
        g gVar = this.f390455a;
        TextView textView = gVar.f390479p;
        if (textView == null) {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
        textView.setEnabled(z16);
        if (z16) {
            uc2.s.f372115a.a(t4.f304210n, gVar.f390485v);
        }
    }
}
