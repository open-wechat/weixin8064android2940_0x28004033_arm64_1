package f74;

import android.os.ResultReceiver;
import com.tencent.mm.plugin.ting.TingMembershipTransparentUI;

/* loaded from: classes12.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMembershipTransparentUI f227118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(TingMembershipTransparentUI tingMembershipTransparentUI) {
        super(0);
        this.f227118d = tingMembershipTransparentUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f227118d.getIntent().getParcelableExtra("key_result_receiver");
    }
}
