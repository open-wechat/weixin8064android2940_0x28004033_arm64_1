package com.tencent.mm.mj_template.album_template.single_template;

import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.o;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mj_template.api.MJTemplateSession;
import com.tencent.mm.mj_template.api.MaasAlbumTemplateRequestParams;
import com.tencent.mm.mj_template.report.MaasPageFinderReporter;
import com.tencent.mm.ui.MMComposeActivity;
import com.tencent.mm.ui.n9;
import d05.a0;
import ds0.b;
import ds0.c;
import ds0.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import lq1.v;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONException;
import os0.l;
import p55.d;
import ph5.z;
import qo4.l1;
import tw4.a;
import wq4.gm6;
import xs0.l2;
import xs0.v2;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/mj_template/album_template/single_template/MaasAlbumTemplatePreviewUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "ds0/a", "ds0/b", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes4.dex */
public final class MaasAlbumTemplatePreviewUI extends MMComposeActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final ds0.a f65650h = new ds0.a(null);

    /* renamed from: e, reason: collision with root package name */
    public final g f65651e = h.a(new ds0.d(this));

    /* renamed from: f, reason: collision with root package name */
    public final g f65652f = h.a(e.f215728d);

    /* renamed from: g, reason: collision with root package name */
    public final g f65653g = h.a(new c(this));

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44044ca;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Class[] clsArr = new Class[2];
        clsArr[0] = ((b) ((n) this.f65651e).getValue()) == b.f215723d ? v2.class : l2.class;
        clsArr[1] = a0.a(i0.a(l.class));
        return z.y0(clsArr);
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        MJTemplateSession mJTemplateSession;
        gm6 gm6Var;
        l1.f(this);
        n0.c(fs0.g.class);
        super.onCreate(bundle);
        if (((b) ((n) this.f65651e).getValue()) == b.f215724e) {
            o lifecycle = getLifecycle();
            String str = (String) ((n) this.f65652f).getValue();
            Intent intent = getIntent();
            kotlin.jvm.internal.o.f(intent, "getIntent(...)");
            MaasPageFinderReporter maasPageFinderReporter = new MaasPageFinderReporter(str, 133, "shoot_same_video", intent);
            MaasAlbumTemplateRequestParams maasAlbumTemplateRequestParams = (MaasAlbumTemplateRequestParams) ((n) this.f65653g).getValue();
            String str2 = (maasAlbumTemplateRequestParams == null || (mJTemplateSession = maasAlbumTemplateRequestParams.f65668e) == null || (gm6Var = (gm6) ((n) mJTemplateSession.f65661f).getValue()) == null) ? null : gm6Var.f400051d;
            if (str2 == null) {
                str2 = "";
            }
            maasPageFinderReporter.f65707o.put("templateId", str2);
            maasPageFinderReporter.a("activityid", getIntent().getLongExtra("key_topic_id", 0L));
            lifecycle.a(maasPageFinderReporter);
        }
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        s63.d.f352260a = true;
        n9.d(this);
        getWindow().setFormat(-3);
        hideTitleView();
        setLightNavigationbarIcon();
        ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.MaasAlbumTemplatePreviewUI);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        vr0.h hVar = vr0.h.f385616a;
    }
}
