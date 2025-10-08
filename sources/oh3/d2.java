package oh3;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.util.List;
import org.xml.sax.SAXException;
import r53.i3;
import wq4.tl0;

/* loaded from: classes7.dex */
public class d2 implements ow.f {

    /* renamed from: a */
    public final /* synthetic */ long f319645a;

    /* renamed from: b */
    public final /* synthetic */ rn0.q f319646b;

    /* renamed from: c */
    public final /* synthetic */ String f319647c;

    /* renamed from: d */
    public final /* synthetic */ DoFavoriteEvent f319648d;

    /* renamed from: e */
    public final /* synthetic */ i8 f319649e;

    public d2(long j16, rn0.q qVar, String str, DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        this.f319645a = j16;
        this.f319646b = qVar;
        this.f319647c = str;
        this.f319648d = doFavoriteEvent;
        this.f319649e = i8Var;
    }

    @Override // ow.f
    public void a(int i16, String str, List list) throws SAXException, IOException {
        String str2;
        tl0 tl0Var;
        if (i16 == 0) {
            long j16 = this.f319645a;
            rn0.q qVar = this.f319646b;
            g2.c(j16, qVar.m(), qVar.k(), this.f319647c, this.f319648d.f51437g.f212557a);
            return;
        }
        String str3 = this.f319647c;
        long j17 = this.f319645a;
        i8 i8Var = this.f319649e;
        if (-3200 != i16) {
            i8Var.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(j17, i8Var, true);
            if (g2.I(str3, j17, false, str)) {
                return;
            }
            g2.b(str3, str);
            return;
        }
        g2.a(j17, i8Var);
        long j18 = this.f319645a;
        String str4 = this.f319647c;
        rn0.q qVarU = rn0.q.u(i8Var.j());
        b0 b0VarX = g2.x(qVarU);
        if (b0VarX != null) {
            String str5 = b0VarX.f319627a;
            tl0Var = b0VarX.f319629c;
            str2 = str5;
        } else {
            str2 = "";
            tl0Var = null;
        }
        g2.c(j18, qVarU.m(), str2, str4, tl0Var);
        ((u1) ((a80.i) bv4.n0.c(a80.i.class))).f319851d.put(Long.valueOf(j17), str3);
    }
}
