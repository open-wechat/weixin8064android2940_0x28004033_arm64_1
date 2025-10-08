package gw0;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes10.dex */
public class j implements d4 {

    /* renamed from: d */
    public final /* synthetic */ k f256545d;

    public j(k kVar) {
        this.f256545d = kVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        k kVar = this.f256545d;
        long jL = w6.l(kVar.f256551i);
        eo.k.c();
        String str = kVar.f256551i;
        int i16 = kVar.f256550h;
        boolean z16 = kVar.f256549g;
        if (jL - i16 < 3300 && !z16) {
            return true;
        }
        if (kVar.doScene(kVar.dispatcher(), kVar.f256546d) != -1) {
            return false;
        }
        kVar.f256548f = eo.k.a() + CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
        kVar.f256546d.onSceneEnd(3, -1, "doScene failed", kVar);
        return false;
    }
}
