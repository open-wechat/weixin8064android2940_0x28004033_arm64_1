package b45;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d07;
import wq4.r07;

/* loaded from: classes7.dex */
public final class q6 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f12279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f12280e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12281f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f12282g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f12283h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WXMiniProgramObject f12284i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f12285m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12286n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f12287o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h6 f12288p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12289q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f12290r;

    public q6(LinkedList linkedList, com.tencent.mm.pluginsdk.model.app.m mVar, boolean z16, boolean z17, h21.b5 b5Var, WXMiniProgramObject wXMiniProgramObject, String str, int i16, WXMediaMessage wXMediaMessage, h6 h6Var, int i17, String str2) {
        this.f12279d = linkedList;
        this.f12280e = mVar;
        this.f12281f = z16;
        this.f12282g = z17;
        this.f12283h = b5Var;
        this.f12284i = wXMiniProgramObject;
        this.f12285m = str;
        this.f12286n = i16;
        this.f12287o = wXMediaMessage;
        this.f12288p = h6Var;
        this.f12289q = i17;
        this.f12290r = str2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        LinkedList linkedList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.WxaAppGetShareInfoResponse");
        d07 d07Var = (d07) fVar;
        h6 h6Var = this.f12288p;
        WXMediaMessage wXMediaMessage = this.f12287o;
        a7 a7Var = a7.f11973a;
        boolean z16 = this.f12282g;
        String str2 = this.f12285m;
        WXMiniProgramObject wXMiniProgramObject = this.f12284i;
        boolean z17 = this.f12281f;
        String str3 = "field_appId";
        int i18 = this.f12286n;
        h21.b5 b5Var = this.f12283h;
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f12280e;
        LinkedList linkedList2 = this.f12279d;
        if (i16 == 0 && i17 == 0 && (linkedList = d07Var.f396950d) != null) {
            if (linkedList == null) {
                linkedList = new LinkedList();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "get wxaAppShareInfoList size = %d, toUserList size = %d", Integer.valueOf(linkedList.size()), Integer.valueOf(linkedList2.size()));
            int size = linkedList2.size();
            int i19 = 0;
            while (i19 < size) {
                r07 r07Var = i19 < linkedList.size() ? (r07) linkedList.get(i19) : new r07();
                int i26 = size;
                rn0.q qVar = new rn0.q();
                LinkedList linkedList3 = linkedList;
                String str4 = mVar.field_appId;
                kotlin.jvm.internal.o.f(str4, str3);
                if (!z17 && z16) {
                    str4 = "";
                }
                qVar.f347415d = str4;
                qVar.f347434h2 = b5Var.field_appId;
                qVar.f347487v = b5Var.field_username;
                qVar.f347491w = b5Var.field_nickname;
                qVar.f347494w2 = wXMiniProgramObject.miniprogramType;
                qVar.G = mVar.field_appName;
                qVar.f347471r = 2;
                qVar.f347450l2 = r07Var.f408618e;
                qVar.f347446k2 = str2;
                qVar.f347438i2 = wXMiniProgramObject.withShareTicket ? 3 : 2;
                qVar.f347474r2 = i18;
                a7Var.f(qVar, wXMediaMessage);
                a7Var.b(b5Var, qVar, r07Var, h6Var);
                if (i18 != 0) {
                    qVar.f347462o2 = 1;
                }
                com.tencent.mm.pluginsdk.model.app.t0.G(qVar, this.f12287o, (String) linkedList2.get(i19), null, this.f12289q, a7.i(a7Var, this.f12281f, this.f12290r, null, this.f12288p, 4, null));
                i19++;
                size = i26;
                linkedList = linkedList3;
                str2 = str2;
                linkedList2 = linkedList2;
                i18 = i18;
                mVar = mVar;
                str3 = str3;
                z17 = z17;
                wXMiniProgramObject = wXMiniProgramObject;
            }
        } else {
            int i27 = i18;
            com.tencent.mm.pluginsdk.model.app.m mVar2 = mVar;
            String str5 = "field_appId";
            WXMiniProgramObject wXMiniProgramObject2 = wXMiniProgramObject;
            String str6 = str2;
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                String str7 = (String) it.next();
                com.tencent.mm.pluginsdk.model.app.m mVar3 = mVar2;
                String str8 = mVar3.field_appId;
                String str9 = str5;
                kotlin.jvm.internal.o.f(str8, str9);
                if (!z17 && z16) {
                    str8 = "";
                }
                rn0.q qVar2 = new rn0.q();
                qVar2.f347415d = str8;
                qVar2.f347434h2 = b5Var.field_appId;
                qVar2.f347487v = b5Var.field_username;
                qVar2.f347491w = b5Var.field_nickname;
                WXMiniProgramObject wXMiniProgramObject3 = wXMiniProgramObject2;
                qVar2.f347494w2 = wXMiniProgramObject3.miniprogramType;
                qVar2.G = mVar3.field_appName;
                qVar2.f347471r = 2;
                qVar2.f347446k2 = str6;
                qVar2.f347438i2 = wXMiniProgramObject3.withShareTicket ? 3 : 2;
                int i28 = i27;
                qVar2.f347474r2 = i28;
                a7Var.f(qVar2, wXMediaMessage);
                a7Var.b(b5Var, qVar2, null, h6Var);
                if (i28 != 0) {
                    qVar2.f347462o2 = 1;
                }
                str5 = str9;
                com.tencent.mm.pluginsdk.model.app.t0.G(qVar2, this.f12287o, str7, null, this.f12289q, a7.i(a7Var, this.f12281f, this.f12290r, null, this.f12288p, 4, null));
                it = it;
                mVar2 = mVar3;
                str6 = str6;
                wXMiniProgramObject2 = wXMiniProgramObject3;
                i27 = i28;
            }
        }
        return 0;
    }
}
