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
public final class z implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f289402a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j5 f289403b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f289404c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOnliveWidget f289405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveOnliveWidget f289406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f289407f;

    public z(b0 b0Var, j5 j5Var, TextView textView, FinderLiveOnliveWidget finderLiveOnliveWidget, FinderLiveOnliveWidget finderLiveOnliveWidget2, TextView textView2) {
        this.f289402a = b0Var;
        this.f289403b = j5Var;
        this.f289404c = textView;
        this.f289405d = finderLiveOnliveWidget;
        this.f289406e = finderLiveOnliveWidget2;
        this.f289407f = textView2;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) throws Resources.NotFoundException {
        b0 b0Var = this.f289402a;
        if (j16 == 0) {
            m2.j(b0Var.f289183e, "query fail, liveId = 0", null);
        }
        j5 j5Var = this.f289403b;
        if (!j5Var.f402087f.equals(this.f289404c.getTag(R.id.bph))) {
            m2.j(b0Var.f289183e, "recycled", null);
            return;
        }
        if (obj != null && (obj instanceof a21)) {
            a21 a21Var = (a21) obj;
            if (((jp1) a21Var.getCustom(1)) != null) {
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).H(j5Var.f402087f, (jp1) a21Var.getCustom(1));
                xi1.h hVar = xi1.h.f423997a;
                jp1 jp1Var = (jp1) a21Var.getCustom(1);
                FinderLiveOnliveWidget liveOnIcon = this.f289405d;
                kotlin.jvm.internal.o.f(liveOnIcon, "$liveOnIcon");
                FinderLiveOnliveWidget liveEndIcon = this.f289406e;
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
        boolean zK0 = x8.K0(string);
        TextView textView = this.f289407f;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setText(string);
            textView.setVisibility(0);
        }
    }
}
