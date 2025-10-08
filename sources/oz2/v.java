package oz2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;

/* loaded from: classes7.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AbsLabelUserDialog absLabelUserDialog) {
        super(0);
        this.f323450d = absLabelUserDialog;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323450d.f341335i;
        if (view != null) {
            return (TextView) view.findViewById(R.id.odf);
        }
        return null;
    }
}
