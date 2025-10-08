package cc2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import dz0.pa;
import wq4.n85;

/* loaded from: classes.dex */
public final class u9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f22687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f22688f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MenuItem f22689g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(p8 p8Var, di5.a aVar, FinderObject finderObject, MenuItem menuItem) {
        super(1);
        this.f22686d = p8Var;
        this.f22687e = aVar;
        this.f22688f = finderObject;
        this.f22689g = menuItem;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qo4.w1 w1Var;
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        p8 p8Var = this.f22686d;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "[clickAnchorQuickShare] onClick onMenuItemSelect", null);
        y80.e eVar = (y80.e) ((z80.e) bv4.n0.c(z80.e.class));
        MMActivity mMActivity = p8Var.f22521d;
        n85 n85Var = (n85) eVar.da(mMActivity, 14, n85.class);
        if (n85Var != null) {
            e8 e8Var = p8Var.f22525f;
            n85Var.f405504h = (e8Var == null || (w1Var = e8Var.f22210k) == null) ? 0 : ((com.tencent.mm.pluginsdk.forward.m) w1Var).f178507e;
        }
        FinderItem finderItemA = FinderItem.Companion.a(this.f22688f, 16384);
        finderItemA.setEcSource(((zd2.v0) p8Var.c(zd2.v0.class)).S2);
        finderItemA.setShareScene(md2.k4.f304092a.d1());
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).Mc(mMActivity, userName, (tw4.h4) this.f22689g, finderItemA, new t9(p8Var));
        di5.a aVar = this.f22687e;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
