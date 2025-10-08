package t42;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.nk;

/* loaded from: classes2.dex */
public final class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f360912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j3 f360913e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f360914f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f360915g;

    public f3(c75.s0 s0Var, j3 j3Var, ImageView imageView, View view) {
        this.f360912d = s0Var;
        this.f360913e = j3Var;
        this.f360914f = imageView;
        this.f360915g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c3 c3Var = j3.f361011x;
        c75.s0 s0Var = this.f360912d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iC = nk.c(s0Var.f20431e);
        int iB = c3Var.b(context);
        j3.f361012y[iB] = iC;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedJumperBubbleObserver", "[setNavigationBarHeight] index:" + iB + " navigationBarHeight:" + iC + ", translationY", null);
        ImageView imageView = this.f360914f;
        j3 j3Var = this.f360913e;
        j3.F(j3Var, s0Var, imageView, "showRedPacketCoverBg");
        j3Var.H(s0Var, this.f360915g, false, "showRedPacketCoverBg");
    }
}
