package gq2;

import android.widget.TextView;
import com.tencent.mm.plugin.fingerprint.ui.FingerPrintAuthTransparentUI;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f255412d;

    public m(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI, TextView textView) {
        this.f255412d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f255412d.setVisibility(0);
    }
}
