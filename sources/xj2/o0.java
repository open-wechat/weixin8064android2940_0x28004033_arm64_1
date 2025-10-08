package xj2;

import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.plugin.za0;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p0 f424206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var) {
        super(0);
        this.f424206d = p0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        String str2;
        xb0 xb0Var;
        p0 p0Var = this.f424206d;
        dk2.j jVar = (dk2.j) p0Var.b(dk2.j.class);
        boolean z16 = jVar != null && jVar.f212124m == 3;
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = p0Var.f424210a;
        if (!z16 && (xb0Var = (xb0) finderLiveReplayPluginLayout.getPlugin(xb0.class)) != null) {
            zd2.v0 v0Var = (zd2.v0) p0Var.b(zd2.v0.class);
            xb0Var.w1(v0Var != null ? v0Var.M6() : false, false);
        }
        finderLiveReplayPluginLayout.enableRotation();
        za0 za0Var = (za0) finderLiveReplayPluginLayout.getPlugin(za0.class);
        String str3 = "";
        if (za0Var != null) {
            zd2.v0 v0Var2 = (zd2.v0) p0Var.b(zd2.v0.class);
            if (v0Var2 == null || (str2 = v0Var2.f444185n) == null) {
                str2 = "";
            }
            za0.N1(za0Var, str2, false, 2, null);
        }
        bk2.v vVar = (bk2.v) finderLiveReplayPluginLayout.getPlugin(bk2.v.class);
        if (vVar != null) {
            zd2.v0 v0Var3 = (zd2.v0) p0Var.b(zd2.v0.class);
            if (v0Var3 != null && (str = v0Var3.f444185n) != null) {
                str3 = str;
            }
            vVar.s1(str3);
        }
        return oh5.f0.f319900a;
    }
}
