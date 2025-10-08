package com.tencent.mm.plugin.exdevice.ui;

import android.content.BroadcastReceiver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ExdeviceBindDeviceGuideUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public long A;
    public ArrayList B;
    public String C;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public final BroadcastReceiver G = new z(this);

    /* renamed from: e */
    public ListView f93632e;

    /* renamed from: f */
    public b0 f93633f;

    /* renamed from: g */
    public Button f93634g;

    /* renamed from: h */
    public Button f93635h;

    /* renamed from: i */
    public TextView f93636i;

    /* renamed from: m */
    public ScrollView f93637m;

    /* renamed from: n */
    public ImageView f93638n;

    /* renamed from: o */
    public TextView f93639o;

    /* renamed from: p */
    public TextView f93640p;

    /* renamed from: q */
    public String f93641q;

    /* renamed from: r */
    public String f93642r;

    /* renamed from: s */
    public String f93643s;

    /* renamed from: t */
    public String f93644t;

    /* renamed from: u */
    public String f93645u;

    /* renamed from: v */
    public String f93646v;

    /* renamed from: w */
    public String f93647w;

    /* renamed from: x */
    public String f93648x;

    /* renamed from: y */
    public String f93649y;

    /* renamed from: z */
    public String f93650z;

    public final void K6(int i16) {
        switch (i16) {
            case 1:
                this.f93634g.setText(getContext().getString(R.string.c2x));
                this.f93635h.setText(getContext().getString(R.string.c26));
                this.f93636i.setText(getContext().getString(R.string.c2y));
                break;
            case 2:
                this.f93634g.setText(getContext().getString(R.string.c2q));
                this.f93635h.setVisibility(8);
                this.f93636i.setText(getContext().getString(R.string.c2p));
                break;
            case 3:
                this.f93638n.setImageResource(R.raw.bluetooth_logo);
                this.f93639o.setText(R.string.c2j);
                this.f93640p.setText(R.string.c28);
                break;
            case 4:
                this.f93638n.setImageResource(R.raw.bluetooth_logo);
                this.f93639o.setText(R.string.c2h);
                this.f93640p.setText("");
                break;
            case 5:
                this.f93638n.setImageResource(R.raw.wifi_logo);
                this.f93639o.setText(R.string.c2j);
                this.f93640p.setText(R.string.c2e);
                break;
            case 6:
                this.f93638n.setImageResource(R.raw.bluetooth_logo);
                this.f93639o.setText(R.string.c2j);
                this.f93640p.setText(R.string.c3j);
                break;
        }
        switch (i16) {
            case 1:
            case 2:
                this.f93638n.setVisibility(8);
                this.f93639o.setVisibility(8);
                this.f93640p.setVisibility(8);
                this.f93632e.setVisibility(0);
                this.f93637m.setVisibility(0);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                this.f93638n.setVisibility(0);
                this.f93639o.setVisibility(0);
                this.f93632e.setVisibility(8);
                this.f93637m.setVisibility(8);
                if (i16 != 4) {
                    this.f93640p.setVisibility(0);
                    break;
                } else {
                    this.f93640p.setVisibility(8);
                    break;
                }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a9i;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ec  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.ExdeviceBindDeviceGuideUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getContext().unregisterReceiver(this.G);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }
}
