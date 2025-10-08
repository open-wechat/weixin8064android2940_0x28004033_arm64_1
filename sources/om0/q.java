package om0;

import android.media.MediaFormat;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f320761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaFormat f320762e;

    public q(v vVar, MediaFormat mediaFormat) {
        this.f320761d = vVar;
        this.f320762e = mediaFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f320761d;
        di5.p pVar = vVar.f320810c;
        if (pVar != null) {
            pVar.invoke(this.f320762e, vVar);
        }
    }
}
