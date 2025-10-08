package ml4;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.autogen.events.FavNoteSaveEvent;
import com.tencent.mm.autogen.events.NotifyWNNoteOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zl;
import rg0.j1;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class h0 extends com.tencent.mm.sdk.event.n {
    public h0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws ClassNotFoundException {
        long j16;
        String string;
        String string2;
        long j17;
        bm0 bm0Var;
        NotifyWNNoteOperationEvent notifyWNNoteOperationEvent = (NotifyWNNoteOperationEvent) iEvent;
        zl zlVar = notifyWNNoteOperationEvent.f51900g;
        int i16 = zlVar.f214749a;
        if (i16 == 0) {
            ((ol4.f) ol4.f.aa()).f320551d.p(notifyWNNoteOperationEvent);
            return false;
        }
        if (i16 != 2) {
            if (i16 == 12) {
                new FavNoteSaveEvent(null).e();
                return false;
            }
            if (i16 != 9) {
                if (i16 != 10) {
                    return false;
                }
                ol4.k.h(zlVar.field_localId, zlVar.f214758j);
                return false;
            }
            m2.j("MicroMsg.NotifyWNNoteOperationListener", "do OPEN_NOTE_FROM_ADD", null);
            ol4.o oVar = new ol4.o();
            oVar.f320566p = nl4.f.x2(notifyWNNoteOperationEvent.f51900g);
            oVar.f320567q = 1;
            oVar.f320579u = notifyWNNoteOperationEvent.f51900g.field_localId;
            oVar.f320562i.f320570b = 1;
            ((ol4.f) ol4.f.aa()).f320551d = oVar;
            Context context = notifyWNNoteOperationEvent.f51900g.f214752d;
            oVar.f320564n = true;
            oVar.s(context, 2);
            return false;
        }
        new FavNoteSaveEvent(null).e();
        ol4.o oVar2 = new ol4.o();
        oVar2.f320566p = nl4.f.x2(notifyWNNoteOperationEvent.f51900g);
        oVar2.f320567q = 1;
        ((ol4.f) ol4.f.aa()).f320551d = oVar2;
        int i17 = notifyWNNoteOperationEvent.f51900g.f214759k;
        String str = "";
        ol4.i iVar = oVar2.f320562i;
        if (i17 == 4) {
            m2.j("MicroMsg.NotifyWNNoteOperationListener", "do OPEN_NOTE_FROM_SNS", null);
            iVar.f320570b = 4;
            zl zlVar2 = notifyWNNoteOperationEvent.f51900g;
            Context context2 = zlVar2.f214752d;
            tl0 tl0Var = zlVar2.field_favProto;
            Bundle bundle = zlVar2.f214756h;
            boolean z16 = zlVar2.f214760l;
            if (bundle != null) {
                String string3 = bundle.getString("noteauthor", "");
                string = bundle.getString("noteeditor", "");
                j16 = bundle.getLong("edittime", 0L);
                oVar2.f320580v = bundle.getString("snslocalid");
                oVar2.f320581w = bundle.getString("notexml", "");
                oVar2.I = bundle.getByteArray("key_multi_task_common_info");
                oVar2.G = bundle.getString("snsthumbpath", "");
                oVar2.H = bundle.getString("snsnotelinkxml", "");
                oVar2.f320582x = bundle.getBoolean("openFormFloatBall", false);
                oVar2.K = bundle.getString("serverMsgID");
                oVar2.L = bundle.getString("geta8key_username");
                str = string3;
            } else {
                j16 = 0;
                string = "";
            }
            oVar2.f320579u = System.currentTimeMillis();
            oVar2.f320584z = z16;
            oVar2.f320564n = false;
            oVar2.C = str + ";" + string + ";" + j16;
            oVar2.s(context2, 4);
            j1.e().j(new ol4.l(oVar2, tl0Var));
            return false;
        }
        if (i17 == 6) {
            m2.j("MicroMsg.NotifyWNNoteOperationListener", "OPEN_NOTE_FROM_FAV, actual from MsgRecord.", null);
            iVar.f320570b = 5;
            Bundle bundle2 = notifyWNNoteOperationEvent.f51900g.f214756h;
            if (bundle2 != null) {
                String string4 = bundle2.getString("noteauthor", "");
                string2 = bundle2.getString("noteeditor", "");
                j17 = bundle2.getLong("edittime", 0L);
                oVar2.f320582x = bundle2.getBoolean("openFormFloatBall", false);
                oVar2.f320581w = bundle2.getString("notexml", "");
                oVar2.I = bundle2.getByteArray("key_multi_task_common_info");
                str = string4;
            } else {
                string2 = "";
                j17 = 0;
            }
            zl zlVar3 = notifyWNNoteOperationEvent.f51900g;
            oVar2.f320579u = zlVar3.field_localId;
            oVar2.f320584z = zlVar3.f214760l;
            oVar2.f320564n = false;
            oVar2.C = str + ";" + string2 + ";" + j17;
            oVar2.s(notifyWNNoteOperationEvent.f51900g.f214752d, 5);
            j1.e().j(new ol4.m(oVar2, notifyWNNoteOperationEvent));
            return false;
        }
        m2.j("MicroMsg.NotifyWNNoteOperationListener", "do OPEN_NOTE_FROM_FAV", null);
        iVar.f320570b = 1;
        zl zlVar4 = notifyWNNoteOperationEvent.f51900g;
        boolean z17 = zlVar4.f214759k == 5;
        tl0 tl0Var2 = zlVar4.field_favProto;
        if (tl0Var2 != null && (bm0Var = tl0Var2.f410836d) != null) {
            oVar2.D = bm0Var.f395703d;
        }
        Bundle bundle3 = zlVar4.f214756h;
        if (bundle3 != null) {
            oVar2.E = bundle3.getLong("edittime", 0L);
            oVar2.f320582x = notifyWNNoteOperationEvent.f51900g.f214756h.getBoolean("openFormFloatBall", false);
            oVar2.I = notifyWNNoteOperationEvent.f51900g.f214756h.getByteArray("key_multi_task_common_info");
        }
        if (!z17) {
            zl zlVar5 = notifyWNNoteOperationEvent.f51900g;
            long j18 = zlVar5.field_localId;
            Context context3 = zlVar5.f214752d;
            String str2 = zlVar5.f214750b;
            Boolean boolValueOf = Boolean.valueOf(zlVar5.f214760l);
            zl zlVar6 = notifyWNNoteOperationEvent.f51900g;
            oVar2.u(j18, context3, str2, boolValueOf, zlVar6.f214751c, 0, zlVar6.f214761m, null, oVar2.I, oVar2.f320582x);
            return false;
        }
        oVar2.f320578J = true;
        zl zlVar7 = notifyWNNoteOperationEvent.f51900g;
        long j19 = zlVar7.field_localId;
        Context context4 = zlVar7.f214752d;
        String str3 = zlVar7.f214750b;
        Boolean boolValueOf2 = Boolean.valueOf(zlVar7.f214760l);
        zl zlVar8 = notifyWNNoteOperationEvent.f51900g;
        oVar2.t(j19, context4, str3, boolValueOf2, 0, 0, zlVar8.f214761m, zlVar8.field_favProto, oVar2.I);
        return false;
    }
}
