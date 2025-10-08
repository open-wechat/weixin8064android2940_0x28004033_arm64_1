package oz2;

import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;

/* loaded from: classes3.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AbsLabelUserDialog absLabelUserDialog) {
        super(0);
        this.f323405d = absLabelUserDialog;
    }

    @Override // di5.a
    public Object invoke() {
        return new WxLinearLayoutManager(this.f323405d.getContext());
    }
}
