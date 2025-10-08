package as2;

import android.media.AudioManager;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;

/* loaded from: classes7.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyShowUI f8926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ForceNotifyShowUI forceNotifyShowUI) {
        super(0);
        this.f8926d = forceNotifyShowUI;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f8926d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }
}
