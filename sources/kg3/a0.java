package kg3;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;
import wq4.a21;
import wq4.j5;
import wq4.jp1;

/* loaded from: classes13.dex */
public final class a0 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f289166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j5 f289167b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f289168c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOnliveWidget f289169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOnliveWidget f289170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f289171f;

    public a0(b0 b0Var, j5 j5Var, TextView textView, FinderLiveOnliveWidget finderLiveOnliveWidget, FinderLiveOnliveWidget finderLiveOnliveWidget2, TextView textView2) {
        this.f289166a = b0Var;
        this.f289167b = j5Var;
        this.f289168c = textView;
        this.f289169d = finderLiveOnliveWidget;
        this.f289170e = finderLiveOnliveWidget2;
        this.f289171f = textView2;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        b0 b0Var = this.f289166a;
        if (j16 == 0) {
            m2.j(b0Var.f289183e, "query fail, liveId = 0", null);
        }
        j5 j5Var = this.f289167b;
        if (!j5Var.f402087f.equals(this.f289168c.getTag(R.id.bph))) {
            m2.j(b0Var.f289183e, "recycled", null);
            return;
        }
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var = (a21) obj;
            if (((jp1) a21Var.getCustom(1)) != null) {
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).H(j5Var.f402087f, (jp1) a21Var.getCustom(1));
                xi1.h hVar = xi1.h.f423997a;
                jp1 jp1Var = (jp1) a21Var.getCustom(1);
                FinderLiveOnliveWidget liveOnIcon = this.f289169d;
                kotlin.jvm.internal.o.f(liveOnIcon, "$liveOnIcon");
                FinderLiveOnliveWidget liveEndIcon = this.f289170e;
                kotlin.jvm.internal.o.f(liveEndIcon, "$liveEndIcon");
                hVar.j(jp1Var, liveOnIcon, liveEndIcon);
            }
        }
        String string = "";
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var2 = (a21) obj;
            if (!x8.K0(a21Var2.getString(4))) {
                string = a21Var2.getString(4);
                kotlin.jvm.internal.o.d(string);
            }
        }
        this.f289171f.setText(string);
    }
}
