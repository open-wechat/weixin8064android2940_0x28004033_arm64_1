package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.MenuItem;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public class ServiceNotifyConversationUI extends MMActivity {

    /* renamed from: e */
    public TextView f194494e;

    /* renamed from: f */
    public ListView f194495f;

    /* renamed from: g */
    public pb f194496g;

    /* renamed from: h */
    public com.tencent.mm.storage.p3 f194497h;

    /* renamed from: i */
    public String f194498i;

    /* renamed from: m */
    public String f194499m;

    /* renamed from: n */
    public String f194500n = "";

    /* renamed from: o */
    public s53.z f194501o;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ckg;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        hashSet.add(hb.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(this.f194499m);
        setBackBtn(new kb(this));
        setTitleBarDoubleClickListener(new lb(this));
        this.f194495f = (ListView) findViewById(R.id.odk);
        TextView textView = (TextView) findViewById(R.id.dfo);
        this.f194494e = textView;
        textView.setText(R.string.hc9);
        MMEditText mMEditText = (MMEditText) findViewById(R.id.mjh);
        String str = pz4.o0.f332003b;
        mMEditText.setOnClickListener(new mb(this, str));
        this.f194496g = new pb(this, this.f194498i, new nb(this));
        this.f194495f.setAdapter((ListAdapter) this.f194496g);
        this.f194495f.setOnItemClickListener(new ob(this, str));
        this.f194496g.getClass();
        this.f194496g.getClass();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        String str = this.f194500n;
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f194500n = "";
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ServiceNotifyConversationUI", "onCreate acc not ready!!!", null);
            finish();
            return;
        }
        this.f194498i = "notifymessage";
        this.f194499m = getIntent().getStringExtra("enterprise_biz_display_name");
        getIntent().getStringExtra("service_notify_session_id");
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f194499m)) {
            this.f194499m = getString(R.string.fuw);
        }
        initView();
        removeAllOptionMenu();
        addIconOptionMenu(0, R.string.cm, R.raw.actionbar_setting_icon, false, (MenuItem.OnMenuItemClickListener) new jb(this));
        ((ht4.y0) nt0.n8.b().s()).a(this.f194496g);
        this.f194501o = new ib(this);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this.f194501o, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        if (this.f194501o != null) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this.f194501o);
            this.f194501o = null;
        }
        if (rg0.j1.a()) {
            ((ht4.y0) nt0.n8.b().s()).e(this.f194496g);
        }
        pb pbVar = this.f194496g;
        if (pbVar != null) {
            pbVar.E();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyConversationUI", "on pause", null);
        pb pbVar = this.f194496g;
        if (pbVar != null) {
            pbVar.F();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        pb pbVar = this.f194496g;
        if (pbVar != null) {
            pbVar.G();
        }
        super.onResume();
    }
}
