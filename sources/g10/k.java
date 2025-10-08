package g10;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.u0;
import com.tencent.mm.pluginsdk.model.app.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sendtowework.FileData;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.bc;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.chatting.jc;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.wework.api.IWWAPI;
import d90.k1;
import nt0.s9;
import rd5.t0;

/* loaded from: classes7.dex */
public final class k extends i10.i {

    /* renamed from: p, reason: collision with root package name */
    public final bn4.b f234953p;

    /* renamed from: q, reason: collision with root package name */
    public long f234954q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f234953p = new bn4.b();
    }

    @Override // i10.i
    public cn.a J3() {
        return new tx4.a();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        boolean z16;
        kotlin.jvm.internal.o.g(action, "action");
        if (this.f234954q > 0) {
            k1 k1Var = (k1) n0.c(k1.class);
            AppCompatActivity context = getActivity();
            String filePath = ((tx4.a) O3()).getFilePath();
            Long lValueOf = Long.valueOf(this.f234954q);
            bn4.b bVar = this.f234953p;
            FileData fileData = new FileData(filePath, lValueOf, bVar.getString(bVar.f437858d + 2));
            ((bc) ((k1) n0.c(k1.class))).getClass();
            IWWAPI.WWAppType wWAppTypeD = dc.d(action.f428831b);
            ((bc) k1Var).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            try {
                dc.m(context, fileData, wWAppTypeD);
                z16 = true;
            } catch (jc unused) {
                z16 = false;
            }
            if (z16) {
                return true;
            }
            r1 r1Var = new r1(getActivity());
            r1Var.g(getActivity().getString(R.string.nad));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
        } else {
            r1 r1Var2 = new r1(getActivity());
            r1Var2.g(getActivity().getString(R.string.nae));
            r1Var2.a(true);
            r1Var2.l(null);
            r1Var2.o();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        if ((r0 != null ? r0.getLong(r0.f437857d + 0) : 0) > 26214400) goto L30;
     */
    @Override // i10.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g10.k.V3(java.lang.String):void");
    }

    public final void W3(String toUser, String signature) {
        String xml;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(signature, "signature");
        bv4.m mVarC = n0.c(hs.a0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qn4.c cVarK = ((tx4.a) O3()).k();
        if (cVarK == null || (xml = cVarK.toXml()) == null) {
            xml = "";
        }
        bn4.b appMsg = this.f234953p;
        String filePath = ((tx4.a) O3()).getFilePath();
        String sessionId = ((tx4.a) O3()).getSessionId();
        i8 i8VarQ3 = Q3();
        String strU = s9.u(i8VarQ3 != null ? i8VarQ3.G : null);
        tx4.a aVar = (tx4.a) O3();
        long j16 = aVar.getLong(aVar.f25376d + 0);
        tx4.a aVar2 = (tx4.a) O3();
        String string = aVar2.getString(aVar2.f25376d + 1);
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        String str = v0.f178873a;
        rn0.q qVarU = rn0.q.u(xml);
        if (qVarU == null) {
            m2.e("MicroMsg.AppMsgLogicKt", "sendAppMsgKt parse content error, ".concat(xml), null);
        }
        String xml2 = appMsg.toXml();
        if (!kotlin.jvm.internal.o.b(v0.f178873a, xml2)) {
            v0.f178873a = xml2;
            ((t0) t0.f344539d).h(new u0(xml2, qVarU), "check_appmsg_field");
        }
        com.tencent.mm.pluginsdk.model.app.t0.L(qVarU, "", "", toUser, filePath, null, sessionId, signature, strU, new g73.a(j16, string), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateAfter(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g10.k.onCreateAfter(android.os.Bundle):void");
    }
}
