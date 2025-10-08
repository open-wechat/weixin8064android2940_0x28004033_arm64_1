package com.tencent.mm.mj_template.album_template.multi_template;

import android.os.Bundle;
import bs0.d0;
import bs0.e0;
import bs0.f0;
import bs0.g0;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.report.MaasPageFinderReporter;
import com.tencent.mm.ui.MMComposeActivity;
import com.tencent.mm.ui.n9;
import d05.a0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import oh5.g;
import oh5.h;
import oh5.n;
import os0.l;
import p55.d;
import ph5.z;
import qo4.l1;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_template/album_template/multi_template/MaasAlbumMultiTemplatePreviewUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes12.dex */
public final class MaasAlbumMultiTemplatePreviewUI extends MMComposeActivity {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f65647g = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f65648e = h.a(g0.f17616d);

    /* renamed from: f, reason: collision with root package name */
    public final g f65649f = h.a(new f0(this));

    public final MaasPageFinderReporter K6() {
        return (MaasPageFinderReporter) ((n) this.f65649f).getValue();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44038c4;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{d0.class, a0.a(i0.a(l.class))});
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        getLifecycle().a(K6());
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        s63.d.f352260a = true;
        n9.d(this);
        getWindow().setFormat(-3);
        hideTitleView();
        setLightNavigationbarIcon();
        d0 d0Var = (d0) d05.z.f207384a.a(this).e(d0.class);
        if (d0Var != null) {
            d0Var.f17610y.f65979s = new e0(this);
        }
    }
}
