package y61;

import android.os.IInterface;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.report.service.g0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c extends com.tencent.mm.plugin.appbrand.jsapi.f {

    /* renamed from: h */
    public static String f430170h;

    /* renamed from: g */
    public String f430171g = null;

    /* JADX WARN: Removed duplicated region for block: B:172:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0189 A[PHI: r7
  0x0189: PHI (r7v16 org.json.JSONObject) = (r7v0 org.json.JSONObject), (r7v7 org.json.JSONObject) binds: [B:200:0x0187, B:270:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01c3 A[LOOP:1: B:203:0x018e->B:220:0x01c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x021a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01c0 A[SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r20, org.json.JSONObject r21, int r22) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y61.c.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    public abstract void C(c0 c0Var, int i16, IInterface iInterface, JSONObject jSONObject);

    public void D(int i16, int i17, String str) {
        g0.INSTANCE.c(22506, this.f430171g, Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}
