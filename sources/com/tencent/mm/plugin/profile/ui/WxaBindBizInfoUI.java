package com.tencent.mm.plugin.profile.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import yf3.ng;
import yf3.og;
import yf3.pg;
import yf3.sg;

/* loaded from: classes8.dex */
public class WxaBindBizInfoUI extends MMActivity {

    /* renamed from: e */
    public ListView f145118e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d_k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        setBackBtn(new ng(this), R.raw.actionbar_icon_dark_back);
        setMMTitle(R.string.pe);
        setActionbarColor(getActionbarColor());
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("wxa_entry_info_list");
        String stringExtra = getIntent().getStringExtra("register");
        View viewInflate = getLayoutInflater().inflate(R.layout.kl, (ViewGroup) null);
        viewInflate.setAccessibilityDelegate(new og(this));
        TextView textView = (TextView) viewInflate.findViewById(R.id.obg);
        if (x8.K0(stringExtra)) {
            stringExtra = getString(R.string.pe);
        }
        textView.setText(stringExtra);
        ListView listView = (ListView) findViewById(R.id.cqe);
        this.f145118e = listView;
        listView.addHeaderView(viewInflate);
        this.f145118e.setAdapter((ListAdapter) new sg(getLayoutInflater(), parcelableArrayListExtra));
        this.f145118e.setOnItemClickListener(new pg(this));
        getContentView().setBackgroundResource(R.color.a48);
    }
}
