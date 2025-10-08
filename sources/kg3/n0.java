package kg3;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import wq4.a21;
import wq4.j5;
import wq4.jp1;
import yy0.t1;

/* loaded from: classes13.dex */
public final class n0 implements s00.u0 {

    /* renamed from: a */
    public final /* synthetic */ p0 f289300a;

    /* renamed from: b */
    public final /* synthetic */ j5 f289301b;

    /* renamed from: c */
    public final /* synthetic */ TextView f289302c;

    /* renamed from: d */
    public final /* synthetic */ FinderLiveOnliveWidget f289303d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveOnliveWidget f289304e;

    /* renamed from: f */
    public final /* synthetic */ TextView f289305f;

    public n0(p0 p0Var, j5 j5Var, TextView textView, FinderLiveOnliveWidget finderLiveOnliveWidget, FinderLiveOnliveWidget finderLiveOnliveWidget2, TextView textView2) {
        this.f289300a = p0Var;
        this.f289301b = j5Var;
        this.f289302c = textView;
        this.f289303d = finderLiveOnliveWidget;
        this.f289304e = finderLiveOnliveWidget2;
        this.f289305f = textView2;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        p0 p0Var = this.f289300a;
        if (j16 == 0) {
            m2.j(p0Var.f289320g, "query fail, liveId = 0", null);
        }
        j5 j5Var = this.f289301b;
        if (!j5Var.f402087f.equals(this.f289302c.getTag(R.id.bph))) {
            m2.j(p0Var.f289320g, "recycled", null);
            return;
        }
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var = (a21) obj;
            if (((jp1) a21Var.getCustom(1)) != null) {
                xi1.h hVar = xi1.h.f423997a;
                jp1 jp1Var = (jp1) a21Var.getCustom(1);
                FinderLiveOnliveWidget liveOnIcon = this.f289303d;
                kotlin.jvm.internal.o.f(liveOnIcon, "$liveOnIcon");
                FinderLiveOnliveWidget liveEndIcon = this.f289304e;
                kotlin.jvm.internal.o.f(liveEndIcon, "$liveEndIcon");
                hVar.j(jp1Var, liveOnIcon, liveEndIcon);
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).H(j5Var.f402087f, (jp1) a21Var.getCustom(1));
            }
        }
        String string = "";
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var2 = (a21) obj;
            if (!t1.b(a21Var2.getString(4))) {
                string = a21Var2.getString(4);
                kotlin.jvm.internal.o.d(string);
            }
        }
        boolean zB = t1.b(string);
        TextView textView = this.f289305f;
        if (zB) {
            textView.setVisibility(8);
        } else {
            textView.setText(string);
            textView.setVisibility(0);
        }
    }
}
