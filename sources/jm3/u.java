package jm3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.ui.gk;

/* loaded from: classes9.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final MMAnimateView f281347a;

    /* renamed from: b, reason: collision with root package name */
    public int f281348b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f281349c;

    /* renamed from: d, reason: collision with root package name */
    public cm3.i f281350d;

    public u(MMAnimateView iconIv) {
        kotlin.jvm.internal.o.g(iconIv, "iconIv");
        this.f281347a = iconIv;
        this.f281348b = R.raw.icons_filled_ringing;
        Context context = iconIv.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f281349c = context;
    }

    public final void a(boolean z16) {
        int i16 = this.f281348b;
        Context context = this.f281349c;
        this.f281347a.setImageDrawable(gk.e(context, i16, context.getResources().getColor(z16 ? R.color.FG_0 : R.color.FG_4)));
    }
}
