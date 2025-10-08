package com.tencent.mm.plugin.profile.ui;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import yf3.a0;
import yf3.c0;
import yf3.z;

/* loaded from: classes8.dex */
public final class BizBindWxaInfoUI extends MMActivity {

    /* renamed from: e */
    public ListView f144905e;

    /* renamed from: f */
    public String f144906f;

    /* renamed from: g */
    public String f144907g;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.km;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null) {
            finish();
            return;
        }
        this.f144906f = getIntent().getStringExtra("extra_username");
        this.f144907g = getIntent().getStringExtra("extra_appid");
        setBackBtn(new z(this));
        setMMTitle(R.string.bbn);
        setActionbarColor(getActionbarColor());
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("extra_wxa_entry_info_list");
        View viewInflate = getLayoutInflater().inflate(R.layout.kl, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obg);
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(parcelableArrayListExtra != null ? parcelableArrayListExtra.size() : 0);
        textView.setText(getString(R.string.aj3, objArr));
        ListView listView = (ListView) findViewById(R.id.cqe);
        this.f144905e = listView;
        listView.addHeaderView(viewInflate);
        this.f144905e.setAdapter((ListAdapter) new c0(getLayoutInflater(), parcelableArrayListExtra));
        this.f144905e.setOnItemClickListener(new a0(this));
        getContentView().setBackgroundResource(R.color.a48);
    }
}
