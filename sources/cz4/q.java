package cz4;

import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes4.dex */
public final class q implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207215d;

    public q(z zVar) {
        this.f207215d = zVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        yo.c cVar = (yo.c) obj;
        StringBuilder sb6 = new StringBuilder("initIdentifyObserver >> change type ");
        sb6.append(cVar);
        sb6.append(", ");
        sb6.append(Thread.currentThread());
        sb6.append(", ");
        z zVar = this.f207215d;
        sb6.append(zVar.f207300q);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiImageUIC", sb6.toString(), null);
        yo.c cVar2 = yo.c.f437948g;
        if (cVar == cVar2 && zVar.f207300q == yo.c.f437946e) {
            bz4.a aVar = bz4.a.f18829a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "setImageLoadingFinish before >> " + bz4.a.f18839k + ", " + bz4.a.f18840l, null);
            bz4.a.f18839k = System.currentTimeMillis();
            bz4.a.f18841m = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiReporter", "setImageLoadingFinish after >> " + bz4.a.f18839k + ", " + bz4.a.f18836h + ", " + bz4.a.f18831c, null);
            AppCompatActivity activity = zVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar2 = d05.z.f207384a;
            ((h0) zVar2.a(activity).a(h0.class)).G3(cVar2);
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
        }
        kotlin.jvm.internal.o.d(cVar);
        zVar.f207300q = cVar;
    }
}
