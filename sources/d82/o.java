package d82;

import ah0.v;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f209002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LiveVideoView f209003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f209004f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f209005g;

    public o(s sVar, LiveVideoView liveVideoView, di5.l lVar, di5.a aVar) {
        this.f209002d = sVar;
        this.f209003e = liveVideoView;
        this.f209004f = lVar;
        this.f209005g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f209002d;
        m2.j(sVar.f13022e, "switchInLiveRoom switch view success. #2", null);
        if (y72.e.f432722a.c()) {
            g82.a aVar = g82.a.f236748a;
            LiveVideoView view = this.f209003e;
            kotlin.jvm.internal.o.g(view, "view");
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view);
            }
            if (viewGroup != null) {
                viewGroup.addView(view);
            }
        }
        this.f209004f.invoke(Boolean.FALSE);
        boolean z16 = sVar.b().f432738k;
        di5.a aVar2 = this.f209005g;
        if (z16 && ((Boolean) aVar2.invoke()).booleanValue()) {
            sVar.p();
        } else {
            v.T(60L, new n(aVar2, sVar));
        }
        m2.j(sVar.f13022e, "switchInLiveRoom switch view success. #3", null);
    }
}
