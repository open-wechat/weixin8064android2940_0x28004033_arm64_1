package gw0;

import android.os.Message;
import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import rg0.j1;

/* loaded from: classes13.dex */
public class m extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f256558a;

    public m(p pVar) {
        this.f256558a = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws IllegalStateException, IOException {
        o oVar;
        int i16 = message.what;
        p pVar = this.f256558a;
        if (i16 == 2) {
            o oVar2 = pVar.f256569m;
            if (oVar2 != null) {
                VoiceSearchLayout voiceSearchLayout = ((iw0.n) oVar2).f273172a;
                VoiceSearchLayout.a(voiceSearchLayout);
                voiceSearchLayout.e(false, null);
                e4 e4Var = voiceSearchLayout.f67649s;
                if (e4Var != null) {
                    e4Var.d();
                    return;
                }
                return;
            }
            return;
        }
        if (i16 != 0) {
            if (i16 != 3 || (oVar = pVar.f256569m) == null) {
                return;
            }
            ((iw0.n) oVar).a(new String[0], -1L);
            return;
        }
        if (pVar.f256563d == 0) {
            j1.d().a(349, pVar);
        } else {
            j1.d().a(206, pVar);
        }
        if (pVar.f256563d != 0) {
            pVar.f256573q = new i(p.a(pVar), pVar.f256563d);
        } else if (pVar.f256568i) {
            pVar.f256573q = new k(p.a(pVar), 1);
        } else {
            pVar.f256573q = new k(p.a(pVar), 0);
        }
        j1.d().g(pVar.f256573q);
    }
}
