package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.uc6;
import wq4.vf3;

/* loaded from: classes10.dex */
public class SettingsTrustFriendUI extends MMActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: o */
    public static int f151321o = 5;

    /* renamed from: e */
    public List f151322e;

    /* renamed from: f */
    public GridView f151323f;

    /* renamed from: g */
    public vm f151324g;

    /* renamed from: h */
    public TextView f151325h;

    /* renamed from: i */
    public View f151326i;

    /* renamed from: m */
    public boolean f151327m;

    /* renamed from: n */
    public com.tencent.mm.ui.widget.dialog.r3 f151328n;

    public static void K6(SettingsTrustFriendUI settingsTrustFriendUI) {
        if (((ArrayList) settingsTrustFriendUI.f151322e).size() > 0 && ((ArrayList) settingsTrustFriendUI.f151322e).size() < 3) {
            tw4.e1.r(settingsTrustFriendUI, settingsTrustFriendUI.getString(R.string.j07, 3), settingsTrustFriendUI.getString(R.string.yv));
            return;
        }
        lp3.v vVar = new lp3.v(settingsTrustFriendUI.f151322e);
        rg0.j1.d().g(vVar);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = settingsTrustFriendUI.f151328n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        settingsTrustFriendUI.f151328n = tw4.e1.P(settingsTrustFriendUI, settingsTrustFriendUI.getString(R.string.tj), settingsTrustFriendUI.getString(R.string.yb), false, true, new im(settingsTrustFriendUI, vVar));
    }

    public final void L6() {
        String str = (String) rg0.j1.u().d().l(352277, null);
        ArrayList arrayList = new ArrayList();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            arrayList = com.tencent.mm.sdk.platformtools.x8.P1(str.split(","));
        }
        if (((ArrayList) this.f151322e).size() == arrayList.size() && this.f151322e.containsAll(arrayList)) {
            finish();
        } else {
            tw4.e1.B(this, getString(R.string.i8_), getString(R.string.yv), getString(R.string.y6), getString(R.string.wy), true, new jm(this), new km(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cmc;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle(R.string.j04);
        this.f151323f = (GridView) findViewById(R.id.oju);
        this.f151324g = new vm(this, null);
        this.f151323f.setColumnWidth(getResources().getDimensionPixelSize(R.dimen.i5));
        this.f151323f.setNumColumns(-1);
        this.f151323f.setStretchMode(1);
        this.f151323f.setHorizontalSpacing(getResources().getDimensionPixelSize(R.dimen.a26) * 2);
        this.f151323f.setVerticalSpacing(getResources().getDimensionPixelSize(R.dimen.a27));
        this.f151323f.setAdapter((ListAdapter) this.f151324g);
        ((ViewGroup) this.f151323f.getParent()).setOnClickListener(new nm(this));
        this.f151323f.setOnTouchListener(new om(this));
        this.f151323f.setHorizontalScrollBarEnabled(false);
        this.f151323f.setVerticalScrollBarEnabled(false);
        this.f151323f.setOnItemClickListener(new pm(this));
        this.f151325h = (TextView) findViewById(R.id.ojt);
        String stringExtra = getIntent().getStringExtra("trust_friend_show_tips");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            this.f151325h.setText(getResources().getString(R.string.j08, 3));
        } else {
            this.f151325h.setText(stringExtra);
        }
        View viewFindViewById = findViewById(R.id.ojx);
        this.f151326i = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) this.f151326i.findViewById(R.id.pfx)).setText(getString(R.string.j07, 3));
        this.f151326i.findViewById(R.id.close_icon).setOnClickListener(new qm(this));
        findViewById(R.id.ojv).setOnClickListener(new rm(this));
        setBackBtn(new sm(this));
        addTextOptionMenu(1, getString(R.string.v5), new tm(this), null, com.tencent.mm.ui.xa.GREEN);
        showOptionMenu(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                return;
            }
            ((ArrayList) this.f151322e).clear();
            ((ArrayList) this.f151322e).addAll(com.tencent.mm.sdk.platformtools.x8.P1(stringExtra.split(",")));
            this.f151324g.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        String str = (String) rg0.j1.u().d().l(352277, null);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f151322e = com.tencent.mm.sdk.platformtools.x8.P1(str.split(","));
        }
        if (this.f151322e == null) {
            this.f151322e = new ArrayList();
        }
        getContentView().post(new lm(this));
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyUp(i16, keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f151328n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 != 0 || i17 != 0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            tw4.e1.S(this, str);
            return;
        }
        if (n1Var.getType() != 869) {
            if (n1Var.getType() == 583) {
                rg0.j1.u().d().w(352277, com.tencent.mm.sdk.platformtools.x8.c1(this.f151322e, ","));
                finish();
                return;
            }
            return;
        }
        vf3 vf3Var = (vf3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
        f151321o = vf3Var.f412467e;
        LinkedList linkedList = vf3Var.f412466d;
        boolean z16 = true;
        if (linkedList.size() == ((ArrayList) this.f151322e).size()) {
            if (linkedList.size() == 0) {
                z16 = false;
            } else {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    if (!((ArrayList) this.f151322e).contains(((uc6) it.next()).f411544d)) {
                        break;
                    }
                }
                z16 = false;
            }
        }
        if (z16) {
            ((ArrayList) this.f151322e).clear();
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                ((ArrayList) this.f151322e).add(((uc6) it5.next()).f411544d);
            }
            this.f151324g.notifyDataSetChanged();
        }
        if (((ArrayList) this.f151322e).size() > 0 && ((ArrayList) this.f151322e).size() < 3) {
            View view = this.f151326i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/setting/ui/setting/SettingsTrustFriendUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        rg0.j1.u().d().w(352277, com.tencent.mm.sdk.platformtools.x8.c1(this.f151322e, ","));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        rg0.j1.d().a(869, this);
        rg0.j1.d().a(583, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        rg0.j1.d().s(869, this);
        rg0.j1.d().s(583, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(op3.h.class);
    }
}
