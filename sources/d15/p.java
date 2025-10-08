package d15;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f207531d;

    public p(v vVar) {
        this.f207531d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f207531d;
        if (vVar.f207554e) {
            return;
        }
        m2.j("ViewFluentPerformer", "fallback to exec completed. ", null);
        vVar.b(true);
    }
}
