package oz2;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323343d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AbsLabelUserDialog absLabelUserDialog) {
        super(0);
        this.f323343d = absLabelUserDialog;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323343d.f341335i;
        if (view != null) {
            return (LinearLayout) view.findViewById(R.id.n8q);
        }
        return null;
    }
}
