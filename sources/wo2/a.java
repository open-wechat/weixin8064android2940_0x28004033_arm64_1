package wo2;

import com.tencent.mm.plugin.finder.ui.FinderFinderMsgUI;
import d05.u;
import dz0.w6;
import kotlin.jvm.internal.q;
import to2.t1;

/* loaded from: classes2.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f394101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(0);
        this.f394101d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(((t1) u.f207372a.e(w6.class).a(t1.class)).A3("FinderNotifyTab_lastTabIndex", FinderFinderMsgUI.f120897u == 1 ? 2 : 1, this.f394101d.p()));
    }
}
