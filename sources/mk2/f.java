package mk2;

import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import com.tencent.mm.sdk.platformtools.m2;
import kk2.x;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicRewardView f305689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MagicRewardView magicRewardView) {
        super(0);
        this.f305689d = magicRewardView;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((x) this.f305689d.getService()).fa() != null);
        m2.j("MagicRewardView", "initialize service available " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
