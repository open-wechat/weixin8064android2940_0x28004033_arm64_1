package cn1;

import android.media.projection.MediaProjection;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class g extends MediaProjection.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f25389a;

    public g(o oVar) {
        this.f25389a = oVar;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        super.onStop();
        m2.j("MicroMsg.ScreenCastManager", "createMediaProjection callback onStop", null);
        this.f25389a.d();
    }
}
