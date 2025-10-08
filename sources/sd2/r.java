package sd2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;
import com.tencent.mm.sdk.platformtools.a3;
import ei0.j1;
import org.json.JSONException;
import zd2.v0;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public FinderLiveMiniView f354897a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f354899c;

    /* renamed from: b, reason: collision with root package name */
    public final t f354898b = new t();

    /* renamed from: d, reason: collision with root package name */
    public final h f354900d = new h(this);

    /* renamed from: e, reason: collision with root package name */
    public final View.OnClickListener f354901e = new k(this);

    /* renamed from: f, reason: collision with root package name */
    public final View.OnClickListener f354902f = new l(this);

    /* renamed from: g, reason: collision with root package name */
    public final j1 f354903g = new m(this);

    public static final /* synthetic */ String a(r rVar) {
        rVar.getClass();
        return "Finder.FinderLiveMiniWindowManager";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(sd2.r r10) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sd2.r.b(sd2.r):boolean");
    }

    public static void e(r rVar, View view, boolean z16, long j16, Context context, Intent intent, int i16, Object obj) throws JSONException {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i16 & 4) != 0) {
            j16 = 0;
        }
        long j17 = j16;
        if ((i16 & 8) != 0) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        Context context2 = context;
        if ((i16 & 16) != 0) {
            intent = new Intent();
        }
        rVar.d(view, z17, j17, context2, intent);
    }

    public final FinderLiveMiniView c(tb2.e liveData, boolean z16) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderLiveMiniView finderLiveMiniView = new FinderLiveMiniView(context, null, 0, 6, null);
        this.f354897a = finderLiveMiniView;
        finderLiveMiniView.setupClickListener(this.f354900d);
        FinderLiveMiniView finderLiveMiniView2 = this.f354897a;
        if (finderLiveMiniView2 != null) {
            finderLiveMiniView2.k(((v0) liveData.a(v0.class)).f444185n, ((v0) liveData.a(v0.class)).h4(), z16, false);
        }
        return finderLiveMiniView;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.view.View r21, boolean r22, long r23, android.content.Context r25, android.content.Intent r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sd2.r.d(android.view.View, boolean, long, android.content.Context, android.content.Intent):void");
    }
}
