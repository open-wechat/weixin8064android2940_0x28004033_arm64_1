package t42;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f361344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f361345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f361346f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f361347g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b52.h f361348h;

    public w5(c75.s0 s0Var, View view, String str, y42.l0 l0Var, b52.h hVar) {
        this.f361344d = s0Var;
        this.f361345e = view;
        this.f361346f = str;
        this.f361347g = l0Var;
        this.f361348h = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperBaseUIC$Companion$setViewExposedAndClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f361344d;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        boolean z16 = finderVideoLayout != null && finderVideoLayout.G();
        View view2 = this.f361345e;
        if (view2.getVisibility() != 8) {
            if (!(view2.getAlpha() == 0.0f) && !z16) {
                y42.l0 l0Var = this.f361347g;
                if (l0Var.C) {
                    this.f361348h.q(s0Var, view2, l0Var);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperBaseUIC$Companion$setViewExposedAndClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "[onClick] not visible, visibility:" + view2.getVisibility() + " alpha:" + view2.getVisibility() + " isInScaleMode:" + z16 + ", feedId=" + this.f361346f, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/component/FinderFeedJumperBaseUIC$Companion$setViewExposedAndClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
