package qq0;

import android.graphics.Rect;
import android.util.Size;
import bv4.m;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.k0;
import com.tencent.mm.plugin.vlog.model.l0;
import com.tencent.mm.plugin.vlog.model.p;
import com.tencent.mm.plugin.vlog.model.y;
import com.tencent.mm.sdk.platformtools.m2;
import d80.f2;
import e80.x0;
import e80.y0;
import f12.o2;
import java.util.LinkedList;
import jb0.v;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.b0;
import wq4.b40;
import wq4.c40;
import wq4.d40;
import wq4.t95;

/* loaded from: classes13.dex */
public final class a {
    public a(i iVar) {
    }

    public final c40 a(String originPath, String outputPath, VideoTransPara videoParams) {
        o.g(originPath, "originPath");
        o.g(outputPath, "outputPath");
        o.g(videoParams, "videoParams");
        Rect rect = new Rect();
        x0 x0VarDa = ((f2) ((y0) n0.c(y0.class))).da(originPath, true);
        if (x0VarDa == null) {
            m2.e("FinderPostProcessMediaLogic", "getVideoInfo failed. path:".concat(originPath), null);
            return null;
        }
        m mVarC = n0.c(v.class);
        o.f(mVarC, "getService(...)");
        l0 l0VarQg = v.Qg((v) mVarC, originPath, false, 2, null);
        i1 i1Var = (i1) l0VarQg;
        long j16 = x0VarDa.f219713d;
        i1Var.c(j16);
        i1Var.a(j16);
        k0 k0VarFa = ((o2) ((v) n0.c(v.class))).fa(b0.c(l0VarQg));
        int i16 = x0VarDa.f219710a;
        int i17 = x0VarDa.f219711b;
        int i18 = x0VarDa.f219715f;
        if (i18 == 90 || i18 == 270) {
            i17 = i16;
            i16 = i17;
        }
        y yVar = i1Var.f165553i;
        yVar.f165715d.set(0, 0, i16, i17);
        yVar.f165713b.set(0, 0, i16, i17);
        h1 h1Var = (h1) k0VarFa;
        h1Var.u(i16, i17);
        rect.set(0, 0, i16, i17);
        h1Var.t(rect);
        p pVar = (p) ((o2) ((v) n0.c(v.class))).aa(k0VarFa);
        pVar.e(outputPath, videoParams, new Size(i16, i17), rect, false, true);
        c40 c40VarF = pVar.f();
        d40 d40Var = c40VarF.f396131i;
        d40Var.f397054d = outputPath;
        d40Var.f397071x = ((o2) ((v) n0.c(v.class))).ya(false, h1Var.g());
        b40 b40Var = c40VarF.f396133n;
        t95 t95Var = new t95();
        LinkedList linkedList = new LinkedList();
        linkedList.add(Integer.valueOf(rect.left));
        linkedList.add(Integer.valueOf(rect.top));
        linkedList.add(Integer.valueOf(rect.right));
        linkedList.add(Integer.valueOf(rect.bottom));
        t95Var.f410597d = linkedList;
        b40Var.f395296d = t95Var;
        b40 b40Var2 = c40VarF.f396133n;
        t95 t95Var2 = new t95();
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(Integer.valueOf(rect.left));
        linkedList2.add(Integer.valueOf(rect.top));
        linkedList2.add(Integer.valueOf(rect.right));
        linkedList2.add(Integer.valueOf(rect.bottom));
        t95Var2.f410597d = linkedList2;
        b40Var2.f395299g = t95Var2;
        return c40VarF;
    }
}
