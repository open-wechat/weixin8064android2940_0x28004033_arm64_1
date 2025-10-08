package gw0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes9.dex */
public class h implements d4 {

    /* renamed from: d */
    public final /* synthetic */ i f256533d;

    public h(i iVar) {
        this.f256533d = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        i iVar = this.f256533d;
        long jL = w6.l(iVar.f256538h);
        eo.k.c();
        String str = iVar.f256538h;
        int i16 = iVar.f256537g;
        boolean z16 = iVar.f256541n;
        if (jL - i16 < 3300 && !z16) {
            return true;
        }
        if (iVar.doScene(iVar.dispatcher(), iVar.f256534d) != -1) {
            return false;
        }
        iVar.f256536f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
        iVar.f256534d.onSceneEnd(3, -1, "doScene failed", iVar);
        return false;
    }
}
