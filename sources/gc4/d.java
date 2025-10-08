package gc4;

import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import dc4.u;
import e80.x0;
import java.util.ArrayList;
import java.util.Iterator;
import kj3.a0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l65.w;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f237254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f237255e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, long j16) {
        super(0);
        this.f237254d = eVar;
        this.f237255e = j16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12, types: [mb4.g] */
    /* JADX WARN: Type inference failed for: r8v6, types: [mb4.c] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object, mb4.b] */
    /* JADX WARN: Type inference failed for: r8v8, types: [mb4.c] */
    /* JADX WARN: Type inference failed for: r8v9, types: [mb4.b] */
    @Override // di5.a
    public Object invoke() {
        ?? cVar;
        String str;
        String str2;
        AudioCacheInfo audioCacheInfo;
        w wVar;
        mb4.e eVar;
        long j16;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        long j17 = 1;
        long j18 = this.f237254d.f237258g ? 1L : 4L;
        MultiMediaEditResultStruct multiMediaEditResultStruct = new MultiMediaEditResultStruct();
        new ArrayList();
        new ArrayList();
        yb4.j jVar = (yb4.j) this.f237254d.f237256e.j(yb4.j.class);
        ArrayList<kj3.a> arrayListE = jVar != null ? jVar.E() : null;
        u uVar = (u) this.f237254d.f237256e.j(u.class);
        if (uVar != null && (wVar = uVar.f210088h) != null) {
            e eVar2 = this.f237254d;
            h1 h1VarA = fc4.a.a(wVar);
            eVar2.f237257f.f303791a.clear();
            Iterator it = h1VarA.f165526c.iterator();
            long j19 = 0;
            long j26 = 0;
            while (it.hasNext()) {
                i1 i1Var = (i1) it.next();
                Iterator it5 = it;
                int i16 = i1Var.f165546b;
                if (i16 == 2) {
                    j26 += j17;
                    ?? gVar = new mb4.g();
                    gVar.f303775f = i1Var.f165556l.f296193h;
                    x0 x0VarB = MultiMediaVideoChecker.f147146a.b(i1Var.f165545a);
                    if (x0VarB != null) {
                        gVar.f303774e = x0VarB.f219714e;
                        gVar.f303773d = x0VarB.f219712c;
                        gVar.f303776g = x0VarB.f219719j;
                        gVar.f303777h = x0VarB.f219717h;
                    }
                    eVar = gVar;
                } else if (i16 == 1) {
                    j19++;
                    eVar = new mb4.e();
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    eVar.f303770a = i1Var.f165546b;
                }
                if (eVar != null && (arrayList4 = eVar.f303771b) != null) {
                    arrayList4.add(Integer.valueOf(i1Var.f165550f));
                }
                if (eVar != null && (arrayList3 = eVar.f303771b) != null) {
                    arrayList3.add(Integer.valueOf(i1Var.f165551g));
                }
                if (eVar == null || (arrayList2 = eVar.f303772c) == null) {
                    j16 = j19;
                } else {
                    j16 = j19;
                    arrayList2.add(Long.valueOf(i1Var.f165556l.f296189d));
                }
                if (eVar != null && (arrayList = eVar.f303772c) != null) {
                    arrayList.add(Long.valueOf(i1Var.f165556l.f296190e));
                }
                if (eVar != null) {
                    eVar2.f237257f.f303791a.add(eVar);
                }
                it = it5;
                j19 = j16;
                j17 = 1;
            }
            MultiMediaEditResultStruct multiMediaEditResultStruct2 = (MultiMediaEditResultStruct) eVar2.f237277d;
            if (multiMediaEditResultStruct2 != null) {
                multiMediaEditResultStruct2.f56430r = 1;
            }
            if (multiMediaEditResultStruct2 != null) {
                multiMediaEditResultStruct2.f56418f = j26;
            }
            if (multiMediaEditResultStruct2 != null) {
                multiMediaEditResultStruct2.f56419g = j19;
            }
            if (multiMediaEditResultStruct2 != null) {
                multiMediaEditResultStruct2.f56425m = h1VarA.f165532i ? 1L : 0L;
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it6 = wVar.f296265l.iterator();
            while (it6.hasNext()) {
                l65.j jVar2 = (l65.j) it6.next();
                if (jVar2.f296187b == 2) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(vc4.c.f380935a.b(jVar2.f296186a));
                    sb7.append('#');
                    sb6.append(sb7.toString());
                }
            }
            multiMediaEditResultStruct.f56429q = multiMediaEditResultStruct.b("VideoGOPStr", sb6.toString(), true);
        }
        qb4.k kVar = (qb4.k) this.f237254d.f237256e.j(qb4.k.class);
        if (kVar != null && (audioCacheInfo = kVar.f335321r) != null) {
            e eVar3 = this.f237254d;
            MultiMediaEditResultStruct multiMediaEditResultStruct3 = (MultiMediaEditResultStruct) eVar3.f237277d;
            if (multiMediaEditResultStruct3 != null) {
                multiMediaEditResultStruct3.f56433u = audioCacheInfo.f146504p;
            }
            FinderObject finderObject = audioCacheInfo.f146513y;
            if (finderObject != null) {
                String strQ0 = x8.q0(finderObject.getId());
                MultiMediaEditResultStruct multiMediaEditResultStruct4 = (MultiMediaEditResultStruct) eVar3.f237277d;
                if (multiMediaEditResultStruct4 != null) {
                    multiMediaEditResultStruct4.f56432t = multiMediaEditResultStruct4.b("MusicFeedid", strQ0, true);
                }
            } else if (multiMediaEditResultStruct3 != null) {
                multiMediaEditResultStruct3.f56431s = audioCacheInfo.f146496e;
            }
        }
        MultiMediaEditResultStruct multiMediaEditResultStruct5 = (MultiMediaEditResultStruct) this.f237254d.f237277d;
        if (multiMediaEditResultStruct5 != null) {
            multiMediaEditResultStruct5.f56426n = w4.d(a3.f181960a);
        }
        e eVar4 = this.f237254d;
        MultiMediaEditResultStruct multiMediaEditResultStruct6 = (MultiMediaEditResultStruct) eVar4.f237277d;
        if (multiMediaEditResultStruct6 != null) {
            multiMediaEditResultStruct6.f56423k = j18;
        }
        if (arrayListE != null) {
            eVar4.f237257f.f303792b.clear();
            for (kj3.a aVar : arrayListE) {
                int iOrdinal = aVar.f290585a.ordinal();
                String str3 = "";
                if (iOrdinal == 0) {
                    cVar = new mb4.c();
                    a0 a0Var = aVar instanceof a0 ? (a0) aVar : null;
                    if (a0Var != null && (str = a0Var.f290595k) != null) {
                        str3 = str;
                    }
                    z7 z7VarA = z7.a(str3);
                    String str4 = z7VarA.f199965f;
                    if (str4 != null) {
                        String strK = e8.k(str4, false, false);
                        if (!str4.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    String strSubstring = z7VarA.f199965f;
                    int iLastIndexOf = strSubstring.lastIndexOf("/");
                    if (iLastIndexOf >= 0) {
                        strSubstring = strSubstring.substring(iLastIndexOf + 1);
                    }
                    o.f(strSubstring, "getName(...)");
                    cVar.f303766c = strSubstring;
                } else if (iOrdinal != 5) {
                    cVar = new mb4.b();
                } else {
                    cVar = new mb4.c();
                    kj3.d dVar = aVar instanceof kj3.d ? (kj3.d) aVar : null;
                    if (dVar != null && (str2 = dVar.f290622j) != null) {
                        str3 = str2;
                    }
                    z7 z7VarA2 = z7.a(str3);
                    String str5 = z7VarA2.f199965f;
                    if (str5 != null) {
                        String strK2 = e8.k(str5, false, false);
                        if (!str5.equals(strK2)) {
                            z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                        }
                    }
                    String strSubstring2 = z7VarA2.f199965f;
                    int iLastIndexOf2 = strSubstring2.lastIndexOf("/");
                    if (iLastIndexOf2 >= 0) {
                        strSubstring2 = strSubstring2.substring(iLastIndexOf2 + 1);
                    }
                    o.f(strSubstring2, "getName(...)");
                    cVar.f303766c = strSubstring2;
                }
                cVar.f303764a = aVar.f290585a.f290632d;
                ArrayList arrayList5 = cVar.f303765b;
                mj3.d dVar2 = aVar.f290587c;
                arrayList5.add(Long.valueOf(dVar2.c()));
                arrayList5.add(Long.valueOf(dVar2.b()));
                eVar4.f237257f.f303792b.add(cVar);
            }
            MultiMediaEditResultStruct multiMediaEditResultStruct7 = (MultiMediaEditResultStruct) eVar4.f237277d;
            if (multiMediaEditResultStruct7 != null) {
                multiMediaEditResultStruct7.f56420h = arrayListE.size();
            }
        } else if (multiMediaEditResultStruct6 != null) {
            multiMediaEditResultStruct6.f56420h = 0L;
        }
        qb4.k kVar2 = (qb4.k) this.f237254d.f237256e.j(qb4.k.class);
        long j27 = (kVar2 != null ? kVar2.f335321r : null) != null ? 1L : 0L;
        e eVar5 = this.f237254d;
        MultiMediaEditResultStruct multiMediaEditResultStruct8 = (MultiMediaEditResultStruct) eVar5.f237277d;
        if (multiMediaEditResultStruct8 != null) {
            multiMediaEditResultStruct8.f56421i = j27;
        }
        if (multiMediaEditResultStruct8 != null) {
            multiMediaEditResultStruct8.f56422j = this.f237255e;
        }
        eVar5.g();
        e eVar6 = this.f237254d;
        eVar6.f237277d = null;
        eVar6.f237277d = new MultiMediaEditResultStruct();
        eVar6.f237257f = new mb4.h();
        return f0.f319900a;
    }
}
