package j81;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import java.util.HashMap;
import org.json.JSONObject;
import p41.a0;
import p41.d0;

/* loaded from: classes8.dex */
public class e implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ l f278510d;

    /* renamed from: e */
    public final /* synthetic */ a0 f278511e;

    /* renamed from: f */
    public final /* synthetic */ f f278512f;

    /* renamed from: g */
    public final /* synthetic */ g f278513g;

    public e(g gVar, l lVar, a0 a0Var, f fVar) {
        this.f278513g = gVar;
        this.f278510d = lVar;
        this.f278511e = a0Var;
        this.f278512f = fVar;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (i16 == 16) {
            l lVar = this.f278510d;
            a0 a0Var = this.f278511e;
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                p41.b.f324142a.f324143a = true;
                this.f278513g.F(lVar, a0Var, this.f278512f);
                return;
            }
            HashMap map = new HashMap();
            map.put("cameraId", Integer.valueOf(a0Var.getCameraId()));
            String string = new JSONObject(map).toString();
            d0 d0Var = new d0();
            d0Var.p(lVar);
            d0Var.r(string);
            d0Var.m();
            p41.b.f324142a.f324143a = false;
        }
    }
}
