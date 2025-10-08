package i22;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.ae;
import com.tencent.mm.plugin.finder.view.zd;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.qz;
import gf5.vc0;
import j42.o0;
import java.util.ArrayList;
import org.json.JSONException;
import pa0.f2;
import vj.ca;
import vj.j8;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266336d;

    public r(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC) {
        this.f266336d = finderMusicTopicHeaderUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        View contentView;
        jb2 jb2Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initFav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266336d;
        finderMusicTopicHeaderUIC.f96052h = !finderMusicTopicHeaderUIC.f96052h;
        finderMusicTopicHeaderUIC.g4();
        vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
        if (vr2Var != null && (jb2Var = (jb2) vr2Var.getCustom(19)) != null) {
            m2.j("FinderMusicTopicHeaderUIC", "handleClickFav: isLikeSong=" + finderMusicTopicHeaderUIC.f96052h + ", listen_song_id=" + ah0.v.t(jb2Var.getLong(11)) + ", hasCopyRight=" + finderMusicTopicHeaderUIC.S3(), null);
            Activity context = finderMusicTopicHeaderUIC.getContext();
            qz qzVar = new qz();
            qzVar.f243822d = ah0.v.t(jb2Var.getLong(11));
            boolean[] zArr = qzVar.f243837v;
            zArr[2] = true;
            vc0 vc0Var = vc0.TingScene_UnDefined;
            qzVar.f243832q = 1604;
            zArr[12] = true;
            qzVar.f243824f = !finderMusicTopicHeaderUIC.f96052h;
            zArr[3] = true;
            qzVar.f243826h = 2;
            zArr[6] = true;
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) finderMusicTopicHeaderUIC.P3().f319908e;
            qzVar.f243828m = baseFinderFeed != null ? ah0.v.t(baseFinderFeed.getItemId()) : "";
            zArr[8] = true;
            qzVar.f243831p = 3;
            zArr[11] = true;
            qzVar.f243825g = false;
            zArr[5] = true;
            ((f2) ((j8) n0.c(j8.class))).ma(new ca(context, qzVar, false, null, null, 28, null), null);
        }
        if (finderMusicTopicHeaderUIC.f96052h) {
            boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.N4).getValue()).p()).intValue() == 1;
            if (finderMusicTopicHeaderUIC.f96062u == null) {
                finderMusicTopicHeaderUIC.f96062u = new ae(finderMusicTopicHeaderUIC.getActivity(), new h0(finderMusicTopicHeaderUIC, z16));
            }
            ae aeVar = finderMusicTopicHeaderUIC.f96062u;
            if (aeVar != null) {
                if (z16) {
                    TextView textView = (TextView) aeVar.getContentView().findViewById(R.id.fth);
                    if (textView != null) {
                        textView.setText(R.string.f47828mr0);
                    }
                    TextView textView2 = (TextView) aeVar.getContentView().findViewById(R.id.ftg);
                    if (textView2 != null) {
                        textView2.setText(R.string.ms_);
                    }
                    TextView textView3 = (TextView) aeVar.getContentView().findViewById(R.id.ftg);
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                    }
                } else if (finderMusicTopicHeaderUIC.S3()) {
                    TextView textView4 = (TextView) aeVar.getContentView().findViewById(R.id.fth);
                    if (textView4 != null) {
                        textView4.setText(R.string.eqc);
                    }
                    TextView textView5 = (TextView) aeVar.getContentView().findViewById(R.id.ftg);
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                } else {
                    TextView textView6 = (TextView) aeVar.getContentView().findViewById(R.id.fth);
                    if (textView6 != null) {
                        textView6.setText(R.string.lev);
                    }
                    TextView textView7 = (TextView) aeVar.getContentView().findViewById(R.id.ftg);
                    if (textView7 != null) {
                        textView7.setVisibility(8);
                    }
                }
                aeVar.dismiss();
                aeVar.f123802g = -finderMusicTopicHeaderUIC.getActivity().getResources().getDimensionPixelOffset(R.dimen.f36462bl);
                LinearLayout musicTopicHeaderFav = finderMusicTopicHeaderUIC.Q3().f429346f;
                kotlin.jvm.internal.o.f(musicTopicHeaderFav, "musicTopicHeaderFav");
                if (!aeVar.f123801f) {
                    aeVar.getContentView().measure(0, 0);
                    aeVar.f123801f = true;
                }
                int height = musicTopicHeaderFav.getHeight();
                int width = musicTopicHeaderFav.getWidth();
                int[] iArr = new int[2];
                musicTopicHeaderFav.getLocationInWindow(iArr);
                int i16 = iArr[1] + height;
                int measuredWidth = ((iArr[0] + width) - aeVar.getContentView().getMeasuredWidth()) - aeVar.f123802g;
                aeVar.setAnimationStyle(R.style.f50134rl);
                aeVar.showAtLocation(musicTopicHeaderFav, 0, measuredWidth, i16);
                long j16 = aeVar.f123800e;
                if (j16 > 0 && (contentView = aeVar.getContentView()) != null) {
                    contentView.postDelayed(new zd(aeVar.f123803h), j16);
                }
            }
        } else {
            String string = ((Number) ((o32.g) ((oh5.n) a20.N4).getValue()).p()).intValue() == 1 ? finderMusicTopicHeaderUIC.getActivity().getResources().getString(R.string.mgf) : finderMusicTopicHeaderUIC.getActivity().getResources().getString(R.string.f47220cn5);
            kotlin.jvm.internal.o.d(string);
            com.tencent.mm.ui.widget.snackbar.j.b(string, null, finderMusicTopicHeaderUIC.getActivity(), null, null);
        }
        FinderMusicTopicHeaderUIC.c4(this.f266336d, 106, null, null, 0, 12, null);
        kotlin.jvm.internal.o.d(view);
        o0.d(view, "music_topic_page_like", "view_clk", false, finderMusicTopicHeaderUIC.O3(), null, 20, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initFav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
