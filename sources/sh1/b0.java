package sh1;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356167d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(CheckPackageContentUI checkPackageContentUI) {
        super(0);
        this.f356167d = checkPackageContentUI;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = ((ViewStub) this.f356167d.findViewById(R.id.rjt)).inflate();
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return (LinearLayout) viewInflate;
    }
}
