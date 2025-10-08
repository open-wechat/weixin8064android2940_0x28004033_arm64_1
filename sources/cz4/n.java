package cz4;

import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(z zVar) {
        super(0);
        this.f207194d = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        bz4.a aVar = bz4.a.f18829a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "setImageIsAllIdentified: " + bz4.a.f18840l, null);
        bz4.a.f18840l = true;
        z zVar = this.f207194d;
        AppCompatActivity activity = zVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar2 = d05.z.f207384a;
        ((h0) zVar2.a(activity).a(h0.class)).G3(yo.c.f437948g);
        AppCompatActivity activity2 = zVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        v2 v2Var = (v2) zVar2.a(activity2).a(v2.class);
        v2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "setImageTabToShowDone", null);
        if (!v2Var.f207271w) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiTabViewUIC", "setImageTabToShowDone >> when done is no query", null);
            ProgressBar progressBar = v2Var.f207261m;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
