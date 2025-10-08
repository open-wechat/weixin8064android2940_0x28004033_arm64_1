package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes12.dex */
public class o0 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ r0 f5523d;

    public o0(r0 r0Var, AppCompatSpinner appCompatSpinner) {
        this.f5523d = r0Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        r0 r0Var = this.f5523d;
        r0Var.L.setSelection(i16);
        if (r0Var.L.getOnItemClickListener() != null) {
            r0Var.L.performItemClick(view, i16, r0Var.f5554J.getItemId(i16));
        }
        r0Var.dismiss();
    }
}
