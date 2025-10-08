package com.tencent.mm.plugin.gallery.picker.tab;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.n9;
import d05.z;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import nt2.f;
import oh5.l;
import oh5.o;
import p55.d;
import tw4.a;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/gallery/picker/tab/MediaTabPickerUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class MediaTabPickerUI extends MMSecDataActivity {
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        o oVar;
        Object next;
        m2.j("MicroMsg.MediaTabPickerUI", "finish", null);
        if (t45.a.f361449d) {
            oVar = new o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
            t45.a.f361446a = 0;
            t45.a.f361447b = null;
            t45.a.f361448c = -1;
            t45.a.f361449d = false;
        } else {
            oVar = null;
        }
        if (oVar != null) {
            nt2.o oVar2 = (nt2.o) z.f207384a.a(this).a(nt2.o.class);
            Iterator it = oVar2.f314632f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((l) next).f319908e, oVar2.f314633g)) {
                        break;
                    }
                }
            }
            l lVar = (l) next;
            int iIntValue = lVar != null ? ((Number) lVar.f319907d).intValue() : -1;
            int iIntValue2 = ((Number) oVar.f319915d).intValue();
            Intent intent = (Intent) oVar.f319916e;
            m2.j("MicroMsg.MediaTabPickerUI", "get result back, currentPageType=" + iIntValue + ", resultCode:" + iIntValue2 + ", " + intent + ", requestCode=" + ((Number) oVar.f319917f).intValue(), null);
            if (iIntValue != -1) {
                if (intent != null) {
                    intent.putExtra("key_page_type", iIntValue);
                }
                setResult(iIntValue2, intent);
            }
        }
        super.finish();
        if (getIntent().hasExtra("KEY_PARAMS_EXIT_ANIM")) {
            overridePendingTransition(R.anim.f34573p, getIntent().getIntExtra("KEY_PARAMS_EXIT_ANIM", -1));
        } else {
            overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bxd;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{f.class, nt2.o.class});
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m2.j("MicroMsg.MediaTabPickerUI", "onBackPressed", null);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        n9.d(this);
        getWindow().setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        hideTitleView();
        getWindow().getDecorView().setSystemUiVisibility(0);
        setNavigationbarColor(getResources().getColor(R.color.f35993rn));
        int intExtra = getIntent().getIntExtra("intent_bottom_navigationbar_height", 0);
        if (intExtra > 0) {
            View viewFindViewById = findViewById(R.id.f41497g71);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.height = intExtra;
            viewFindViewById.setLayoutParams(layoutParams);
        }
        m2.j("MicroMsg.MediaTabPickerUI", "onCreate", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.MediaTabPickerUI", "onDestroy", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.MediaTabPickerUI", "onResume", null);
    }
}
