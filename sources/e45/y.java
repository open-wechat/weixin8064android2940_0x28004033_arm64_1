package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import com.tencent.mm.vfs.w6;
import nt0.s9;

/* loaded from: classes7.dex */
public final class y extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new lz4.c();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        qn4.c cVarK = ((lz4.c) O3()).k();
        return (cVarK == null || (xml = cVarK.toXml()) == null) ? "" : xml;
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d1) d05.z.f207384a.a(activity).a(d1.class)).L3(action);
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) throws Throwable {
        String str;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.o0 o0VarYa = c2.ya();
        i8 i8VarQ3 = Q3();
        i8 i8VarQ32 = Q3();
        String strI0 = i8VarQ32 != null ? i8VarQ32.I0() : null;
        String strE = "";
        if (strI0 == null) {
            strI0 = "";
        }
        byte[] bArrO = w6.O(o0VarYa.p3(i8VarQ3, strI0, true), 0, -1);
        rn0.q qVarN3 = N3();
        if (qVarN3 != null) {
            i8 i8VarQ33 = Q3();
            com.tencent.mm.pluginsdk.model.app.d dVarG = com.tencent.mm.pluginsdk.model.app.t0.g(qVarN3.f347459o);
            if (!x8.K0(qVarN3.f347503z)) {
                dVarG = com.tencent.mm.pluginsdk.model.app.t0.o(i8VarQ33, qVarN3.f347459o);
            }
            if (dVarG != null && (str = dVarG.field_fileFullPath) != null && !kotlin.jvm.internal.o.b(str, "")) {
                strE = com.tencent.mm.pluginsdk.model.app.t0.e(com.tencent.mm.pluginsdk.model.app.t0.j(), qVarN3.f347423f, qVarN3.f347455n);
                w6.c(dVarG.field_fileFullPath, strE);
                m2.j("MicroMsg.ForwardMusicTingUIC", "summerbig send old path[%s], title[%s] attachPath[%s]\uff0c finish[%b]", dVarG.field_fileFullPath, qVarN3.f347423f, strE, Boolean.valueOf(dVarG.y0()));
            }
            String str2 = strE;
            rn0.q qVarI = rn0.q.i(qVarN3);
            qVarI.f347471r = 3;
            String str3 = qVarN3.f347415d;
            String str4 = qVarN3.G;
            kotlin.jvm.internal.o.d(i8VarQ33);
            String strU = s9.u(i8VarQ33.G);
            lz4.c cVar = (lz4.c) O3();
            long j16 = cVar.getLong(cVar.f25376d + 0);
            lz4.c cVar2 = (lz4.c) O3();
            Object obj = com.tencent.mm.pluginsdk.model.app.t0.K(qVarI, str3, str4, toUser, str2, bArrO, "", "", strU, new g73.a(j16, cVar2.getString(cVar2.f25376d + 1))).second;
            if (obj != null) {
                MsgRetransmitUI.G6(toUser, (Long) obj);
            }
        }
    }
}
