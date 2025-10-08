package com.tencent.mm.plugin.wxgamecard.ui;

import android.os.Bundle;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LayoutListenerView;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import om4.a;
import om4.b;
import om4.c;
import om4.e;
import om4.g;
import om4.i;
import tw4.u7;
import wq4.d56;
import wq4.dh3;
import wq4.e56;
import wq4.eh3;
import wq4.i56;

/* loaded from: classes4.dex */
public class WxGamePushSettingUI extends MMPreference {

    /* renamed from: m */
    public static final /* synthetic */ int f178340m = 0;

    /* renamed from: e */
    public r f178341e;

    /* renamed from: f */
    public e56 f178342f = new e56();

    /* renamed from: g */
    public final LinkedList f178343g = new LinkedList();

    /* renamed from: h */
    public final HashMap f178344h = new HashMap();

    /* renamed from: i */
    public TextView f178345i;

    public final void M6(i56 i56Var, i iVar) {
        if (w4.s(a3.f181960a)) {
            x3.h(new g(this, i56Var, iVar));
            return;
        }
        u7.makeText(this, getString(R.string.wu), 1).show();
        if (iVar != null) {
            iVar.a(false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.dib;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new a(this));
        LayoutListenerView layoutListenerView = (LayoutListenerView) findViewById(R.id.jlt);
        TextView textView = new TextView(this);
        this.f178345i = textView;
        textView.setText(R.string.lrr);
        this.f178345i.setGravity(17);
        layoutListenerView.addView(this.f178345i);
        this.f178341e = getPreferenceScreen();
        setMMTitle(R.string.lsf);
        dh3 dh3Var = new dh3();
        l lVar = new l();
        lVar.f66574a = dh3Var;
        lVar.f66577d = 1017;
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamepluginappsvr/getuserswitch";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66575b = new eh3();
        c3.d(lVar.a(), new e(this), false);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String str = preference.f186190q;
        LinkedList linkedList = this.f178343g;
        if (linkedList == null) {
            m2.s("MicroMsg.WxGamePushSettingUI", "onPreferenceTreeClick, SwitchBlockList is null", null);
            return false;
        }
        if (x8.K0(str)) {
            m2.e("MicroMsg.WxGamePushSettingUI", "onPreferenceTreeClick, key is null", null);
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            i56 i56Var = (i56) it.next();
            String str2 = i56Var.f401345d;
            if (str2 == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                new d56();
                if (((CheckBoxPreference) preference).V()) {
                    i56Var.f401346e = true;
                    M6(i56Var, new b(this, preference));
                } else {
                    i56Var.f401346e = false;
                    M6(i56Var, new c(this, preference));
                }
            }
        }
        return false;
    }
}
