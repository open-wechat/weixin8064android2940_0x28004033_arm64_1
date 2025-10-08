package x24;

import android.widget.TextView;
import com.tencent.mm.plugin.subapp.ui.pluginapp.QRCodeFooterPreference;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QRCodeFooterPreference f419547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f419548e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(QRCodeFooterPreference qRCodeFooterPreference, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f419547d = qRCodeFooterPreference;
        this.f419548e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = this.f419547d.L;
        if (textView != null) {
            textView.setText((CharSequence) this.f419548e.f292782d);
        }
        return oh5.f0.f319900a;
    }
}
