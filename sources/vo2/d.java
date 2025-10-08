package vo2;

import bv4.n0;
import com.tencent.mm.network.n;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import di5.l;
import di5.p;
import dz0.d2;
import dz0.pa;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oe2.n1;
import qb2.nc;
import wq4.tx3;
import wq4.vp2;
import wq4.wp2;
import xv.z;
import zd2.e;
import zd2.x0;

/* loaded from: classes3.dex */
public final class d extends e {

    /* renamed from: f */
    public tx3 f385275f;

    /* renamed from: g */
    public tx3 f385276g;

    /* renamed from: h */
    public long f385277h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(tb2.e liveContext) {
        super(liveContext);
        o.g(liveContext, "liveContext");
    }

    public final String A3(tx3 tx3Var) {
        String string = tx3Var != null ? tx3Var.getString(1) : null;
        if (string == null || string.length() == 0) {
            return "";
        }
        String strA = z2.a(tx3Var != null ? tx3Var.getString(1) : null);
        pa paVar = (pa) n0.c(pa.class);
        o.d(strA);
        n1 n1Var = new n1("", strA, "", false, false, null, 56, null);
        ((d2) paVar).getClass();
        j9 j9Var = j9.f96800a;
        return j9.f96803d + "decoration/" + n1Var.m() + ".pag";
    }

    public final void B3(tx3 tx3Var, l lVar) {
        if (tx3Var != null) {
            boolean z16 = true;
            String string = tx3Var.getString(1);
            if (string != null) {
                a aVar = new a(((x0) business(x0.class)).f444317q.getLong(0), tx3Var.getString(2));
                aVar.f214947d = "task_FinderCdnDownloader";
                String strA3 = A3(tx3Var);
                w6.h(strA3);
                w6.v(new r6(strA3).q());
                try {
                    String host = new URL(string).getHost();
                    int iF = n.f(host, false, new ArrayList());
                    int iF2 = n.f(host, true, new ArrayList());
                    char[] cArr = z2.f182641a;
                    aVar.field_mediaId = z2.b(string.getBytes());
                    aVar.f214940u1 = string;
                    aVar.f214941v1 = host;
                    aVar.f214943x1 = strA3;
                    aVar.A1 = iF;
                    aVar.B1 = iF2;
                    aVar.D1 = "" + v0.f182545a.c();
                    aVar.E1 = "";
                    aVar.G1 = 150;
                    aVar.H1 = 20201;
                    m2.j("Finder.LiveDecorationSlice", "attachDecorTaskInfo url:%s", string);
                } catch (MalformedURLException e16) {
                    m2.n("Finder.LiveDecorationSlice", e16, "", new Object[0]);
                    m2.s("Finder.LiveDecorationSlice", "attachGiftPagTaskInfo fail:" + e16, null);
                    z16 = false;
                }
                if (z16) {
                    aVar.f214949f = new b(this, aVar, lVar);
                    if (((wv.l) ((z) n0.c(z.class))).aa(aVar)) {
                        m2.j("Finder.LiveDecorationSlice", "SubCoreCdnTransport addRecvTask suc", null);
                        return;
                    }
                    if (lVar != null) {
                        lVar.invoke(Boolean.FALSE);
                    }
                    m2.s("Finder.LiveDecorationSlice", "SubCoreCdnTransport addRecvTask failed", null);
                }
            }
        }
    }

    public final boolean C3(String str, int i16) {
        if (i16 == 0) {
            tx3 tx3Var = this.f385275f;
            if (x8.D0(tx3Var != null ? tx3Var.getString(1) : null, str)) {
                return false;
            }
        } else {
            if (i16 != 1) {
                return false;
            }
            tx3 tx3Var2 = this.f385276g;
            if (x8.D0(tx3Var2 != null ? tx3Var2.getString(1) : null, str)) {
                return false;
            }
        }
        return true;
    }

    public final void D3(p pVar) {
        nc ncVar = nc.f334681a;
        nc.f334695h.e(8, new vp2(), new c(pVar, wp2.class), false);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f385275f = null;
        this.f385276g = null;
        this.f385277h = 0L;
    }
}
