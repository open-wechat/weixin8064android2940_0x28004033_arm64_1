package gr4;

import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.recovery.wx.R;
import java.io.File;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f255498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f255499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ File f255500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255501g;

    public b(TextView textView, TextView textView2, File file, RecoveryToolsUI recoveryToolsUI) {
        this.f255498d = textView;
        this.f255499e = textView2;
        this.f255500f = file;
        this.f255501g = recoveryToolsUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = this.f255500f;
        RecoveryToolsUI recoveryToolsUI = this.f255501g;
        String string = file != null ? recoveryToolsUI.getString(R.string.recovery_msg_success) : recoveryToolsUI.getString(R.string.recovery_msg_no_logs);
        TextView textView = this.f255498d;
        textView.setText(string);
        textView.setTextColor(recoveryToolsUI.getColor(R.color.recovery_hint_green));
        this.f255499e.setVisibility(8);
    }
}
