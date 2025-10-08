package gk;

import android.graphics.Canvas;
import android.graphics.Path;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import qe0.u0;

/* loaded from: classes13.dex */
public class v extends b {

    /* renamed from: q */
    public float f247819q;

    /* renamed from: r */
    public float f247820r;

    /* renamed from: s */
    public float f247821s;

    /* renamed from: t */
    public float f247822t;

    /* renamed from: u */
    public boolean f247823u = true;

    /* renamed from: v */
    public boolean f247824v = false;

    /* renamed from: w */
    public int f247825w = x65.c.D[2];

    /* renamed from: x */
    public final Path f247826x = new Path();

    /* renamed from: y */
    public ArrayList f247827y = new ArrayList();

    /* renamed from: z */
    public final qe0.y f247828z = new qe0.y();
    public boolean A = false;

    @Override // gk.b
    public void B() {
        D(true);
    }

    @Override // gk.b
    public a m() {
        return a.DOODLE;
    }

    @Override // gk.b
    public void s() {
        super.s();
        m2.j("MicroMsg.DoodleArtist", "DoodleArtist >> onAlive", null);
        ((qq4.n) this.f247721a).j();
        v$$a v__a = new v$$a(this);
        qe0.y yVar = this.f247828z;
        yVar.getClass();
        m2.j("MicroMsg.ImproveEditEraserHelper", "setDoodleSelectCallback", null);
        yVar.f335983d = v__a;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0145  */
    @Override // gk.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean w(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gk.v.w(android.view.MotionEvent):boolean");
    }

    @Override // gk.b
    public void x(Canvas canvas) {
        canvas.save();
        canvas.clipRect(this.f247723c);
        u(canvas);
        Path path = this.f247826x;
        if (!path.isEmpty()) {
            new gf0.d(path, ((qq4.n) this.f247721a).j() / ((qq4.n) this.f247721a).g(), this.f247825w).a(canvas);
        }
        canvas.restore();
    }

    @Override // gk.b
    public void z(String str) {
        m2.j("MicroMsg.DoodleArtist", "forwardUndo >> editId: %s", str);
        u0 u0VarL = l();
        if (u0VarL == null) {
            m2.e("MicroMsg.DoodleArtist", "forwardUndo but model is null", null);
            return;
        }
        qe0.c cVarC = u0VarL.f335957i.c(str);
        if (cVarC == null) {
            m2.e("MicroMsg.DoodleArtist", "forwardUndo editData is null", null);
            return;
        }
        qe0.h hVar = qe0.h.f335880f;
        gf0.d dVar = cVarC.f335845d;
        if (cVarC.f335844c != hVar) {
            d().add(dVar);
            D(false);
            return;
        }
        ArrayList arrayList = cVarC.f335846e;
        if (arrayList != null) {
            m2.j("MicroMsg.DoodleArtist", "onForwardUndo eraser list", null);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((ul.e) d()).a((gf0.d) it.next());
            }
        } else if (dVar != null) {
            m2.j("MicroMsg.DoodleArtist", "onForwardUndo eraser single", null);
            ((ul.e) d()).a(dVar);
        }
        D(true);
    }
}
