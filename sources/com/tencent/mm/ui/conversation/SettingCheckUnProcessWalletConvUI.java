package com.tencent.mm.ui.conversation;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class SettingCheckUnProcessWalletConvUI extends MMActivity {

    /* renamed from: e */
    public ListView f194502e;

    /* renamed from: f */
    public List f194503f;

    /* renamed from: g */
    public ac f194504g;

    /* renamed from: h */
    public final int[] f194505h = new int[2];

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ckj;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.kkf);
        setBackBtn(new rb(this));
        this.f194502e = (ListView) findViewById(R.id.cit);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("key_conversation_list");
        this.f194503f = stringArrayListExtra;
        if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
            return;
        }
        ac acVar = new ac(this);
        this.f194504g = acVar;
        this.f194502e.setAdapter((ListAdapter) acVar);
        this.f194502e.setOnTouchListener(new sb(this));
        this.f194502e.setOnItemClickListener(new tb(this));
        this.f194502e.setOnItemLongClickListener(new xb(this));
    }
}
