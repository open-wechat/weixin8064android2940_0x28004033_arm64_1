package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceGetBoundDevicesEvent;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class ExdeviceManageDeviceUI extends MMActivity {

    /* renamed from: e */
    public ListView f93752e;

    /* renamed from: f */
    public n3 f93753f;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f93752e = (ListView) findViewById(R.id.i3y);
        this.f93753f = new n3(this, null);
        View.inflate(this, R.layout.a9l, null);
        this.f93752e.setAdapter((ListAdapter) this.f93753f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        n3 n3Var = this.f93753f;
        List listR1 = com.tencent.mm.plugin.exdevice.model.l3.ya().r1();
        LinkedList linkedList = (LinkedList) n3Var.f94036d;
        linkedList.clear();
        if (((LinkedList) listR1).size() != 0) {
            linkedList.addAll(listR1);
        }
        this.f93753f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setBackBtn(new i3(this));
        setMMTitle(R.string.c3t);
        ExDeviceGetBoundDevicesEvent exDeviceGetBoundDevicesEvent = new ExDeviceGetBoundDevicesEvent();
        exDeviceGetBoundDevicesEvent.f51477g.f213979a = true;
        exDeviceGetBoundDevicesEvent.e();
        initView();
        rg0.j1.n().f345592b.a(537, this.f93753f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(537, this.f93753f);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0 || !this.f93753f.f94037e) {
            return super.onKeyDown(i16, keyEvent);
        }
        updateOptionMenuText(0, getString(R.string.te));
        n3 n3Var = this.f93753f;
        if (!n3Var.f94037e) {
            return true;
        }
        n3Var.f94037e = false;
        com.tencent.mm.sdk.platformtools.x3.h(new k3(n3Var));
        return true;
    }
}
