package x51;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import ia1.c0;
import ia1.e0;
import ia1.g0;
import ia1.h0;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a implements c0 {

    /* renamed from: a */
    public JSONObject f420043a;

    /* renamed from: b */
    public final /* synthetic */ String f420044b;

    /* renamed from: c */
    public final /* synthetic */ String f420045c;

    /* renamed from: d */
    public final /* synthetic */ l f420046d;

    /* renamed from: e */
    public final /* synthetic */ c f420047e;

    public a(c cVar, String str, String str2, l lVar) {
        this.f420047e = cVar;
        this.f420044b = str;
        this.f420045c = str2;
        this.f420046d = lVar;
    }

    public void a(int i16, String str, int i17) {
        boolean z16;
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        String str2 = this.f420044b;
        m2.j("MicroMsg.BaseCreateUploadTask", "onUploadResult uploadTaskId:%s, filePath:%s, result:%s, errMsg:%d, errno:%d", str2, this.f420045c, str, numValueOf, numValueOf2);
        c cVar = this.f420047e;
        cVar.getClass();
        AtomicInteger atomicInteger = h0.f268750b;
        h0 h0Var = g0.f268748a;
        l lVar = this.f420046d;
        e0 e0VarA = h0Var.a(lVar.getAppId());
        if (e0VarA == null || !e0VarA.f268734h.contains(str2)) {
            z16 = false;
        } else {
            m2.j("MicroMsg.BaseCreateUploadTask", "upload abort %s", str2);
            z16 = true;
        }
        if (z16) {
            return;
        }
        cVar.b(lVar, str2, str, i17);
    }
}
