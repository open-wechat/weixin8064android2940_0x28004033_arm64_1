package we2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import s65.q1;
import tw4.t4;
import wq4.al2;

/* loaded from: classes2.dex */
public final class y implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f391453d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f391454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f391455f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q1 f391456g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MegaVideoFlowLoader f391457h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f391458i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391459m;

    public y(String str, Context context, al2 al2Var, q1 q1Var, MegaVideoFlowLoader megaVideoFlowLoader, int i16, BaseFinderFeed baseFinderFeed) {
        this.f391453d = str;
        this.f391454e = context;
        this.f391455f = al2Var;
        this.f391456g = q1Var;
        this.f391457h = megaVideoFlowLoader;
        this.f391458i = i16;
        this.f391459m = baseFinderFeed;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            u0.f391426a.d(this.f391453d, this.f391454e, this.f391455f, this.f391456g, this.f391457h, this.f391458i, this.f391459m, false, true);
        }
    }
}
