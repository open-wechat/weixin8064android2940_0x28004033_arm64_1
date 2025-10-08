package xj2;

import android.content.res.Configuration;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import com.tencent.mm.ui.component.UIComponent;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class m1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public s0 f424192d;

    /* renamed from: e, reason: collision with root package name */
    public FinderLiveReplayViewCallback f424193e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ayc;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() throws JSONException {
        u0 u0Var = k1.f424159r;
        dk2.j jVar = (dk2.j) u0Var.a().e(dk2.j.class);
        if (!(jVar != null && jVar.f212135x)) {
            dk2.j jVar2 = (dk2.j) u0Var.a().e(dk2.j.class);
            if (jVar2 != null) {
                jVar2.M3(true);
            }
            return super.onBackPressed();
        }
        zd2.v0 v0Var = (zd2.v0) u0Var.a().e(zd2.v0.class);
        if (v0Var != null) {
            v0Var.E1 = false;
        }
        u0Var.b();
        getActivity().finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout;
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424193e;
        if (finderLiveReplayViewCallback == null || (finderLiveReplayPluginLayout = finderLiveReplayViewCallback.f117990n.f424242a) == null) {
            return;
        }
        finderLiveReplayPluginLayout.onConfigurationChanged(newConfig);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0252  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.m1.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        s0 s0Var = this.f424192d;
        if (s0Var != null) {
            s0Var.onDetach();
        }
    }
}
