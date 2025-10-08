package com.tencent.mm.feature.brandecs.timeline.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oq4.l;
import ph5.b0;
import ph5.c0;
import qo4.l1;
import rd5.t0;
import rd5.u0;
import rj1.c;
import rj1.i;
import tw4.c9;
import ue.n;
import xi1.a0;
import yu.b;
import yu.d;
import yu.e;
import yu.f;
import yu.g;
import yu.h;
import yu.j;
import yu.k;
import yu.m;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/feature/brandecs/timeline/ui/EcsTLTestUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lue/n;", "Landroid/view/View;", "view", "Loh5/f0;", "onClick", "<init>", "()V", "yu/a", "plugin-brandecs_release"}, k = 1, mv = {1, 9, 0})
@c9
/* loaded from: classes6.dex */
public final class EcsTLTestUI extends MMActivity implements n {

    /* renamed from: e, reason: collision with root package name */
    public final String f62121e = "MicroMsg.EcsTLTestUI";

    /* renamed from: f, reason: collision with root package name */
    public final r4 f62122f = r4.M("brandService");

    public static final void K6(EcsTLTestUI ecsTLTestUI) {
        ecsTLTestUI.getClass();
        if (i.f346490c) {
            a.makeText(a3.f181960a, "Success! WeChat will kill self in 1 second...", 1).show();
            u0 u0Var = t0.f344539d;
            c cVar = c.f346472d;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(cVar, 1000L, false);
        } else {
            m2.s("MicroMsg.BizProcessorCommand", "should not autoReboot now.", null);
        }
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 0);
        l.u(ecsTLTestUI, ".ui.LauncherUI", intent, null);
    }

    public static final void L6(EcsTLTestUI ecsTLTestUI, int i16) {
        ecsTLTestUI.getClass();
        r4.H("WebCanvasStorage").x("BizTimeLineAdPkgPreviewMode", i16);
        r4.H("SurfacePackageDownloadStorage").x("PkgPreviewMode", i16);
    }

    public final void M6(List list, Context context, di5.a aVar) {
        i1 i1Var = new i1(context, 1, false);
        i1Var.f198461i = new d(list);
        i1Var.f198469q = new e(list, aVar);
        i1Var.q(" ", 1, 0);
        i1Var.O1 = true;
        i1Var.u();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e1r;
    }

    public final void onClick(View view) {
        o.g(view, "view");
        int id6 = view.getId();
        if (id6 == R.id.tgg) {
            M6(c0.i(new yu.a("\u9884\u89c8\u72b6\u6001", new f(this)), new yu.a("\u53d1\u5e03\u72b6\u6001-\u5ffd\u7565\u9891\u63a7", new g(this)), new yu.a("\u53d1\u5e03\u72b6\u6001", new h(this)), new yu.a("\u6e05\u7406\u672c\u5730\u4ee3\u7801\u5305", new yu.i(this)), new yu.a("\u4ee3\u7801\u5305\u7248\u672c-\u65e7\u6846\u67b6", new j(this)), new yu.a("\u4ee3\u7801\u5305\u7248\u672c-mb\u4ee3\u7801\u5305", new k(this))), this, yu.l.f439709d);
        } else if (id6 == R.id.tgf) {
            M6(b0.c(new yu.a("\u63d2\u5165\u52a8\u6001\u5361\u7247", m.f439710d)), this, yu.c.f439699d);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l1.c(this);
        setMMTitle(R.string.f48354gv3);
        if (a0.f423968a.a()) {
            setBackBtn(new b(this));
        } else {
            m2.e(this.f62121e, "Not test env, finish now!!!", null);
            finish();
        }
    }
}
