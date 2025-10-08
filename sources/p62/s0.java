package p62;

import android.view.View;
import com.tencent.liteav.audio.TXAudioEffectManager;
import qb2.be;
import qb2.nc;

/* loaded from: classes3.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f325109d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od2.l f325110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(p1 p1Var, od2.l lVar) {
        super(3);
        this.f325109d = p1Var;
        this.f325110e = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        com.tencent.mm.plugin.finder.live.widget.u5 u5Var;
        TXAudioEffectManager.AudioMusicParam audioMusicParam;
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        be musicItem = (be) obj3;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(musicItem, "musicItem");
        p1 p1Var = this.f325109d;
        int i16 = ((zd2.v0) p1Var.f325032e.a(zd2.v0.class)).N3().f334753d;
        ei0.v0 v0VarF = nc.f334681a.f();
        Integer numValueOf = (v0VarF == null || (audioMusicParam = v0VarF.L) == null) ? null : Integer.valueOf(audioMusicParam.f27776id);
        String string = musicItem.f334206a.getString(7);
        od2.l lVar = this.f325110e;
        com.tencent.mm.sdk.platformtools.m2.j(lVar.f318343e, "itemClickListener curPlayPos:" + i16 + " newPos:" + iIntValue + " bgMusicId:" + numValueOf + " songPlayId:" + string, null);
        a4 a4Var = a4.f324613a;
        tb2.e eVar = p1Var.f325032e;
        if (iIntValue != i16) {
            j0.J2(this.f325109d, musicItem, iIntValue, false, 4, null);
            boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
            yc2.q2[] q2VarArr = yc2.q2.f434343d;
            a4Var.a(zW4, 8, ((zd2.v0) eVar.a(zd2.v0.class)).N3().e());
        } else {
            int i17 = musicItem.f334207b;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "changeState " + musicItem + " pos:" + iIntValue, null);
            if (i17 == 1) {
                p1Var.f(musicItem, iIntValue);
            } else if (i17 != 2) {
                j0.J2(p1Var, musicItem, iIntValue, false, 4, null);
                boolean zW42 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr2 = yc2.q2.f434343d;
                a4Var.a(zW42, 8, ((zd2.v0) eVar.a(zd2.v0.class)).N3().e());
            } else {
                p1Var.k(musicItem, iIntValue);
                boolean zW43 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr3 = yc2.q2.f434343d;
                a4Var.a(zW43, 8, ((zd2.v0) eVar.a(zd2.v0.class)).N3().e());
            }
        }
        int size = lVar.f318346h.size();
        lVar.notifyItemChanged(i16 + size);
        lVar.notifyItemChanged(size + iIntValue);
        k0 k0Var = p1Var.f325035h;
        if (k0Var != null && (u5Var = ((q1) k0Var).f325072i) != null) {
            u5Var.Q(true);
        }
        return oh5.f0.f319900a;
    }
}
