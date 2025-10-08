package i22;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.profile.uic.y5;
import com.tencent.mm.plugin.finder.storage.h70;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.vc0;
import j42.o0;
import java.util.ArrayList;
import org.json.JSONException;
import ph5.b1;
import wq4.bb2;
import wq4.jb2;
import wq4.rh4;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bb2 f266341e;

    public u(FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, bb2 bb2Var) {
        this.f266340d = finderMusicTopicHeaderUIC;
        this.f266341e = bb2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        jb2 jb2Var;
        bb2 bb2Var;
        jb2 jb2Var2;
        bb2 bb2Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initMusic$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266340d;
        FinderMusicTopicHeaderUIC.c4(finderMusicTopicHeaderUIC, 103, b1.d(new oh5.l("play_state", Integer.valueOf(finderMusicTopicHeaderUIC.W3() ? 1 : 0))), null, 0, 12, null);
        kotlin.jvm.internal.o.d(view);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC2 = this.f266340d;
        o0.d(view, "musician_play", "view_clk", false, finderMusicTopicHeaderUIC2.O3(), null, 20, null);
        if (finderMusicTopicHeaderUIC2.f96053i) {
            m2.j("FinderMusicTopicHeaderUIC", "click song cover, switch on, playFeedVideoBgm", null);
            FinderMusicTopicHeaderUIC.J3(finderMusicTopicHeaderUIC2);
        } else if (finderMusicTopicHeaderUIC2.S3()) {
            StringBuilder sb6 = new StringBuilder("click song cover, switch off, playMusicWithTing, hasCopyright = ");
            sb6.append(finderMusicTopicHeaderUIC2.S3());
            sb6.append(", mediaStreamingUrl = ");
            vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC2.f11289d;
            sb6.append((vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null || (bb2Var2 = (bb2) jb2Var2.getCustom(3)) == null) ? null : bb2Var2.getString(5));
            m2.j("FinderMusicTopicHeaderUIC", sb6.toString(), null);
            finderMusicTopicHeaderUIC2.getClass();
            m2.j("FinderMusicTopicHeaderUIC", "playMusicWithTing", null);
            vr2 vr2Var2 = (vr2) finderMusicTopicHeaderUIC2.f11289d;
            if (vr2Var2 != null && (jb2Var = (jb2) vr2Var2.getCustom(19)) != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null) {
                boolean zV3 = finderMusicTopicHeaderUIC2.V3();
                h70 h70Var = h70.f119756a;
                if (zV3) {
                    h70Var.a("", finderMusicTopicHeaderUIC2.S3());
                } else {
                    if (finderMusicTopicHeaderUIC2.W3()) {
                        finderMusicTopicHeaderUIC2.Y3();
                    }
                    finderMusicTopicHeaderUIC2.e4(bb2Var);
                    Activity context = finderMusicTopicHeaderUIC2.getContext();
                    boolean zS3 = finderMusicTopicHeaderUIC2.S3();
                    kotlin.jvm.internal.o.g(context, "context");
                    String string = bb2Var.getString(0);
                    String str = string == null ? "" : string;
                    rh4 rh4Var = new rh4();
                    rh4Var.set(4, bb2Var.getString(3));
                    rh4Var.set(5, bb2Var.getString(4));
                    rh4Var.set(10, Integer.valueOf(bb2Var.getInteger(9)));
                    rh4Var.set(14, bb2Var.getString(2));
                    rh4Var.set(16, bb2Var.getString(1));
                    rh4Var.set(13, bb2Var.getString(1));
                    rh4Var.set(2, bb2Var.getString(1));
                    String string2 = bb2Var.getString(0);
                    rh4Var.set(11, string2 != null ? string2 : "");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    ((y5) zVar.a((AppCompatActivity) context).a(y5.class)).B3();
                    h70Var.i(context, bb2Var, str, 0, rh4Var, zS3, vc0.TingScene_FinderMusicEvent);
                }
            }
        } else {
            m2.j("FinderMusicTopicHeaderUIC", "click song cover, switch off, playFeedVideoBgm", null);
            FinderMusicTopicHeaderUIC.J3(finderMusicTopicHeaderUIC2);
        }
        if (this.f266341e != null) {
            j22.a aVar = j22.a.f276204a;
            Activity context2 = finderMusicTopicHeaderUIC2.getContext();
            vr2 vr2Var3 = (vr2) finderMusicTopicHeaderUIC2.f11289d;
            j22.a.a(aVar, context2, "music_play", 1, 0, vr2Var3 != null ? (jb2) vr2Var3.getCustom(19) : null, null, 40, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initMusic$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
