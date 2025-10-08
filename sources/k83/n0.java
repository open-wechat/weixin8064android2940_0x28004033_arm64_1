package k83;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class n0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f287518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f287519e;

    public n0(ImageView imageView, TextView textView) {
        this.f287518d = imageView;
        this.f287519e = textView;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "cameraEnable state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        ImageView imageView = this.f287518d;
        imageView.setEnabled(zBooleanValue);
        imageView.setAlpha(bool.booleanValue() ? 1.0f : 0.3f);
        this.f287519e.setAlpha(bool.booleanValue() ? 1.0f : 0.3f);
    }
}
