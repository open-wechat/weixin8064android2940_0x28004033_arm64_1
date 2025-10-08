package com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import di5.a;
import hk1.b0;
import hk1.c0;
import hk1.d0;
import hk1.e0;
import hk1.o;
import java.util.Set;
import jk1.d;
import jk1.m;
import kotlin.Metadata;
import kotlinx.coroutines.l;
import p55.j;
import ph5.q1;
import ph5.z;
import tw4.u7;
import wq4.rf3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/personalcenter/recentread/BizPCRecentReadUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BizPCRecentReadUI extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f88625i = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f88627f;

    /* renamed from: e, reason: collision with root package name */
    public final String f88626e = "MicroMsg.BizPCRecentReadUI";

    /* renamed from: g, reason: collision with root package name */
    public final d f88628g = new d();

    /* renamed from: h, reason: collision with root package name */
    public final m f88629h = new m();

    public final void K6(rf3 rf3Var, boolean z16, a aVar) {
        if (rf3Var != null) {
            l.d(us4.m.b(this), null, null, new e0(this, rf3Var, z16, aVar, null), 3, null);
        } else {
            m2.j(this.f88626e, "oldSettingResp == null", null);
            u7.g(getContext(), getString(R.string.f46739am4));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44324kx;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{o.class, b0.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j(this.f88626e, "onCreate", null);
        this.f88627f = getIntent().getLongExtra("biz_time_line_line_session_id", 0L);
        setMMTitle(getResources().getString(R.string.als));
        hideActionbarLine();
        setBackBtn(new c0(this));
        j bounceView = getBounceView();
        if (bounceView != null) {
            bounceView.setBgColor(getResources().getColor(R.color.f35332c));
        }
        addIconOptionMenu(0, R.string.f45785cf, R.raw.icons_outlined_more, new d0(this));
    }
}
