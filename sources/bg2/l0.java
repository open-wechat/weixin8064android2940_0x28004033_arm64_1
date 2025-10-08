package bg2;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.nearby.live.square.page.NearbyLiveSquareTabFragment;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import wq4.d22;
import wq4.i52;
import wq4.t71;

/* loaded from: classes9.dex */
public final class l0 implements y00.j0 {

    /* renamed from: a */
    public final /* synthetic */ fg2.i0 f15559a;

    /* renamed from: b */
    public final /* synthetic */ v0 f15560b;

    public l0(fg2.i0 i0Var, v0 v0Var) {
        this.f15559a = i0Var;
        this.f15560b = v0Var;
    }

    @Override // y00.j0
    public void a(j5 feed, JSONObject jsonObject, int i16) throws JSONException {
        i52 i52Var;
        i52 i52Var2;
        i52 i52Var3;
        d22 d22Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        bh2.l lVar = bh2.l.f15935a;
        Context context = this.f15559a.f229072a;
        t71 t71Var = b.f15489x;
        int integer = (t71Var == null || (d22Var = (d22) t71Var.getCustom(11)) == null) ? 0 : d22Var.getInteger(0);
        v0 v0Var = this.f15560b;
        Fragment fragment = v0Var.f15647m;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment = fragment instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment : null;
        int integer2 = (nearbyLiveSquareTabFragment == null || (i52Var3 = nearbyLiveSquareTabFragment.f114605s) == null) ? 0 : i52Var3.getInteger(0);
        Fragment fragment2 = v0Var.f15647m;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment2 = fragment2 instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment2 : null;
        int integer3 = (nearbyLiveSquareTabFragment2 == null || (i52Var2 = nearbyLiveSquareTabFragment2.f114606t) == null) ? 0 : i52Var2.getInteger(0);
        Fragment fragment3 = v0Var.f15647m;
        NearbyLiveSquareTabFragment nearbyLiveSquareTabFragment3 = fragment3 instanceof NearbyLiveSquareTabFragment ? (NearbyLiveSquareTabFragment) fragment3 : null;
        lVar.a(context, i16, feed, jsonObject, integer, integer2, integer3, ((nearbyLiveSquareTabFragment3 == null || (i52Var = nearbyLiveSquareTabFragment3.f114605s) == null) ? 0 : i52Var.getInteger(0)) != 0);
    }
}
