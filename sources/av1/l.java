package av1;

import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9573d;

    public l(v vVar) {
        this.f9573d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f9573d;
        ((cv1.m) vVar.f9593c).b();
        u7.makeText(vVar.f9591a, R.string.bwb, 0).show();
        vVar.h();
    }
}
