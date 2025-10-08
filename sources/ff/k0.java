package ff;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePusher;

/* loaded from: classes8.dex */
public class k0 implements TXLivePusher.ITXSnapshotListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ze.f f228553b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f228554c;

    public k0(i0 i0Var, ze.f fVar) {
        this.f228554c = i0Var;
        this.f228553b = fVar;
    }

    @Override // com.tencent.rtmp.TXLivePusher.ITXSnapshotListener
    public void onSnapshot(Bitmap bitmap) {
        ze.f fVar = this.f228553b;
        if (fVar == null) {
            m2.e("MicroMsg.SameLayer.LivePusherPluginHandler", "operateSnapshot, invokeContext is null", null);
            return;
        }
        gf.c cVar = this.f228554c.f228512o;
        if (cVar != null) {
            ((p81.h) cVar).d(fVar, bitmap);
        }
    }
}
