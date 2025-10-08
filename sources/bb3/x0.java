package bb3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import com.tencent.mm.plugin.mv.ui.uic.x6;

/* loaded from: classes2.dex */
public final class x0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14067d;

    public x0(MusicMvPostUI musicMvPostUI) {
        this.f14067d = musicMvPostUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        MusicMvPostUI activity = this.f14067d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ((x6) d05.z.f207384a.a(activity).a(x6.class)).B3(activity.f142068f, true, 4);
        return true;
    }
}
