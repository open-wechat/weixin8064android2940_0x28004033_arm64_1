package y31;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.HashMap;
import lb1.j2;
import org.json.JSONException;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f428977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a41.d f428978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p5 f428979f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f428980g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e65.b f428981h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j2 j2Var, a41.d dVar, p5 p5Var, i iVar, e65.b bVar) {
        super(1);
        this.f428977d = j2Var;
        this.f428978e = dVar;
        this.f428979f = p5Var;
        this.f428980g = iVar;
        this.f428981h = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        vi5 vi5Var;
        PhoneItem phoneItem = (PhoneItem) obj;
        kotlin.jvm.internal.o.g(phoneItem, "phoneItem");
        phoneItem.toString();
        j2 j2Var = this.f428977d;
        a41.d dVar = this.f428978e;
        if (j2Var != null) {
            j2Var.f297172d++;
        }
        boolean z16 = phoneItem.f82307i;
        p5 p5Var = this.f428979f;
        e65.b bVar = this.f428981h;
        if (z16) {
            g0 g0Var = new g0(phoneItem, j2Var, p5Var, bVar);
            String appId = p5Var.getAppId();
            kotlin.jvm.internal.o.f(appId, "getAppId(...)");
            ib1.i0 i0VarZ = dVar.z(p5Var, appId, j2Var, phoneItem, g0Var);
            if (i0VarZ != null) {
                i0VarZ.l(p5Var);
            } else {
                lb1.g0 g0VarA = lb1.l1.f297216a.a();
                Context f139119d = p5Var.getF139119d();
                kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
                String appId2 = p5Var.getAppId();
                kotlin.jvm.internal.o.f(appId2, "getAppId(...)");
                i iVar = this.f428980g;
                String str = (iVar == null || (vi5Var = iVar.f428982a) == null) ? null : vi5Var.f412560g;
                if (str == null) {
                    str = "";
                }
                g0VarA.Z3(f139119d, appId2, str, j2Var, phoneItem, g0Var);
            }
        } else {
            if (phoneItem.f82309n) {
                if (j2Var != null) {
                    j2Var.f297175g++;
                }
            } else if (j2Var != null) {
                j2Var.f297176h++;
            }
            String appId3 = p5Var.getAppId();
            kotlin.jvm.internal.o.f(appId3, "getAppId(...)");
            j2Var.getClass();
            j2Var.A = appId3;
            String strA = z2.a(z2.a(phoneItem.f82302d));
            kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
            j2Var.B = strA;
            com.tencent.mm.plugin.appbrand.jsapi.i0 i0Var = new com.tencent.mm.plugin.appbrand.jsapi.i0("ok", new Object[0]);
            HashMap map = new HashMap();
            map.put("encryptedData", phoneItem.f82304f);
            map.put("iv", phoneItem.f82305g);
            map.put("cloud_id", phoneItem.f82306h);
            map.put("data", phoneItem.f82311p);
            i0Var.a(map);
            bVar.c(i0Var);
            lb1.o0.f297233a.e(phoneItem);
        }
        return oh5.f0.f319900a;
    }
}
