package i22;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import wq4.jb2;
import wq4.sn2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f266320d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderMusicTopicHeaderUIC f266321e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f266322f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f266323g;

    public k(List list, FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f266320d = list;
        this.f266321e = finderMusicTopicHeaderUIC;
        this.f266322f = i16;
        this.f266323g = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = this.f266320d;
        int integer = ((sn2) list.get(0)).getInteger(1);
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = this.f266321e;
        if (integer == 1) {
            FinderContact finderContact = (FinderContact) ((sn2) list.get(0)).getCustom(0);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            String str = username;
            boolean z16 = str.length() > 0;
            g gVar = FinderMusicTopicHeaderUIC.f96050w;
            if (z16) {
                g.b(gVar, finderMusicTopicHeaderUIC.getActivity(), str, null, 4, null);
            } else {
                gVar.a(finderMusicTopicHeaderUIC.getContext(), (sn2) list.get(0));
            }
        }
        j22.a aVar = j22.a.f276204a;
        Activity context = finderMusicTopicHeaderUIC.getContext();
        vr2 vr2Var = (vr2) finderMusicTopicHeaderUIC.f11289d;
        aVar.b(context, 1, vr2Var != null ? (jb2) vr2Var.getCustom(19) : null, this.f266322f, (String) this.f266323g.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/music/uic/FinderMusicTopicHeaderUIC$initArtist$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
