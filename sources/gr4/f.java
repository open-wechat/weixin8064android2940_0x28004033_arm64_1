package gr4;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProgressBar f255511d;

    /* renamed from: e */
    public final /* synthetic */ RecoveryToolsUI f255512e;

    /* renamed from: f */
    public final /* synthetic */ TextView f255513f;

    /* renamed from: g */
    public final /* synthetic */ TextView f255514g;

    public f(ProgressBar progressBar, RecoveryToolsUI recoveryToolsUI, TextView textView, TextView textView2) {
        this.f255511d = progressBar;
        this.f255512e = recoveryToolsUI;
        this.f255513f = textView;
        this.f255514g = textView2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/recovery/ui/RecoveryToolsUI$initForwardLogs$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProgressBar progressBar = this.f255511d;
        progressBar.setVisibility(0);
        sh5.b.a(false, false, null, "recovery-io", 0, new e(this.f255512e, this.f255513f, this.f255514g, progressBar), 23, null);
        ie0.a.h(this, "com/tencent/mm/recovery/ui/RecoveryToolsUI$initForwardLogs$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
