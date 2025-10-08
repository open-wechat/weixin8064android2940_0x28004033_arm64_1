package rv2;

import java.util.HashSet;
import org.json.JSONException;

/* loaded from: classes12.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f349964d;

    /* renamed from: e */
    public final /* synthetic */ String f349965e;

    /* renamed from: f */
    public final /* synthetic */ String f349966f;

    /* renamed from: g */
    public final /* synthetic */ String f349967g;

    /* renamed from: h */
    public final /* synthetic */ int f349968h;

    /* renamed from: i */
    public final /* synthetic */ String f349969i;

    /* renamed from: m */
    public final /* synthetic */ u0 f349970m;

    public t0(u0 u0Var, boolean z16, String str, String str2, String str3, int i16, String str4) {
        this.f349970m = u0Var;
        this.f349964d = z16;
        this.f349965e = str;
        this.f349966f = str2;
        this.f349967g = str3;
        this.f349968h = i16;
        this.f349969i = str4;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        vt2.o1 o1Var;
        boolean z16 = this.f349964d;
        u0 u0Var = this.f349970m;
        if (z16) {
            v0 v0Var = u0Var.f349977a;
            v0Var.f349989f.add(this.f349965e);
            v0Var.f349990g.add(this.f349966f);
            v0Var.f349991h.add(this.f349967g);
        } else {
            vt2.o1 o1Var2 = u0Var.f349977a.f349988e;
            if (o1Var2 != null) {
                ((c03.m) o1Var2).a(false, this.f349968h, null, null, null, null);
                v0.b(u0Var.f349977a);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "upload list size : %d, hasPushAllUpload: %b", Integer.valueOf(((HashSet) u0Var.f349977a.f349985b).size()), Boolean.valueOf(u0Var.f349977a.f349987d));
        if (((HashSet) u0Var.f349977a.f349985b).isEmpty()) {
            v0 v0Var2 = u0Var.f349977a;
            if (!v0Var2.f349987d || (o1Var = v0Var2.f349988e) == null) {
                return;
            }
            ((c03.m) o1Var).a(true, this.f349968h, v0Var2.f349989f, v0Var2.f349990g, v0Var2.f349991h, this.f349969i);
            v0.b(u0Var.f349977a);
        }
    }
}
