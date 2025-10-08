package s82;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.List;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.flow.g3;
import r82.o2;

/* loaded from: classes14.dex */
public final class y extends q82.q {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f353816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f353817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(p82.c cVar, z zVar, c0 c0Var) {
        super(cVar);
        this.f353816e = zVar;
        this.f353817f = c0Var;
    }

    @Override // q82.b
    public void B1(String songUniqueId, long j16, long j17) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        q82.b bVar = this.f333673d;
        if (bVar != null) {
            bVar.B1(songUniqueId, j16, j17);
        }
        this.f353816e.f353827j = j16;
    }

    @Override // q82.b
    public void H(String songUniqueId, int i16) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        q82.b bVar = this.f333673d;
        if (bVar != null) {
            bVar.H(songUniqueId, i16);
        }
        this.f353817f.f292771d = true;
        z zVar = this.f353816e;
        zVar.c(0L);
        z.a(zVar);
    }

    @Override // q82.b
    public void Q2(String songUniqueId, int i16) {
        ae2.o oVar;
        String str;
        v82.b bVar;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        q82.b bVar2 = this.f333673d;
        if (bVar2 != null) {
            bVar2.Q2(songUniqueId, i16);
        }
        z zVar = this.f353816e;
        y82.c cVar = zVar.f353823f;
        if (cVar != null) {
            cVar.V0();
        }
        ae2.q qVar = zVar.f353820c;
        if (qVar == null || (oVar = qVar.f2679c) == null || (str = oVar.f2672b) == null) {
            return;
        }
        m2.j(zVar.f353821d, "onChorusPlayError accompanyLocalPath: ".concat(str), null);
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        p82.c cVar2 = zVar.f353822e;
        if (cVar2 != null) {
            y82.e eVar = y82.e.f432862e;
            StringBuilder sb6 = new StringBuilder("accBgm play fail; fileExit: ");
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            sb6.append(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b));
            y82.d dVar = new y82.d(eVar, i16, sb6.toString(), 0, 0);
            v vVar = (v) cVar2;
            m2.j("KTVSongPlayManager", "notifyChorusSingError songUniqueId: ".concat(songUniqueId), null);
            if (vVar.j(songUniqueId)) {
                boolean zK = vVar.k();
                n92.a aVar = vVar.f353804h;
                tb2.e eVar2 = vVar.f353801e;
                if (!zK) {
                    vVar.h("notifyChorusSingError");
                    List list = (List) ((g3) ((ae2.g) eVar2.a(ae2.g.class)).A).getValue();
                    if (list != null) {
                        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.ktv.controller.FinderLiveKTVSingController");
                        ((o2) aVar).j4(list, false);
                        return;
                    }
                    return;
                }
                ae2.i iVar = ((ae2.g) eVar2.a(ae2.g.class)).f2613n;
                if (iVar != null) {
                    n92.a.K1(aVar, iVar.f2627a, null, 2, null);
                }
                vVar.h("notifyChorusSingError");
                ah0.v.V(a.f353772d);
                int iOrdinal = dVar.f432856a.ordinal();
                if (iOrdinal == 0) {
                    bVar = v82.b.f380210o;
                } else {
                    if (iOrdinal != 1) {
                        throw new oh5.j();
                    }
                    bVar = v82.b.f380209n;
                }
                ((v82.f) eVar2.a(v82.f.class)).B3(songUniqueId, bVar, new b(dVar));
            }
        }
    }

    @Override // q82.b
    public void X(String songUniqueId, long j16) {
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        q82.b bVar = this.f333673d;
        if (bVar != null) {
            bVar.X(songUniqueId, j16);
        }
        z zVar = this.f353816e;
        zVar.c(j16);
        z.a(zVar);
    }

    @Override // q82.b
    public void f1(String songUniqueId, int i16) {
        ae2.o oVar;
        String str;
        kotlin.jvm.internal.o.g(songUniqueId, "songUniqueId");
        q82.b bVar = this.f333673d;
        if (bVar != null) {
            bVar.f1(songUniqueId, i16);
        }
        z zVar = this.f353816e;
        y82.c cVar = zVar.f353823f;
        if (cVar != null) {
            cVar.V0();
        }
        ae2.q qVar = zVar.f353820c;
        if (qVar == null || (oVar = qVar.f2679c) == null || (str = oVar.f2672b) == null) {
            return;
        }
        m2.j(zVar.f353821d, "onPlayBGMEnd accompanyLocalPath: ".concat(str), null);
        if (this.f353817f.f292771d) {
            return;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        p82.c cVar2 = zVar.f353822e;
        if (cVar2 != null) {
            y82.e eVar = y82.e.f432862e;
            StringBuilder sb6 = new StringBuilder("accBgm play fail; fileExit: ");
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            sb6.append(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false);
            ((v) cVar2).g(songUniqueId, new y82.d(eVar, i16, sb6.toString(), 0, 0));
        }
    }
}
