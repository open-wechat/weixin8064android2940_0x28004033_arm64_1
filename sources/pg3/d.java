package pg3;

import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileServiceInfoDrawer f327102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer) {
        super(1);
        this.f327102d = bizProfileServiceInfoDrawer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer = this.f327102d;
        bizProfileServiceInfoDrawer.setTopOffset(iIntValue);
        bizProfileServiceInfoDrawer.post(new c(bizProfileServiceInfoDrawer));
        return f0.f319900a;
    }
}
