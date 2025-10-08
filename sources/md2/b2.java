package md2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes.dex */
public final class b2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f303963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f303964f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f303965g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f303966h;

    public b2(kotlin.jvm.internal.h0 h0Var, BaseFinderFeed baseFinderFeed, Context context, kotlin.jvm.internal.h0 h0Var2, String str) {
        this.f303962d = h0Var;
        this.f303963e = baseFinderFeed;
        this.f303964f = context;
        this.f303965g = h0Var2;
        this.f303966h = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        qo4.w1 w1Var = (qo4.w1) this.f303962d.f292782d;
        if (w1Var != null) {
            kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).Fa((tw4.h4) menuItem, new a2(this.f303963e, this.f303962d, menuItem, this.f303964f, this.f303965g, this.f303966h));
        }
    }
}
