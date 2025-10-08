package dy0;

import bv4.n0;
import com.tencent.mm.network.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.z2;
import dm.i;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import pj0.u;
import wv.l;
import xv.z;

/* loaded from: classes9.dex */
public abstract class e extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final ey0.c f216997f;

    /* renamed from: g, reason: collision with root package name */
    public final String f216998g;

    /* renamed from: h, reason: collision with root package name */
    public final int f216999h;

    /* renamed from: i, reason: collision with root package name */
    public final int f217000i;

    /* renamed from: m, reason: collision with root package name */
    public final int f217001m;

    /* renamed from: n, reason: collision with root package name */
    public final String f217002n;

    public e(ey0.c config) {
        o.g(config, "config");
        this.f216997f = config;
        this.f216998g = "PAGLoadTask";
        this.f216999h = 10000;
        this.f217000i = 10001;
        this.f217001m = 10002;
        this.f217002n = ".temp";
    }

    @Override // pj0.d
    public void a() {
        i iVar;
        StringBuilder sb6 = new StringBuilder("load pag config:");
        ey0.c cVar = this.f216997f;
        sb6.append(cVar);
        String string = sb6.toString();
        String str = this.f216998g;
        m2.j(str, string, null);
        String str2 = cVar.f224507b;
        String str3 = cVar.f224506a;
        String str4 = str2 + this.f217002n;
        try {
            iVar = new i();
            iVar.f214947d = "task_PagCdnDownloader";
            String host = new URL(str3).getHost();
            int iF = n.f(host, false, new ArrayList());
            int iF2 = n.f(host, true, new ArrayList());
            char[] cArr = z2.f182641a;
            iVar.field_mediaId = z2.b(str3.getBytes());
            iVar.f214940u1 = str3;
            iVar.f214941v1 = host;
            iVar.f214943x1 = str4;
            iVar.A1 = iF;
            iVar.B1 = iF2;
            iVar.C1 = false;
            iVar.D1 = "" + v0.f182545a.c();
            iVar.E1 = "";
            iVar.G1 = 150;
            iVar.H1 = 20201;
            m2.j(str, "attachPagTaskInfo mediaId:" + iVar.field_mediaId + " imageUrl:" + str3, null);
        } catch (MalformedURLException e16) {
            m2.n(str, e16, "", new Object[0]);
            m2.s(str, "attachPagTaskInfo fail:" + e16, null);
            iVar = null;
        }
        if (iVar == null) {
            e(new a(str2, this.f216999h));
            b(u.f327774f);
            return;
        }
        iVar.f214949f = new d(this, str4, str2);
        if (((l) ((z) n0.c(z.class))).aa(iVar)) {
            return;
        }
        m2.j(str, "addRecvTask failed.", null);
        e(new a(str2, this.f217000i));
        b(u.f327774f);
    }

    @Override // pj0.d
    public boolean c(pj0.d newTask) {
        o.g(newTask, "newTask");
        return false;
    }

    @Override // pj0.d
    public String d() {
        String strA = z2.a(this.f216997f.f224506a);
        o.f(strA, "getMD5String(...)");
        return strA;
    }

    public abstract void e(c cVar);
}
