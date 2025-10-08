package oz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AbsLabelUserDialog absLabelUserDialog) {
        super(0);
        this.f323438d = absLabelUserDialog;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323438d.f341335i;
        if (view != null) {
            return view.findViewById(R.id.n8t);
        }
        return null;
    }
}
