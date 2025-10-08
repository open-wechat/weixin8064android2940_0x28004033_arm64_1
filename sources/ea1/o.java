package ea1;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.DyeingTemplateMsgReceiveEvent;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.msgsubscription.voice.PlayVoiceData;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import dl.i4;

/* loaded from: classes7.dex */
public final class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        boolean z16;
        boolean z17;
        DyeingTemplateMsgReceiveEvent event = (DyeingTemplateMsgReceiveEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        c cVar = c.f219970d;
        cVar.getClass();
        i4 i4Var = event.f51442g;
        String strGa = cVar.ga(i4Var.f213126a);
        boolean z18 = true;
        if (TextUtils.isEmpty(strGa)) {
            z16 = false;
        } else {
            d0.d(z9.f182649a, new PlayVoiceData(System.nanoTime(), strGa, 0), xw0.e.class, xw0.a.f427947d);
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.DyeingTemplateMsgHandler", "[DyeingTemplateMsgHandler] handSubscribeMsgVoiceBroadcast done", null);
        } else {
            e10.m mVarDa = cVar.da(i4Var.f213126a, i4Var.f213127b);
            if (mVarDa != null) {
                ((d10.i) ((e10.o) n0.c(e10.o.class))).fa(mVarDa);
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                m2.j("MicroMsg.DyeingTemplateMsgHandler", "[DyeingTemplateMsgHandler] handForceNotify done", null);
            } else {
                m2.j("MicroMsg.DyeingTemplateMsgHandler", "handle game force notify", null);
                e10.m mVarFa = cVar.fa(i4Var.f213128c, i4Var.f213127b);
                if (mVarFa != null) {
                    m2.j("MicroMsg.DyeingTemplateMsgHandler", "pre call force push service", null);
                    ((d10.i) ((e10.o) n0.c(e10.o.class))).fa(mVarFa);
                } else {
                    z18 = false;
                }
                if (z18) {
                    m2.j("MicroMsg.DyeingTemplateMsgHandler", "[DyeingTemplateMsgHandler] handGameForceNotify done", null);
                }
            }
        }
        return false;
    }
}
