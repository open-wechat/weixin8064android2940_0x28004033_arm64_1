package nn3;

import com.tencent.mm.plugin.scanner.model.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import rd5.t0;
import wq4.kh;

/* loaded from: classes10.dex */
public final class k implements r {

    /* renamed from: a */
    public final /* synthetic */ h0 f312869a;

    /* renamed from: b */
    public final /* synthetic */ h0 f312870b;

    /* renamed from: c */
    public final /* synthetic */ ArrayList f312871c;

    /* renamed from: d */
    public final /* synthetic */ c0 f312872d;

    /* renamed from: e */
    public final /* synthetic */ c0 f312873e;

    /* renamed from: f */
    public final /* synthetic */ long f312874f;

    /* renamed from: g */
    public final /* synthetic */ xm3.o f312875g;

    /* renamed from: h */
    public final /* synthetic */ s f312876h;

    /* renamed from: i */
    public final /* synthetic */ s f312877i;

    /* renamed from: j */
    public final /* synthetic */ z f312878j;

    public k(h0 h0Var, h0 h0Var2, ArrayList arrayList, c0 c0Var, c0 c0Var2, long j16, xm3.o oVar, s sVar, s sVar2, z zVar) {
        this.f312869a = h0Var;
        this.f312870b = h0Var2;
        this.f312871c = arrayList;
        this.f312872d = c0Var;
        this.f312873e = c0Var2;
        this.f312874f = j16;
        this.f312875g = oVar;
        this.f312876h = sVar;
        this.f312877i = sVar2;
        this.f312878j = zVar;
    }

    @Override // nn3.r
    public void a(t checkImageResult) {
        String str;
        boolean z16;
        String str2;
        kotlin.jvm.internal.o.g(checkImageResult, "checkImageResult");
        StringBuilder sb6 = new StringBuilder("getCDNImageInfoList-chat checkImageStatus result errType: ");
        sb6.append(checkImageResult.f312894c);
        sb6.append(", errCode: ");
        sb6.append(checkImageResult.f312895d);
        sb6.append(", reUploadInfo: ");
        kh khVar = checkImageResult.f312893b;
        if (khVar != null) {
            str = String.format("BizAiScanCdnImg fileId: %s, size: [%s, %s], cdn_src: %s, cdn_status: %s", Arrays.copyOf(new Object[]{khVar.f403116g, Integer.valueOf(khVar.f403114e), Integer.valueOf(khVar.f403115f), Integer.valueOf(khVar.f403113d), Integer.valueOf(khVar.f403118i)}, 5));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            str = null;
        }
        sb6.append(str);
        m2.j("MicroMsg.AiScanChatImageStrategy", sb6.toString(), null);
        int i16 = checkImageResult.f312894c;
        z zVar = this.f312878j;
        if (i16 != 0 || checkImageResult.f312895d != 0) {
            if (zVar != null) {
                ((on3.d) zVar).a(i16, checkImageResult.f312895d, checkImageResult.f312896e);
                return;
            }
            return;
        }
        kh khVar2 = checkImageResult.f312893b;
        h0 h0Var = this.f312869a;
        h0 h0Var2 = this.f312870b;
        ArrayList arrayList = this.f312871c;
        if (khVar2 != null) {
            kh khVar3 = (kh) h0Var.f292782d;
            if (khVar3 != null) {
                khVar3.f403118i = 2;
            }
            kh khVar4 = (kh) h0Var2.f292782d;
            if (khVar4 != null) {
                khVar4.f403118i = 2;
            }
            kotlin.jvm.internal.o.d(khVar2);
            arrayList.add(khVar2);
            z16 = true;
        } else {
            kh khVar5 = (kh) h0Var.f292782d;
            if (khVar5 != null) {
                khVar5.f403118i = 1;
            }
            kh khVar6 = (kh) h0Var2.f292782d;
            if (khVar6 != null) {
                khVar6.f403118i = 1;
            }
            z16 = false;
        }
        boolean z17 = this.f312872d.f292771d;
        xm3.o oVar = this.f312875g;
        if (z17) {
            kh khVar7 = (kh) h0Var2.f292782d;
            if (khVar7 != null) {
                arrayList.add(khVar7);
            }
            kh khVar8 = (kh) h0Var.f292782d;
            if (khVar8 != null) {
                khVar8.f403114e = 0;
                khVar8.f403115f = 0;
                arrayList.add(khVar8);
            }
        } else if (!this.f312873e.f292771d || z17) {
            kh khVar9 = (kh) h0Var2.f292782d;
            if (khVar9 != null) {
                arrayList.add(khVar9);
            }
        } else {
            m2.j("MicroMsg.AiScanChatImageStrategy", "getCDNImageInfoList-chat hasHd but hd not exist", null);
            s sVar = new s(this.f312874f, 1);
            m.a(sVar, oVar.f425342c, oVar.f425343d, 1);
            kh khVarA = sVar.a();
            khVarA.f403113d = 1;
            arrayList.add(khVarA);
            kh khVar10 = (kh) h0Var2.f292782d;
            if (khVar10 != null) {
                arrayList.add(khVar10);
            }
        }
        m2.j("MicroMsg.AiScanChatImageStrategy", "getCDNImageInfoList-chat checkImageStatus result reUpload: %s, list size: %s, request.pHash: %s, needPHash: %s", Boolean.valueOf(z16), Integer.valueOf(arrayList.size()), oVar.f425350k, Boolean.valueOf(oVar.f425351l));
        if (oVar.f425350k == null && oVar.f425351l) {
            s sVar2 = this.f312876h;
            if (w6.k(sVar2.f312886b)) {
                str2 = sVar2.f312886b;
            } else {
                s sVar3 = this.f312877i;
                str2 = w6.k(sVar3.f312886b) ? sVar3.f312886b : "";
            }
            if (str2.length() > 0) {
                oVar.f425350k = t1.f149705a.a(str2);
            }
        }
        if (zVar != null) {
            ((on3.d) zVar).b(arrayList);
        }
    }

    @Override // nn3.r
    public void b(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        z zVar = this.f312878j;
        if (zVar != null) {
            ((t0) t0.f344539d).B(new on3.a(((on3.d) zVar).f321115a, mediaId));
        }
    }
}
