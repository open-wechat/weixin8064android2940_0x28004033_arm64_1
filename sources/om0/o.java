package om0;

import android.media.MediaFormat;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f320755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MediaFormat f320756e;

    public o(v vVar, MediaFormat mediaFormat) {
        this.f320755d = vVar;
        this.f320756e = mediaFormat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f320755d;
        di5.p pVar = vVar.f320810c;
        if (pVar != null) {
            pVar.invoke(this.f320756e, vVar);
        }
    }
}
