package gb0;

import aw0.b3;
import aw0.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes10.dex */
public class s0 implements hb0.s0 {

    /* renamed from: d */
    public final /* synthetic */ t0 f237047d;

    public s0(t0 t0Var) {
        this.f237047d = t0Var;
    }

    @Override // hb0.s0
    public void l(final hb0.p0 p0Var) {
        if (p0Var != null && p0Var.f260402b == hb0.q0.UPDATE && p0Var.f260403c == 4) {
            ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: gb0.s0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    List list;
                    List list2;
                    boolean zEquals;
                    s0 s0Var = this.f237048d;
                    hb0.p0 p0Var2 = p0Var;
                    s0Var.getClass();
                    String strSubstring = p0Var2.f260401a;
                    if (strSubstring != null && strSubstring.contains(oa.b.ORIGIN)) {
                        strSubstring = strSubstring.substring(0, strSubstring.indexOf(oa.b.ORIGIN));
                    }
                    t2 t2VarG = b3.g(strSubstring);
                    if (t2VarG == null) {
                        m2.s("MicroMsg.ImportMultiVideoService", "notifyChanged, video info is null, file name = " + strSubstring, null);
                        return;
                    }
                    long j16 = t2VarG.f9977n;
                    synchronized (s0Var.f237047d) {
                        list = (List) s0Var.f237047d.f237052d.get(Long.valueOf(j16));
                        s.e.a(s0Var.f237047d.f237054f.get(Long.valueOf(j16)));
                        list2 = (List) s0Var.f237047d.f237053e.get(Long.valueOf(j16));
                        zEquals = Boolean.TRUE.equals(s0Var.f237047d.f237055g.get(Long.valueOf(j16)));
                    }
                    if (list == null || !list.contains(strSubstring)) {
                        m2.j("MicroMsg.ImportMultiVideoService", "notifyChanged, video is not in process, file name = " + strSubstring + " msg local id = " + j16, null);
                        return;
                    }
                    int i16 = t2VarG.f9972i;
                    if (i16 != 199 && i16 != 198) {
                        if ((i16 == 104 || i16 == 103) && zEquals) {
                            b3.B(strSubstring);
                            m2.j("MicroMsg.ImportMultiVideoService", "video has been paused at remux process, pause upload now", null);
                            return;
                        }
                        return;
                    }
                    synchronized (s0Var) {
                        list.remove(t2VarG.d());
                        m2.j("MicroMsg.ImportMultiVideoService", "remove process, file name = " + t2VarG.d() + " already in process = " + list, null);
                        if (list2 != null) {
                            list2.remove(t2VarG.f());
                        }
                    }
                    if (list.size() == 0) {
                        synchronized (s0Var.f237047d) {
                            s0Var.f237047d.f237052d.remove(Long.valueOf(j16));
                            s0Var.f237047d.f237054f.remove(Long.valueOf(j16));
                            s0Var.f237047d.f237053e.remove(Long.valueOf(j16));
                            if (s0Var.f237047d.f237054f.size() == 0) {
                                m2.j("MicroMsg.ImportMultiVideoService", "process list is empty. remove listener", null);
                            }
                        }
                    }
                }
            });
        }
    }
}
