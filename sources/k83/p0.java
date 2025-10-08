package k83;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class p0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f287549d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f287550e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f287551f;

    public p0(ImageView imageView, TextView textView, a1 a1Var) {
        this.f287549d = imageView;
        this.f287550e = textView;
        this.f287551f = a1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "camera btn state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        a1 a1Var = this.f287551f;
        TextView textView = this.f287550e;
        ImageView imageView = this.f287549d;
        if (zBooleanValue) {
            imageView.setSelected(true);
            textView.setText(R.string.f48398h15);
            imageView.setContentDescription(a1Var.f287265d.getString(R.string.f48398h15));
        } else {
            imageView.setSelected(false);
            textView.setText(R.string.f48397h14);
            imageView.setContentDescription(a1Var.f287265d.getString(R.string.f48397h14));
        }
    }
}
