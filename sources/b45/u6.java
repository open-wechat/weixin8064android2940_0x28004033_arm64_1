package b45;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d07;
import wq4.r07;

/* loaded from: classes7.dex */
public final class u6 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f12385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f12386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12388g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f12389h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f12390i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f12391m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h6 f12392n;

    public u6(LinkedList linkedList, com.tencent.mm.pluginsdk.model.app.m mVar, boolean z16, boolean z17, WXMediaMessage wXMediaMessage, int i16, String str, h6 h6Var) {
        this.f12385d = linkedList;
        this.f12386e = mVar;
        this.f12387f = z16;
        this.f12388g = z17;
        this.f12389h = wXMediaMessage;
        this.f12390i = i16;
        this.f12391m = str;
        this.f12392n = h6Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "sendSecretAppMsg getShareInfo callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.WxaAppGetShareInfoResponse");
        d07 d07Var = (d07) fVar;
        boolean z16 = this.f12388g;
        a7 a7Var = a7.f11973a;
        int i18 = 2;
        boolean z17 = this.f12387f;
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f12386e;
        LinkedList linkedList2 = this.f12385d;
        if (i16 == 0 && i17 == 0 && (linkedList = d07Var.f396950d) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "sendSecretAppMsg getShareInfo size = %d, toUserList size = %d", Integer.valueOf(linkedList.size()), Integer.valueOf(linkedList2.size()));
            int size = linkedList2.size();
            int i19 = 0;
            while (i19 < size) {
                r07 r07Var = i19 < linkedList.size() ? (r07) linkedList.get(i19) : new r07();
                rn0.q qVar = new rn0.q();
                String field_appId = mVar.field_appId;
                kotlin.jvm.internal.o.f(field_appId, "field_appId");
                if (!z17 && z16) {
                    field_appId = "";
                }
                qVar.f347415d = field_appId;
                qVar.G = mVar.field_appName;
                qVar.f347471r = i18;
                a7.a(a7Var, qVar, r07Var);
                com.tencent.mm.pluginsdk.model.app.t0.G(qVar, this.f12389h, (String) linkedList2.get(i19), null, this.f12390i, a7.i(a7Var, this.f12387f, this.f12391m, null, this.f12392n, 4, null));
                i19++;
                mVar = mVar;
                linkedList2 = linkedList2;
                i18 = 2;
                linkedList = linkedList;
            }
        } else {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String field_appId2 = mVar.field_appId;
                kotlin.jvm.internal.o.f(field_appId2, "field_appId");
                if (!z17 && z16) {
                    field_appId2 = "";
                }
                rn0.q qVar2 = new rn0.q();
                qVar2.f347415d = field_appId2;
                qVar2.G = mVar.field_appName;
                qVar2.f347471r = 2;
                a7.a(a7Var, qVar2, null);
                com.tencent.mm.pluginsdk.model.app.t0.G(qVar2, this.f12389h, str2, null, this.f12390i, a7.i(a7Var, this.f12387f, this.f12391m, null, this.f12392n, 4, null));
            }
        }
        return 0;
    }
}
