package wl0;

import android.hardware.Camera;
import ql0.y;
import vn.d1;

/* loaded from: classes13.dex */
public final class i implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f393346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d1 f393347e;

    public i(t tVar, d1 d1Var) {
        this.f393346d = tVar;
        this.f393347e = d1Var;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        t tVar = this.f393346d;
        y yVar = tVar.f384193g;
        if (yVar != null) {
            ((sl0.m) yVar).l("bufferUpdateFrame", new h(bArr, tVar, this.f393347e, null));
        }
    }
}
