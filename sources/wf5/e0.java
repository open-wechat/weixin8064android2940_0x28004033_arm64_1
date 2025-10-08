package wf5;

import android.app.AlertDialog;
import android.view.View;

/* loaded from: classes6.dex */
public class e0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f391791d;

    public e0(y yVar) {
        this.f391791d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        new AlertDialog.Builder(this.f391791d.getContext()).setTitle("\u4fdd\u5b58\u9875\u9762").setMessage("\u786e\u5b9a\u4fdd\u5b58\u9875\u9762?").setPositiveButton("\u786e\u5b9a", new d0(this)).setNegativeButton("\u53d6\u6d88", new c0(this)).show();
    }
}
