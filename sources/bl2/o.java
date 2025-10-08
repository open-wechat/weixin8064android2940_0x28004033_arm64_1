package bl2;

import com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import kotlin.jvm.internal.h0;
import nt0.kc;
import oh5.f0;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f16931d;

    /* renamed from: e */
    public final /* synthetic */ boolean f16932e;

    /* renamed from: f */
    public final /* synthetic */ bp.a f16933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(h0 h0Var, boolean z16, bp.a aVar) {
        super(0);
        this.f16931d = h0Var;
        this.f16932e = z16;
        this.f16933f = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderShortcutsDrawer finderShortcutsDrawer = (FinderShortcutsDrawer) this.f16931d.f292782d;
        if (finderShortcutsDrawer != null) {
            RecyclerViewDrawer.s(finderShortcutsDrawer, false, false, 0, 7, null);
        }
        long jCurrentTimeMillis = this.f16932e ? System.currentTimeMillis() : kc.c();
        r4 r4Var = this.f16933f.f17275a;
        if (r4Var != null) {
            r4Var.y("kFinderLastAddShortcutsShowTimeKey", jCurrentTimeMillis);
        }
        return f0.f319900a;
    }
}
