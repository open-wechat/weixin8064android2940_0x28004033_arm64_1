package od2;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import qb2.be;
import wq4.sf1;
import wq4.su1;
import wq4.zz1;
import y62.ta;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f318671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f318672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be f318673f;

    public x(y yVar, v vVar, be beVar) {
        this.f318671d = yVar;
        this.f318672e = vVar;
        this.f318673f = beVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicSearchAdapter$bindMusicItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f318671d;
        qb2.p pVarN3 = ((zd2.v0) yVar.f318702e.business(zd2.v0.class)).N3();
        boolean z16 = pVarN3.f334754e.size() < pVarN3.f334750a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "songId size:" + pVarN3.f334754e.size() + ", musicList id size:" + pVarN3.f334755f.size() + ", canAddMusic :" + z16, null);
        v vVar = this.f318672e;
        if (!z16) {
            tw4.u7.makeText(vVar.itemView.getContext(), vVar.itemView.getContext().getResources().getString(R.string.d4x), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicSearchAdapter$bindMusicItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        be beVar = this.f318673f;
        if (beVar.f334208c == 51) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicSearchAdapter$bindMusicItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        beVar.f334208c = 51;
        k72.m mVar = yVar.f318702e;
        su1 su1Var = new su1();
        su1 su1Var2 = beVar.f334206a;
        String string = su1Var2.getString(1);
        su1Var.set(1, string != null ? y.v(yVar, string) : null);
        String string2 = su1Var2.getString(2);
        su1Var.set(2, string2 != null ? y.v(yVar, string2) : null);
        su1Var.set(12, Integer.valueOf(su1Var2.getInteger(12)));
        su1Var.set(10, Integer.valueOf(su1Var2.getInteger(10)));
        su1Var.set(0, Integer.valueOf(su1Var2.getInteger(0)));
        su1Var.set(3, su1Var2.getString(3));
        su1Var.set(4, su1Var2.getString(4));
        su1Var.set(5, su1Var2.getString(5));
        su1Var.set(11, Boolean.valueOf(su1Var2.getBoolean(11)));
        su1Var.set(9, su1Var2.getString(9));
        su1Var.set(6, Boolean.valueOf(su1Var2.getBoolean(6)));
        su1Var.set(8, su1Var2.getString(8));
        su1Var.set(7, su1Var2.getString(7));
        be beVar2 = new be(su1Var, beVar.f334207b, beVar.f334208c, beVar.f334209d, beVar.f334210e);
        mVar.getClass();
        ((zd2.v0) mVar.business(zd2.v0.class)).N3().a(beVar2, false);
        aj0.b bVar = aj0.b.D2;
        Bundle bundle = new Bundle();
        su1 su1Var3 = beVar2.f334206a;
        bundle.putString("PARAM_FINDER_LIVE_MUSIC_ID", qb2.q.e(su1Var3));
        mVar.L3(bVar, bundle);
        long j16 = ((zd2.x0) mVar.business(zd2.x0.class)).f444317q.getLong(0);
        byte[] bArr = ((zd2.x0) mVar.business(zd2.x0.class)).f444314n;
        String strE = np2.c.e(mVar.B3());
        long j17 = ((zd2.x0) mVar.business(zd2.x0.class)).f444313m;
        sf1 sf1VarF = ((zd2.v0) mVar.business(zd2.v0.class)).N3().f();
        new rb2.d1(j16, bArr, strE, j17, sf1VarF, 3, new jd2.a(j16, bArr, strE, j17, sf1VarF)).j();
        ta taVar = (ta) mVar.controller(ta.class);
        if (taVar != null) {
            taVar.T3(zz1.kActionType_SetBackGroundMusic);
        }
        p62.a4 a4Var = p62.a4.f324613a;
        boolean zW4 = ((zd2.v0) mVar.business(zd2.v0.class)).W4();
        yc2.q2[] q2VarArr = yc2.q2.f434343d;
        a4Var.a(zW4, 2, qb2.q.e(su1Var3));
        WeImageView weImageView = vVar.f318626g;
        kotlin.jvm.internal.o.f(weImageView, "<get-musicFavTips>(...)");
        yVar.w(weImageView, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorMusicSearchAdapter$bindMusicItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
