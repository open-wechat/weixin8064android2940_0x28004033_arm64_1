package kg3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMNeat7extView;
import rg0.j1;
import wq4.b5;
import wq4.d5;
import wq4.j5;
import wq4.jp1;
import yy0.t1;

/* loaded from: classes13.dex */
public final class x0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final String f289387f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f289388g;

    /* renamed from: h, reason: collision with root package name */
    public final MMNeat7extView f289389h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f289390i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f289391m;

    /* renamed from: n, reason: collision with root package name */
    public final View f289392n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(View itemView, ig3.j outAdapter, b5 baseInfo) {
        super(itemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289387f = "SmallLiveViewHolder";
        this.f289388g = itemView.getContext();
        this.f289389h = (MMNeat7extView) itemView.findViewById(R.id.dyv);
        this.f289390i = (TextView) itemView.findViewById(R.id.dyw);
        this.f289391m = (ImageView) itemView.findViewById(R.id.dys);
        this.f289392n = itemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) throws Exception {
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        d5 d5Var = dataModel.f289196b;
        if (d5Var.P == null) {
            m2.j(this.f289387f, "detailInfo.finder_live == null", null);
            return;
        }
        ig3.f fVar = ig3.f.f269927g;
        boolean z17 = false;
        View view = this.f289392n;
        if (itemStatus == fVar) {
            bv3.y0.o(view, true);
        } else {
            bv3.y0.o(view, false);
        }
        j5 finder_live = d5Var.P;
        kotlin.jvm.internal.o.f(finder_live, "finder_live");
        if (!t1.b(d5Var.f397109n) && !t1.b(d5Var.L)) {
            z17 = true;
        }
        t tVar = t.f289346a;
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        tVar.b(itemView, i16);
        jp1 jp1VarF = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).f(finder_live.f402087f);
        String str = z17 ? d5Var.f397101d : finder_live.f402090i;
        xi1.h hVar = xi1.h.f423997a;
        MMNeat7extView mMNeat7extView = this.f289389h;
        kotlin.jvm.internal.o.d(mMNeat7extView);
        hVar.k(jp1VarF, mMNeat7extView, str);
        mMNeat7extView.setTag(R.id.bph, finder_live.f402087f);
        hVar.f(finder_live.f402086e, finder_live.f402087f, new v0(this, finder_live, str));
        String str2 = z17 ? d5Var.f397109n : finder_live.f402096r.f399623d;
        wu0.f fVar2 = new wu0.f();
        fVar2.f417296q = R.drawable.f37803hk;
        fVar2.f417282c = true;
        vu0.a.b().h(str2, this.f289391m, fVar2.a());
        yi1.e.h(yi1.e.f437041a, this.f289391m, is4.a.b(this.f289388g, 2), false, false, 12, null);
        this.itemView.setOnClickListener(new w0(finder_live, this));
    }
}
