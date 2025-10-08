package com.tencent.mm.plugin.gallery.ui;

import android.graphics.Point;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import oa.b;
import qt2.h6;
import s63.d;
import tw4.a;
import tw4.e1;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/gallery/ui/VLogPreloadUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "qt2/h6", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class VLogPreloadUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public static final h6 f130236e = new h6(null);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45584d45;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        d.f352260a = true;
        getWindow().setFormat(-3);
        e1.P(getContext(), "", getString(R.string.gga), true, false, null);
        getIntent().getStringArrayListExtra("key_select_video_list");
        getIntent().getStringArrayListExtra("key_select_image_list");
        getIntent().getIntArrayExtra(b.INDEX);
        Point pointI = oj.i(this);
        Point pointH = oj.h(this);
        m2.j("MicroMsg.VLogPreloadUI", "screen x:" + pointI.x + " y:" + pointI.y + "  realScreen x:" + pointH.x + " y:" + pointH.y + ", previewSize:" + getIntent().getIntExtra("KEY_PREVIEW_WIDTH", -1) + ',' + getIntent().getIntExtra("KEY_PREVIEW_HEIGHT", -1), null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.VLogPreloadUI", "VLogPreloadUI onDestroy", null);
    }
}
