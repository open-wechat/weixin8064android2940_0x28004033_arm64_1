package bq2;

import com.tencent.mm.plugin.fingerprint.faceid.auth.FrameAnimatorImageView;

/* loaded from: classes12.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f17377d;

    public b(FrameAnimatorImageView frameAnimatorImageView, c cVar) {
        this.f17377d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17377d.onStop();
    }
}
