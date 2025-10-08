package e32;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import sf2.r1;
import tw4.g4;
import tw4.o4;
import wq4.al2;
import wq4.sm;

/* loaded from: classes2.dex */
public final class d implements o4 {

    /* renamed from: d */
    public final /* synthetic */ Resources f218147d;

    /* renamed from: e */
    public final /* synthetic */ boolean f218148e;

    /* renamed from: f */
    public final /* synthetic */ sm f218149f;

    /* renamed from: g */
    public final /* synthetic */ boolean f218150g;

    /* renamed from: h */
    public final /* synthetic */ al2 f218151h;

    /* renamed from: i */
    public final /* synthetic */ r1 f218152i;

    /* renamed from: m */
    public final /* synthetic */ l0 f218153m;

    /* renamed from: n */
    public final /* synthetic */ boolean f218154n;

    public d(Resources resources, boolean z16, sm smVar, boolean z17, al2 al2Var, r1 r1Var, l0 l0Var, boolean z18) {
        this.f218147d = resources;
        this.f218148e = z16;
        this.f218149f = smVar;
        this.f218150g = z17;
        this.f218151h = al2Var;
        this.f218152i = r1Var;
        this.f218153m = l0Var;
        this.f218154n = z18;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ArrayList arrayList = new ArrayList();
        a20 a20Var = a20.f118939a;
        boolean zBooleanValue = ((Boolean) a20Var.z().p()).booleanValue();
        Resources resources = this.f218147d;
        if (zBooleanValue) {
            g4Var.f(13, resources.getString(R.string.nze));
            arrayList.add(5);
        }
        boolean z16 = this.f218148e;
        sm smVar = this.f218149f;
        if (z16) {
            if (smVar.getInteger(6) == 0) {
                g4Var.f(2, resources.getString(R.string.gu6));
                g4Var.f(1, resources.getString(R.string.gu3));
                if (this.f218150g) {
                    g4Var.f(4, resources.getString(R.string.cms));
                } else {
                    g4Var.f(3, resources.getString(R.string.cmr));
                }
                arrayList.add(6);
                arrayList.add(7);
            } else {
                g4Var.f(1, resources.getString(R.string.gu3));
            }
        } else if (smVar.getInteger(6) == 1) {
            if (((Boolean) a20Var.z().p()).booleanValue()) {
                g4Var.f(12, resources.getString(R.string.nzh));
                arrayList.add(8);
            }
            g4Var.f(1, resources.getString(R.string.gu3));
        } else {
            if (((Boolean) a20Var.z().p()).booleanValue()) {
                g4Var.f(12, resources.getString(R.string.nzh));
                arrayList.add(8);
            }
            g4Var.f(2, resources.getString(R.string.gu6));
            arrayList.add(6);
        }
        x.a(x.f218289a, "finder_barrage_comments_options_menu", this.f218151h, this.f218149f, this.f218152i, "view_exp", ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null), this.f218153m, this.f218148e, this.f218154n);
    }
}
