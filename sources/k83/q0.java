package k83;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class q0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f287573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f287574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f287575f;

    public q0(ImageView imageView, TextView textView, a1 a1Var) {
        this.f287573d = imageView;
        this.f287574e = textView;
        this.f287575f = a1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "mic btn state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        a1 a1Var = this.f287575f;
        TextView textView = this.f287574e;
        ImageView imageView = this.f287573d;
        if (zBooleanValue) {
            imageView.setSelected(true);
            textView.setText(R.string.h2b);
            imageView.setContentDescription(a1Var.f287265d.getString(R.string.h2b));
        } else {
            imageView.setSelected(false);
            textView.setText(R.string.h2a);
            imageView.setContentDescription(a1Var.f287265d.getString(R.string.h2a));
        }
    }
}
