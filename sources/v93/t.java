package v93;

import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class t implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f380427a;

    public t(i iVar) {
        this.f380427a = iVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "onPhoneCall state:%d", Integer.valueOf(i16));
        synchronized (this.f380427a.f380413y) {
            Iterator it = this.f380427a.f380413y.iterator();
            while (it.hasNext()) {
                v vVar = (v) ((w) it.next());
                vVar.getClass();
                if (i16 != 0) {
                    if (i16 == 1 || i16 == 2) {
                        d0 d0Var = (d0) vVar;
                        if (d0Var.i()) {
                            vVar.f380428a = true;
                            d0Var.pause();
                        }
                    }
                } else if (vVar.f380428a) {
                    vVar.f380428a = false;
                    ((d0) vVar).resume();
                }
            }
        }
    }
}
