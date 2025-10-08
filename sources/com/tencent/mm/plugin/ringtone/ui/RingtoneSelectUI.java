package com.tencent.mm.plugin.ringtone.ui;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI;
import com.tencent.mm.plugin.ringtone.uic.a2;
import com.tencent.mm.plugin.ringtone.uic.a3;
import com.tencent.mm.plugin.ringtone.uic.b3;
import com.tencent.mm.plugin.ringtone.uic.g;
import com.tencent.mm.plugin.ringtone.uic.g2;
import com.tencent.mm.plugin.ringtone.uic.v;
import com.tencent.mm.plugin.ringtone.uic.z1;
import com.tencent.mm.ui.component.UIComponent;
import d05.a0;
import d05.u;
import hm3.k;
import hm3.l;
import hm3.m;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import nt0.b2;
import oy1.e;
import p55.d;
import ph5.q1;
import ph5.z;
import pp2.f5;
import pp2.ia;
import xo2.f;
import yp2.b;
import yp2.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/ringtone/ui/RingtoneSelectUI;", "Lcom/tencent/mm/plugin/ringtone/uic/BaseRingtoneUI;", "<init>", "()V", "plugin-ringtone_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes7.dex */
public final class RingtoneSelectUI extends BaseRingtoneUI {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f149001e = 0;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ch7;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{z1.class, v.class, a3.class, g2.class, g.class, b3.class, a2.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.ringtone.uic.BaseRingtoneUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        u uVar = u.f207372a;
        ((FinderTeenModeLimitVM) ((c) uVar.e(f5.class).c(c.class))).f128534g.add(RingtoneSelectUI.class);
        super.onCreate(bundle);
        if (getIntent().getIntExtra("ringtone_caller", 1) == 1) {
            setMMTitle(R.string.f48636i30);
        } else {
            String stringExtra = getIntent().getStringExtra("exclusvie_name");
            if (stringExtra != null) {
                if (b2.j(stringExtra).I == 2) {
                    setMMTitle(R.string.f48638i32);
                } else {
                    setMMTitle(R.string.f48637i31);
                }
            }
        }
        setBackBtn(new k(this));
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            addIconOptionMenu(1, R.raw.icons_outlined_umbrella, new l(this));
        }
        if (((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_ringtone_privacy_switch, true)) {
            addIconOptionMenu(0, R.raw.icons_outlined_more, new m(this));
        }
        setActionbarColor(getContext().getResources().getColor(R.color.f35330a));
        setBackGroundColorResource(R.color.f35330a);
        ((f) ((b) uVar.c(this).c(b.class))).f425723f = 7;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (((ad0) ((ia) n0.c(ia.class))).isTeenMode()) {
            return;
        }
        removeOptionMenu(1);
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(a0.a(i0.a(b.class)));
    }
}
