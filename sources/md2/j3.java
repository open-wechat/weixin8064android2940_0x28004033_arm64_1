package md2;

import android.view.View;
import java.util.ArrayList;
import wq4.zx2;

/* loaded from: classes.dex */
public final class j3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f304076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.w2 f304077e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zx2 f304078f;

    public j3(kotlin.jvm.internal.c0 c0Var, com.tencent.mm.plugin.finder.view.w2 w2Var, zx2 zx2Var) {
        this.f304076d = c0Var;
        this.f304077e = w2Var;
        this.f304078f = zx2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$showGamePermissionBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f304076d.f292771d = true;
        this.f304077e.h();
        k4 k4Var = k4.f304092a;
        String string = this.f304078f.getString(0);
        if (string == null) {
            string = "";
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_RANK_PERMISSION_SHOW_STRING_SYNC;
        String str = r2VarD.v(y2Var, "") + ',' + string;
        rg0.j1.u().d().x(y2Var, str);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "appendAppid result " + str, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/utils/FinderLiveUtil$showGamePermissionBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
