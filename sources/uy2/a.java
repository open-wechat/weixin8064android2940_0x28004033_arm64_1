package uy2;

import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f376877a;

    public a(c cVar) {
        this.f376877a = cVar;
    }

    @Override // com.tencent.mm.plugin.voip.model.b
    public int a(byte[] bArr, int i16) {
        if (!this.f376877a.f376882c) {
            return -1;
        }
        int iPlayCallback = r.ma().f387172a.playCallback(bArr, i16);
        if (iPlayCallback >= 0) {
            return 0;
        }
        m2.e("MicroMsg.IPCallAudioPlayer", "playCallback, error: %d", Integer.valueOf(iPlayCallback));
        return -1;
    }
}
