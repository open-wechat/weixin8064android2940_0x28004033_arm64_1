package e25;

import bv4.n0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import gs.s;
import hs.a0;
import hs.c0;
import is.h;
import kotlin.jvm.internal.o;
import l43.k;
import mh3.z;
import oh3.x2;
import qy2.g;
import rs.f;
import sn0.g0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class c implements k {

    /* renamed from: a */
    public final zk0 f218074a;

    /* renamed from: b */
    public final long f218075b;

    /* renamed from: c */
    public final String f218076c;

    /* renamed from: d */
    public final f f218077d;

    public c(zk0 favData, long j16, String str, f fVar) {
        o.g(favData, "favData");
        this.f218074a = favData;
        this.f218075b = j16;
        this.f218076c = str;
        this.f218077d = fVar;
    }

    public final h c(gt.b dataType, String downloadPath) {
        i8 i8VarL;
        g73.d dVar;
        o.g(dataType, "dataType");
        o.g(downloadPath, "downloadPath");
        xn4.h hVarD = x2.d(this.f218074a);
        f fVar = this.f218077d;
        h hVar = new h(((s) ((c0) n0.c(c0.class))).Fa(new ls.k("RecordImgGallery", hVarD, fVar != null ? fVar.k() : 1)), dataType, hVarD, downloadPath);
        if (((fVar == null || (dVar = fVar.f348877d) == null || dVar.getInteger(dVar.f236587d + 9) != 1) ? false : true) && (i8VarL = g0.U0.l(this.f218076c, hVarD.D())) != null) {
            hVar.f272264e = ((ww.h) ((a0) n0.c(a0.class))).Na(i8VarL);
        }
        hVar.f272265f = 4;
        hVar.f272266g = 30;
        return hVar;
    }

    @Override // l43.k
    public String f() {
        ls.k kVar = new ls.k("RecordImgGallery", x2.d(this.f218074a), 1);
        f fVar = this.f218077d;
        kVar.f299410d = fVar != null ? fVar.f348877d : null;
        String imageKey = ((s) n0.c(s.class)).Fa(kVar);
        ((s) n0.c(s.class)).getClass();
        o.g(imageKey, "imageKey");
        g73.d dVar = kVar.f299410d;
        if (dVar != null) {
            g73.d dVar2 = dVar.getLong(dVar.f236587d + 0) > 0 ? dVar : null;
            if (dVar2 != null) {
                int i16 = dVar2.f236587d;
                long j16 = dVar2.getLong(i16 + 0);
                long j17 = dVar2.getLong(i16 + 1);
                String msgTalker = dVar2.getString(i16 + 3);
                int i17 = kVar.f299409c;
                xn4.h dataItem = kVar.f299408b;
                o.g(dataItem, "dataItem");
                o.g(msgTalker, "msgTalker");
                return ((z) ((a80.k) n0.c(a80.k.class))).Na(dataItem, msgTalker, j16, j17, i17);
            }
        }
        String strO = new r6(((g) ((pe0.n0) n0.c(pe0.n0.class))).Ba(), imageKey.concat("_data")).o();
        o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public abstract h g();

    @Override // l43.k
    public String getId() {
        return "favData.dataId@" + this.f218074a.T;
    }

    public final String h() {
        String str;
        int iOrdinal = getType().ordinal();
        if (iOrdinal == 1) {
            str = "RecordDetailImg";
        } else {
            if (iOrdinal != 2) {
                return "";
            }
            str = "RecordDetailVideo";
        }
        f fVar = this.f218077d;
        ls.k kVar = new ls.k(str, x2.d(this.f218074a), fVar != null ? fVar.k() : 1);
        kVar.f299410d = fVar != null ? fVar.f348877d : null;
        return ((s) n0.c(s.class)).Ia(((s) n0.c(s.class)).Fa(kVar), kVar);
    }

    public abstract h i();
}
