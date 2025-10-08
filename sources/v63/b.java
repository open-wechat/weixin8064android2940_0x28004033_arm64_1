package v63;

import android.app.ActivityManager;
import android.graphics.Point;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.List;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: J */
    public static b f379320J;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public long F;
    public long G;
    public int H;

    /* renamed from: c */
    public int f379323c;

    /* renamed from: d */
    public int f379324d;

    /* renamed from: e */
    public String f379325e;

    /* renamed from: f */
    public int f379326f;

    /* renamed from: g */
    public int f379327g;

    /* renamed from: h */
    public String f379328h;

    /* renamed from: i */
    public String f379329i;

    /* renamed from: j */
    public String f379330j;

    /* renamed from: k */
    public String f379331k;

    /* renamed from: l */
    public int f379332l;

    /* renamed from: m */
    public int f379333m;

    /* renamed from: n */
    public int f379334n;

    /* renamed from: o */
    public int f379335o;

    /* renamed from: p */
    public int f379336p;

    /* renamed from: q */
    public int f379337q;

    /* renamed from: s */
    public int f379339s;

    /* renamed from: t */
    public int f379340t;

    /* renamed from: u */
    public int f379341u;

    /* renamed from: v */
    public int f379342v;

    /* renamed from: w */
    public int f379343w;

    /* renamed from: x */
    public int f379344x;

    /* renamed from: y */
    public int f379345y;

    /* renamed from: z */
    public int f379346z;

    /* renamed from: a */
    public final String f379321a = w0.m();

    /* renamed from: b */
    public final String f379322b = Build.VERSION.SDK_INT + "";

    /* renamed from: r */
    public int f379338r = 0;
    public JSONObject I = null;

    public static b b() {
        if (f379320J == null) {
            c();
        }
        return f379320J;
    }

    public static void c() {
        b bVar = new b();
        f379320J = bVar;
        bVar.f379323c = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        f379320J.f379324d = s63.d.o(a3.f181960a);
        f379320J.f379325e = vn.r.e();
        Point pointF = s63.d.f(a3.f181960a);
        b bVar2 = f379320J;
        bVar2.f379326f = pointF.x;
        bVar2.f379327g = pointF.y;
    }

    public void a(String str, int i16) {
        f0 f0Var = w.f379439d;
        this.f379341u = f0Var.f379369a;
        this.f379342v = f0Var.f379372d;
        this.f379343w = f0Var.f379373e ? 1 : 0;
        this.f379344x = f0Var.f379374f ? 1 : 0;
        this.f379345y = f0Var.f379375g;
        this.f379346z = i16;
        this.F = w6.l(str);
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC != null) {
            this.C = bVarC.f152632c;
            this.D = bVarC.f152633d;
            this.E = bVarC.f152631b;
            this.A = bVarC.f152630a;
        }
    }

    public void d(Point point, Point point2, Point point3) {
        this.f379337q = -1;
        this.f379336p = -1;
        this.f379333m = -1;
        this.f379332l = -1;
        this.f379335o = -1;
        this.f379334n = -1;
        if (point != null) {
            this.f379334n = point.x;
            this.f379335o = point.y;
        }
        if (point2 != null) {
            this.f379332l = point2.x;
            this.f379333m = point2.y;
        }
        if (point3 != null) {
            this.f379336p = point3.x;
            this.f379337q = point3.y;
        }
    }

    public void e(List list, List list2, int i16) {
        if (x8.K0(this.f379328h)) {
            this.f379328h = s63.d.v(list);
        }
        if (x8.K0(this.f379329i)) {
            this.f379329i = s63.d.v(list2);
        }
        this.f379338r = i16;
        this.H = 1;
    }

    public void f(List list, List list2, int i16) {
        if (x8.K0(this.f379330j)) {
            this.f379330j = s63.d.v(list);
        }
        if (x8.K0(this.f379331k)) {
            this.f379331k = s63.d.v(list2);
        }
        this.f379338r = i16;
        this.H = 2;
    }
}
