package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI;
import com.tencent.mm.plugin.finder.activity.poi.uic.b1;
import com.tencent.mm.plugin.finder.activity.poi.uic.m1;
import com.tencent.mm.plugin.finder.activity.poi.uic.n1;
import java.io.Serializable;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import pp2.l8;
import wq4.zg2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/poi/ui/FinderNewPoiUI;", "Lcom/tencent/mm/plugin/finder/activity/base/ui/BaseProfileUI;", "Lwq4/zg2;", "<init>", "()V", "com/tencent/mm/plugin/finder/activity/poi/ui/l", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public class FinderNewPoiUI extends BaseProfileUI<zg2> {

    /* renamed from: r, reason: collision with root package name */
    public boolean f96109r;

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.b
    public int H2() {
        return R.layout.b4h;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("key_from_type") : null;
        l8 l8Var = serializableExtra instanceof l8 ? (l8) serializableExtra : null;
        Serializable serializableExtra2 = intent != null ? intent.getSerializableExtra("key_half_screen_mode") : null;
        q22.a aVar = serializableExtra2 instanceof q22.a ? (q22.a) serializableExtra2 : null;
        if (l8Var == l8.f329501e) {
            return 81;
        }
        return aVar == q22.a.f332540f ? 303 : 26;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{m1.class, com.tencent.mm.plugin.finder.activity.poi.uic.a.class, com.tencent.mm.plugin.finder.activity.poi.uic.u0.class, n1.class, b1.class, com.tencent.mm.plugin.finder.activity.poi.uic.j.class});
    }

    @Override // android.app.Activity
    public boolean isDestroyed() {
        return this.f96109r;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f96109r = false;
        qq1.c cVar = qq1.c.FinderNewPoiUI;
        if (getIntent().getSerializableExtra("key_half_screen_mode") == q22.a.f332540f) {
            cVar = qq1.c.FinderPoiHalfScreenUI;
        }
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, cVar);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 2, 4, false);
        aVar.Rd(this, getClass().getSimpleName());
        aVar.Xd(this, q22.e.f332550a.a(this, getIntent()));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        this.f96109r = true;
    }
}
