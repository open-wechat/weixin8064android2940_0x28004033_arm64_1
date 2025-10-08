package gr4;

import android.widget.TextView;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.recovery.wx.R;

/* loaded from: classes10.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f255502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f255503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecoveryToolsUI f255504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f255505g;

    public c(TextView textView, TextView textView2, RecoveryToolsUI recoveryToolsUI, String str) {
        this.f255502d = textView;
        this.f255503e = textView2;
        this.f255504f = recoveryToolsUI;
        this.f255505g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = R.string.recovery_msg_package_failed;
        RecoveryToolsUI recoveryToolsUI = this.f255504f;
        String string = recoveryToolsUI.getString(i16);
        TextView textView = this.f255502d;
        textView.setText(string);
        textView.setTextColor(recoveryToolsUI.getColor(R.color.recovery_hint_red));
        String str = this.f255505g;
        TextView textView2 = this.f255503e;
        textView2.setText(str);
        textView2.setVisibility(0);
    }
}
