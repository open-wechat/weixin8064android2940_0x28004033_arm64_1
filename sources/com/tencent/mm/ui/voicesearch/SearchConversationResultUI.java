package com.tencent.mm.ui.voicesearch;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import w45.e;
import w45.f;
import w45.g;
import w45.h;

/* loaded from: classes7.dex */
public class SearchConversationResultUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ListView f197779e;

    /* renamed from: f, reason: collision with root package name */
    public e f197780f;

    /* renamed from: g, reason: collision with root package name */
    public String f197781g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f197782h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4m;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f197779e = (ListView) findViewById(R.id.f43745p70);
        this.f197782h = (TextView) findViewById(R.id.dg6);
        e eVar = new e(getApplicationContext(), new f(this));
        this.f197780f = eVar;
        eVar.f388921o = new LinkedList();
        eVar.onNotifyChange(null, null);
        this.f197779e.setAdapter((ListAdapter) this.f197780f);
        this.f197782h.setVisibility(8);
        this.f197781g = getIntent().getStringExtra("SearchConversationResult_User");
        getIntent().getStringExtra("SearchConversationResult_Error");
        setMMTitle(getString(R.string.k_c));
        setBackBtn(new g(this));
        this.f197779e.setOnItemClickListener(new h(this));
        String str = this.f197781g;
        this.f197782h.setVisibility(8);
        e eVar2 = this.f197780f;
        if (eVar2 != null) {
            eVar2.f388925s = str;
            eVar2.c();
            eVar2.q();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f197780f.c();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }
}
