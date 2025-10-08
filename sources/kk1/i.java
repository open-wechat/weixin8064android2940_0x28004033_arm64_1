package kk1;

import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BizContactInfoDialogFragment f290836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        super(0);
        this.f290836d = bizContactInfoDialogFragment;
    }

    @Override // di5.a
    public Object invoke() {
        this.f290836d.dismissAllowingStateLoss();
        return f0.f319900a;
    }
}
