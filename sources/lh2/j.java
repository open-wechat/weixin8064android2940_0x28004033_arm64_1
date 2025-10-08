package lh2;

import android.content.Intent;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.rtmp.TXLiveConstants;
import dz0.w6;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.f5;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298156d;

    public j(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298156d = nearbyPersonV1UIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$getSayHiLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298156d;
        ListView listView = nearbyPersonV1UIC.f115156h;
        kotlin.jvm.internal.o.d(listView);
        listView.removeHeaderView(nearbyPersonV1UIC.f115157i);
        nearbyPersonV1UIC.f115157i = null;
        Intent intent = new Intent();
        intent.setClassName(nearbyPersonV1UIC.getActivity(), "com.tencent.mm.plugin.nearby.ui.NearbySayHiListUI");
        intent.putExtra("k_say_hi_type", 2);
        intent.putExtra("show_clear_header", true);
        nearbyPersonV1UIC.getActivity().startActivityForResult(intent, TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
        p9 p9Var = q9.f100003a;
        AppCompatActivity activity = nearbyPersonV1UIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        p9Var.m(2, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
        ((w6) ((f5) n0.c(f5.class))).ke().Q("NearbyPeopleBubble");
        qh2.u.f337101a.b(12L);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$getSayHiLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
