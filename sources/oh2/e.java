package oh2;

import android.os.SystemClock;
import bg2.l;
import bg2.m;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.sdk.platformtools.m2;
import g32.s;
import j42.i0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import qp2.x;
import to2.q2;
import wq4.al2;
import wq4.i52;

/* loaded from: classes9.dex */
public final class e extends c implements bg2.e {

    /* renamed from: u */
    public static int f319600u = -1;

    /* renamed from: o */
    public final int f319601o;

    /* renamed from: p */
    public final i52 f319602p;

    /* renamed from: q */
    public final int f319603q;

    /* renamed from: r */
    public al2 f319604r;

    /* renamed from: s */
    public final nh2.a f319605s;

    /* renamed from: t */
    public m f319606t;

    public e(int i16, i52 tabInfo, int i17) {
        o.g(tabInfo, "tabInfo");
        this.f319601o = i16;
        this.f319602p = tabInfo;
        this.f319603q = i17;
        this.f319605s = new nh2.a();
    }

    @Override // bg2.e
    public void a(m rsp, l request) {
        o.g(rsp, "rsp");
        o.g(request, "request");
        String str = this.f319591d;
        StringBuilder sb6 = new StringBuilder("onSceneEnd errType:");
        sb6.append(rsp.getErrType());
        sb6.append(" errCode:");
        sb6.append(rsp.getErrCode());
        sb6.append(" errMsg:");
        sb6.append(rsp.getErrMsg());
        sb6.append(" rsp:");
        sb6.append(i0.o(rsp.getIncrementList()));
        sb6.append("}pullType: ");
        int i16 = request.f15548a;
        sb6.append(i16);
        sb6.append(" + prefetchMinInterval: ");
        sb6.append(rsp.f15564c);
        m2.j(str, sb6.toString(), null);
        if (i16 == 16) {
            this.f319606t = rsp;
            return;
        }
        this.f319597m.c("onFetchDone");
        this.f319594g = new x(rsp.getErrType(), rsp.getErrCode(), rsp.getErrMsg(), rsp, SystemClock.elapsedRealtime());
        int i17 = request.f15551d;
        ArrayList arrayList = (ArrayList) rsp.getIncrementList();
        com.tencent.mm.protobuf.g lastBuffer = rsp.getLastBuffer();
        nh2.a aVar = this.f319605s;
        aVar.getClass();
        if (arrayList == null) {
            m2.j("PreloadCacheManager", "store memoryCacheFlag:" + i17 + " return for dataList is null.", null);
        } else {
            m2.j("PreloadCacheManager", "store memoryCacheFlag:" + i17 + " dataList:" + arrayList.size() + " lastBuffer:" + lastBuffer, null);
            q2.F3(aVar.f311503a, i17, 0, 0, arrayList, null, lastBuffer, true, 0, null, 400, null);
            aVar.f311503a.E3(i17);
        }
        f319600u = rsp.f15564c * 1000;
        int integer = this.f319602p.getInteger(0) + 1005000 + this.f319601o;
        switch (this.f319603q) {
            case 9:
            case 10:
                this.f319605s.a(integer, SystemClock.elapsedRealtime(), 0L, 0L);
                break;
            case 11:
                this.f319605s.a(integer, 0L, SystemClock.elapsedRealtime(), 0L);
                break;
            case 12:
            case 14:
            case 15:
                this.f319605s.a(integer, 0L, 0L, SystemClock.elapsedRealtime());
                break;
        }
        c(this.f319594g, d.f319599d);
    }

    @Override // oh2.c
    public void b() {
        this.f319597m.c("fetchInternal");
        i52 i52Var = this.f319602p;
        l lVar = new l(this.f319603q, this.f319602p, null, i52Var.getInteger(0) + 1005000 + this.f319601o, i52Var.getInteger(0) + 1001, this.f319601o, null, 0, 0L, null, 0, Exif.PARSE_EXIF_ERROR_UNKNOWN_BYTEALIGN, null);
        j(lVar, null);
        m2.j(this.f319591d, "fetchInternal request:" + lVar, null);
    }

    @Override // oh2.c
    public x e() {
        x xVarE = super.e();
        if (xVarE != null) {
            new s(2, ((IResponse) xVarE.f338777d).getLastBuffer()).j();
        }
        return xVarE;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x012e  */
    @Override // oh2.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h() {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh2.e.h():void");
    }

    public final void j(l lVar, bg2.g gVar) {
        sh2.c.f356463i.a(lVar.f15551d).f356468d = System.currentTimeMillis();
        al2 al2Var = this.f319604r;
        if (al2Var != null) {
            new bg2.f(al2Var).l0(lVar, this, gVar);
        } else {
            o.o("contextObj");
            throw null;
        }
    }

    public final void k() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f319591d);
        sb6.append("_@");
        i52 i52Var = this.f319602p;
        sb6.append(i52Var.getInteger(0));
        sb6.append('-');
        sb6.append(i52Var.getString(1));
        String string = sb6.toString();
        o.g(string, "<set-?>");
        this.f319591d = string;
    }
}
