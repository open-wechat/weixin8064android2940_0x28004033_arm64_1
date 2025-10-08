package uv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.r1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import rg0.j1;

/* loaded from: classes8.dex */
public class h implements u0 {

    /* renamed from: f, reason: collision with root package name */
    public static final rj.j f376215f = new rj.l(5);

    /* renamed from: g, reason: collision with root package name */
    public static int f376216g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static h f376217h;

    /* renamed from: d, reason: collision with root package name */
    public boolean f376218d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f376219e = 3;

    public static int a(String str) {
        if (str == null || str.length() == 0) {
            return 5;
        }
        str.startsWith("single");
        int i16 = str.startsWith("chatroom") ? 7 : 5;
        if (str.startsWith("app")) {
            return 8;
        }
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if ((n1Var instanceof r1) && ((r1) n1Var).w() == 9 && n1Var.getType() == 159) {
            if (i16 == 0 && i17 == 0) {
                j1.i();
                j1.u().d().w(81944, Long.valueOf(x8.i1()));
            } else {
                int i18 = this.f376219e - 1;
                this.f376219e = i18;
                if (i18 < 0) {
                    j1.i();
                    r2 r2VarD = j1.u().d();
                    boolean z16 = x8.f182599a;
                    r2VarD.w(81944, Long.valueOf(((System.currentTimeMillis() - 86400000) + 3600000) / 1000));
                    this.f376219e = 3;
                }
            }
            this.f376218d = false;
            j1.d().s(e0.CTRL_INDEX, this);
        }
    }
}
