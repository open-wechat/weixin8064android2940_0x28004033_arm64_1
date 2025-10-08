package xk2;

import android.app.Activity;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveShoppingManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.z;
import kotlin.jvm.internal.o;
import qb2.nc;
import wq4.ts5;

/* loaded from: classes3.dex */
public final class a implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f424406a;

    public a(e eVar) {
        this.f424406a = eVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        e eVar = this.f424406a;
        m2.j(eVar.f424421b, "onReceiveValue value" + str, null);
        if (x8.K0(str)) {
            return;
        }
        lf0.g gVar = new lf0.g(str);
        int iOptInt = gVar.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        gVar.optString("appId");
        gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        gVar.optString("shopWindowId");
        gVar.optString("sceneNote");
        gVar.optInt("shareMode");
        gVar.optLong("productId");
        if (iOptInt == 0) {
            Activity context = eVar.f424420a;
            o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            e eVar2 = ((al2.a) zVar.a((AppCompatActivity) context).a(al2.a.class)).f4141d;
            if (eVar2 != null) {
                tb2.e eVar3 = nc.E;
                ts5 ts5Var = eVar2.f424425f;
                if (eVar3 == null || ts5Var == null) {
                    return;
                }
                Activity activity = eVar2.f424420a;
                o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.ui.FinderLiveShoppingManagerUI");
                kotlinx.coroutines.l.d(((FinderLiveShoppingManagerUI) activity).f103628s, null, null, new d(eVar2, eVar3, ts5Var, null), 3, null);
            }
        }
    }
}
