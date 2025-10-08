package df;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLivePlayer;

/* loaded from: classes8.dex */
public class m implements TXLivePlayer.ITXSnapshotListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ze.f f210887a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f210888b;

    public m(b bVar, ze.f fVar) {
        this.f210888b = bVar;
        this.f210887a = fVar;
    }

    @Override // com.tencent.rtmp.TXLivePlayer.ITXSnapshotListener
    public void onSnapshot(Bitmap bitmap) {
        ze.f fVar = this.f210887a;
        if (fVar == null) {
            m2.e("MicroMsg.SameLayer.LivePlayerPluginHandler", "operateSnapshot, invokeContext is null", null);
            return;
        }
        ef.a aVar = this.f210888b.f210836o;
        if (aVar != null) {
            ((m81.e) aVar).c(fVar, bitmap);
        }
    }
}
