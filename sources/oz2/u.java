package oz2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes7.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323443d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AbsLabelUserDialog absLabelUserDialog) {
        super(0);
        this.f323443d = absLabelUserDialog;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f323443d.f341335i;
        if (view != null) {
            return (WxRecyclerView) view.findViewById(R.id.n8s);
        }
        return null;
    }
}
