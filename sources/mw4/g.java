package mw4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a */
    public final AppCompatActivity f307409a;

    public g(AppCompatActivity activity, j uic) {
        o.g(activity, "activity");
        o.g(uic, "uic");
        this.f307409a = activity;
    }

    public static void b(g gVar, f fVar, nw4.d customCallback, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            fVar = null;
        }
        if ((i16 & 2) != 0) {
            customCallback = nw4.c.f314917a;
        }
        gVar.getClass();
        o.g(customCallback, "customCallback");
        d dVar = d.f307406a;
        AppCompatActivity activity = gVar.f307409a;
        o.g(activity, "activity");
        m2.j("MM.Transition", "onEnterActivityReady() called with: activity = " + activity, null);
        Objects.toString(activity.getWindow().getSharedElementEnterTransition());
        activity.getWindow().getSharedElementEnterTransition().addListener(new nw4.b(fVar, activity));
        activity.startPostponedEnterTransition();
    }

    public final void a(a aVar) {
        d dVar = d.f307406a;
        AppCompatActivity activity = this.f307409a;
        o.g(activity, "activity");
        m2.j("MM.Transition", "onEnterActivityOnCreate() called with: activity = " + activity, null);
        activity.postponeEnterTransition();
        dVar.b(activity, true, aVar);
        dVar.a(activity).f307401b = true;
        dVar.c(activity);
    }
}
