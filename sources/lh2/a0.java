package lh2;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.rtmp.TXLiveConstants;
import dz0.w6;
import org.json.JSONException;
import pp2.f5;
import rg0.j1;
import tw4.e1;
import tw4.t4;

/* loaded from: classes9.dex */
public final class a0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyPersonV1UIC f298120d;

    public a0(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298120d = nearbyPersonV1UIC;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298120d;
        if (itemId == 1) {
            nearbyPersonV1UIC.f115163r = 4;
            nearbyPersonV1UIC.f115162q = false;
            j1.u().d().w(16386, Integer.valueOf(nearbyPersonV1UIC.f115163r));
            nearbyPersonV1UIC.L3();
        } else if (itemId == 2) {
            nearbyPersonV1UIC.f115163r = 3;
            nearbyPersonV1UIC.f115162q = false;
            j1.u().d().w(16386, Integer.valueOf(nearbyPersonV1UIC.f115163r));
            nearbyPersonV1UIC.L3();
        } else if (itemId == 3) {
            nearbyPersonV1UIC.f115163r = 1;
            nearbyPersonV1UIC.f115162q = false;
            j1.u().d().w(16386, Integer.valueOf(nearbyPersonV1UIC.f115163r));
            nearbyPersonV1UIC.L3();
        } else if (itemId == 4) {
            Intent intent = new Intent();
            intent.setClassName(nearbyPersonV1UIC.getActivity(), "com.tencent.mm.plugin.nearby.ui.NearbySayHiListUI");
            intent.putExtra("k_say_hi_type", 2);
            nearbyPersonV1UIC.getActivity().startActivityForResult(intent, TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
            p9 p9Var = q9.f100003a;
            AppCompatActivity activity = nearbyPersonV1UIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            p9Var.m(2, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
            ((w6) ((f5) n0.c(f5.class))).ke().Q("NearbyPeopleBubble");
        } else if (itemId == 5) {
            ((d60.e) ((e60.e) n0.c(e60.e.class))).getClass();
            nearbyPersonV1UIC.f298126e = new sb3.f(2, 0.0f, 0.0f, 0, 0, "", "");
            s1 s1VarD = j1.d();
            Object obj = nearbyPersonV1UIC.f298126e;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            s1VarD.g((n1) obj);
            nearbyPersonV1UIC.f115158m = e1.P(nearbyPersonV1UIC.getActivity(), nearbyPersonV1UIC.getString(R.string.f46545yv), nearbyPersonV1UIC.getString(R.string.h5z), true, true, new w(nearbyPersonV1UIC));
        }
        qh2.u.f337101a.a(menuItem.getItemId());
    }
}
