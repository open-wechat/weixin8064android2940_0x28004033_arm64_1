package as2;

import android.os.Vibrator;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;

/* loaded from: classes7.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyShowUI f8951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ForceNotifyShowUI forceNotifyShowUI) {
        super(0);
        this.f8951d = forceNotifyShowUI;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f8951d.getContext().getSystemService("vibrator");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) systemService;
    }
}
