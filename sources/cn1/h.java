package cn1;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;

/* loaded from: classes11.dex */
public final class h implements n3 {

    /* renamed from: d */
    public final /* synthetic */ o f25390d;

    public h(o oVar) {
        this.f25390d = oVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        Integer num;
        kotlin.jvm.internal.o.g(it, "it");
        Bundle data = it.getData();
        if (data != null) {
            byte b16 = data.getByte("data_type");
            byte[] byteArray = data.getByteArray("data_data");
            if (!(byteArray != null)) {
                byteArray = null;
            }
            if (byteArray != null) {
                o oVar = this.f25390d;
                if (b16 == 1) {
                    m2.j("MicroMsg.ScreenCastManager", "onVideoFrame Ready", null);
                    fn1.c cVar = oVar.f25417q;
                    if (cVar != null) {
                        Integer numValueOf = Integer.valueOf(cVar.b(b16, byteArray, (byte) 0));
                        num = numValueOf.intValue() != 0 ? numValueOf : null;
                        if (num != null) {
                            num.intValue();
                            gn1.c cVar2 = gn1.c.f254670m;
                            oVar.f25418r = cVar2;
                            di5.l lVar = oVar.f25419s;
                            if (lVar != null) {
                                lVar.invoke(cVar2);
                            }
                        }
                    }
                } else if (b16 == 2) {
                    m2.j("MicroMsg.ScreenCastManager", "onAudioFrame Ready", null);
                    fn1.c cVar3 = oVar.f25417q;
                    if (cVar3 != null) {
                        Integer numValueOf2 = Integer.valueOf(cVar3.b(b16, byteArray, (byte) 0));
                        num = numValueOf2.intValue() != 0 ? numValueOf2 : null;
                        if (num != null) {
                            num.intValue();
                            gn1.c cVar4 = gn1.c.f254670m;
                            oVar.f25418r = cVar4;
                            di5.l lVar2 = oVar.f25419s;
                            if (lVar2 != null) {
                                lVar2.invoke(cVar4);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
