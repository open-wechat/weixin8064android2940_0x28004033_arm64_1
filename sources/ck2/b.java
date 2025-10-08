package ck2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.replay.shopping.FinderLiveShoppingReplayPluginLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.na;
import ek2.d0;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.b0;
import v52.f1;
import wq4.jp1;
import wq4.zg0;
import zb5.e0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f24584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f24585e;

    public b(c cVar, k0 k0Var) {
        this.f24584d = cVar;
        this.f24585e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f0 f0Var;
        d0 uiClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/shopping/FinderLiveShoppingReplayDecorateUIC$initPlugins$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f24584d;
        FinderObject finderObject = ((v0) cVar.c(v0.class)).f444180m;
        if (finderObject != null) {
            if (x8.D0(finderObject.getUsername(), np2.c.e(cVar.f424185b))) {
                m mVarC = n0.c(na.class);
                o.f(mVarC, "getService(...)");
                na naVar = (na) mVarC;
                AppCompatActivity appCompatActivity = cVar.f424185b;
                long id6 = finderObject.getId();
                String objectNonceId = finderObject.getObjectNonceId();
                String str = objectNonceId == null ? "" : objectNonceId;
                jp1 liveInfo = finderObject.getLiveInfo();
                if (liveInfo == null) {
                    liveInfo = new jp1();
                }
                na.n4(naVar, appCompatActivity, id6, str, liveInfo, null, null, null, null, finderObject.getSessionBuffer(), null, null, 1776, null);
            } else {
                zg0 zg0Var = new zg0();
                zg0Var.set(0, "");
                zg0Var.set(1, "");
                zg0Var.set(2, Boolean.FALSE);
                zg0Var.set(3, -1);
                zg0Var.set(4, -1);
                zg0Var.set(5, -1);
                zg0Var.set(6, null);
                ((f1) ((e0) n0.c(e0.class))).ma(cVar.f424185b, null, b0.c(finderObject), 0, zg0Var, null);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e(cVar.f24586d, "gotoFinderLive error finderObject is null!", null);
        }
        k0 k0Var = cVar.f424186c;
        if (k0Var != null) {
            k0Var.finish();
        }
        k0 k0Var2 = this.f24585e;
        FinderLiveShoppingReplayPluginLayout finderLiveShoppingReplayPluginLayout = k0Var2 instanceof FinderLiveShoppingReplayPluginLayout ? (FinderLiveShoppingReplayPluginLayout) k0Var2 : null;
        if (finderLiveShoppingReplayPluginLayout != null && (uiClickListener = finderLiveShoppingReplayPluginLayout.getUiClickListener()) != null) {
            uiClickListener.c(xb5.o.f422300i);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/shopping/FinderLiveShoppingReplayDecorateUIC$initPlugins$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
