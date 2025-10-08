package j15;

import android.os.Bundle;
import com.tencent.mm.ui.halfscreen.HalfScreenTransparentActivity;
import java.io.Serializable;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HalfScreenTransparentActivity f276084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(HalfScreenTransparentActivity halfScreenTransparentActivity) {
        super(0);
        this.f276084d = halfScreenTransparentActivity;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundleExtra = this.f276084d.getIntent().getBundleExtra("INTENT_KEY_HALFSCREEN_BUNDLE");
        if (bundleExtra == null) {
            bundleExtra = new Bundle();
        }
        l15.a aVar = new l15.a();
        String string = bundleExtra.getString("KEY_BUNDLE_DIALOG_FRAGMENT_START_PARAM");
        if (string == null) {
            string = "";
        }
        aVar.fromXml(string);
        Bundle bundle = bundleExtra.getBundle("KEY_BUNDLE_BUNDLE");
        if (bundle == null) {
            bundle = new Bundle();
        }
        aVar.f295155d = bundle;
        Serializable serializable = bundleExtra.getSerializable("KEY_BUNDLE_DIALOG_FRAGMENT_CLS");
        kotlin.jvm.internal.o.e(serializable, "null cannot be cast to non-null type java.lang.Class<out com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment?>");
        aVar.f295156e = (Class) serializable;
        return aVar;
    }
}
