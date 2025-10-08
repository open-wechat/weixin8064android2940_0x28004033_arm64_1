package pz4;

import android.text.TextUtils;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.storage.i8;
import nt0.e2;
import rg0.j1;
import rj1.c1;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f331981d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f331982e;

    /* renamed from: f */
    public final /* synthetic */ i8 f331983f;

    /* renamed from: g */
    public final /* synthetic */ qn4.c f331984g;

    public j(String str, nx4.c cVar, i8 i8Var, qn4.c cVar2) {
        this.f331981d = str;
        this.f331982e = cVar;
        this.f331983f = i8Var;
        this.f331984g = cVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        ym4.f fVar;
        String str = this.f331981d;
        nx4.c context = this.f331982e;
        i8 msgInfo = this.f331983f;
        qn4.c commonMsg = this.f331984g;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(commonMsg, "commonMsg");
        bn4.b bVarM = commonMsg.m();
        if (bVarM == null || (string = bVarM.getString(bVarM.f17155e + 2)) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        long createTime = msgInfo.getCreateTime();
        String strV = context.v();
        int iA = e2.a(str, strV);
        bn4.b bVarM2 = commonMsg.m();
        int iR = (bVarM2 == null || (fVar = (ym4.f) bVarM2.getCustom(bVarM2.f17155e + 25)) == null) ? -1 : fVar.r();
        sj1.u uVar = (sj1.u) j1.s(sj1.u.class);
        bn4.b bVarM3 = commonMsg.m();
        if (bVarM3 == null || (string2 = bVarM3.getString(bVarM3.f17155e + 2)) == null) {
            string2 = "";
        }
        bn4.b bVarM4 = commonMsg.m();
        ((rj1.f0) uVar).c(string2, iR, 1, bVarM4 != null ? bVarM4.getString(bVarM4.f17155e + 11) : null, Long.valueOf(msgInfo.P0()), strV, Integer.valueOf(iA), str, Long.valueOf(createTime), Long.valueOf(((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).g(strV)));
        sj1.f0 f0Var = (sj1.f0) j1.s(sj1.f0.class);
        bn4.b bVarM5 = commonMsg.m();
        String str2 = (bVarM5 == null || (string6 = bVarM5.getString(bVarM5.f17155e + 2)) == null) ? "" : string6;
        bn4.b bVarM6 = commonMsg.m();
        String str3 = (bVarM6 == null || (string5 = bVarM6.getString(bVarM6.f437858d + 0)) == null) ? "" : string5;
        bn4.b bVarM7 = commonMsg.m();
        String str4 = (bVarM7 == null || (string4 = bVarM7.getString(bVarM7.f437858d + 2)) == null) ? "" : string4;
        bn4.b bVarM8 = commonMsg.m();
        ((c1) f0Var).e(str2, 1, str3, str4, (bVarM8 == null || (string3 = bVarM8.getString(bVarM8.f437858d + 3)) == null) ? "" : string3, context.B() ? "groupmessage" : "singlemessage", 2);
        hx4.g gVar = (hx4.g) context.f315255c.a(hx4.g.class);
        if (gVar != null) {
            com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) gVar;
            if (aVar.B || iR == -1) {
                return;
            }
            ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
            if (p1.e(23)) {
                aVar.B = true;
                ((rd5.t0) rd5.t0.f344539d).B(new i(1));
            }
        }
    }
}
