package ti1;

import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.plugin.zero.api.ILightPushService$VoipInviteInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f364697d;

    public h0(q0 q0Var) {
        this.f364697d = q0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? arrayList;
        q0 q0Var = this.f364697d;
        String[] strArrB = q0Var.fa().b();
        if (strArrB != null) {
            ArrayList arrayList2 = new ArrayList();
            for (String str : strArrB) {
                kotlin.jvm.internal.o.d(str);
                if (wk5.i0.w(str, "voip-invite-", false)) {
                    arrayList2.add(str);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(ILightPushService$VoipInviteInfo.a(q0Var.fa().j((String) it.next())));
            }
        } else {
            arrayList = ph5.p0.f327427d;
        }
        for (ILightPushService$VoipInviteInfo iLightPushService$VoipInviteInfo : arrayList) {
            long jCurrentTimeMillis = (System.currentTimeMillis() - iLightPushService$VoipInviteInfo.f178409f) / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            m2.s("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect leak: duringMin=" + jCurrentTimeMillis + ", id=" + iLightPushService$VoipInviteInfo.f178408e, null);
            if (jCurrentTimeMillis > 10) {
                String[] strArr = new String[3];
                strArr[0] = String.valueOf(jCurrentTimeMillis);
                strArr[1] = String.valueOf(iLightPushService$VoipInviteInfo.f178408e);
                strArr[2] = ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).sa() ? "1" : "0";
                zn.a.a(1, "voipInviteLeak", null, null, strArr);
                m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect clear last voipInviteInfo: " + iLightPushService$VoipInviteInfo.f178408e, null);
                q0Var.fa().remove("voip-invite-" + iLightPushService$VoipInviteInfo.f178408e);
            }
        }
    }
}
