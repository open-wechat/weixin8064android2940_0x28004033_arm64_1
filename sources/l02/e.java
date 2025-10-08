package l02;

import bv4.n0;
import com.tencent.mm.autogen.events.FavDeleteEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.t9;

/* loaded from: classes9.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean zC;
        FavDeleteEvent favDeleteEvent = (FavDeleteEvent) iEvent;
        if (favDeleteEvent != null) {
            t9 t9Var = favDeleteEvent.f51583g;
            String str = t9Var.f214146a;
            if (x8.K0(str)) {
                m2.j("MicroMsg.offline.FavOfflineHelp", "deleteFavOffline url is null!", null);
            } else {
                n02.a aVarG0 = ((j02.e) n0.c(j02.e.class)).da().G0(str);
                if (aVarG0 == null) {
                    m2.j("MicroMsg.offline.FavOfflineHelp", "deleteFavOffline favOffline is null!", null);
                } else {
                    zC = m02.e.c(str, aVarG0.field_path, aVarG0.field_imgDirPath);
                    m2.j("FavDeleteEventIListener", "FavDeleteEvent url:%s result:%s", t9Var.f214146a, Boolean.valueOf(zC));
                }
            }
            zC = false;
            m2.j("FavDeleteEventIListener", "FavDeleteEvent url:%s result:%s", t9Var.f214146a, Boolean.valueOf(zC));
        }
        return false;
    }
}
