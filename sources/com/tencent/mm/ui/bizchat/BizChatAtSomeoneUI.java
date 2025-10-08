package com.tencent.mm.ui.bizchat;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import cu0.a0;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import nt0.w1;

/* loaded from: classes7.dex */
public class BizChatAtSomeoneUI extends MMActivity {

    /* renamed from: p */
    public static boolean f186295p;

    /* renamed from: e */
    public ListView f186296e;

    /* renamed from: f */
    public xw4.e f186297f;

    /* renamed from: g */
    public String f186298g;

    /* renamed from: h */
    public String f186299h;

    /* renamed from: i */
    public cu0.h f186300i;

    /* renamed from: m */
    public k7 f186301m;

    /* renamed from: n */
    public String f186302n;

    /* renamed from: o */
    public long f186303o;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ir;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String[] strArrSplit;
        setMMTitle(this.f186302n);
        setBackBtn(new xw4.a(this));
        k7 k7Var = new k7(true, true);
        this.f186301m = k7Var;
        k7Var.f197216i = new xw4.b(this);
        addSearchMenu(true, k7Var);
        this.f186296e = (ListView) findViewById(R.id.bgy);
        a0 a0Var = new a0();
        cu0.h hVar = this.f186300i;
        if (x8.K0(this.f186299h)) {
            strArrSplit = null;
        } else {
            strArrSplit = this.f186299h.split(";");
            Arrays.toString(strArrSplit);
        }
        String[] strArr = strArrSplit;
        List linkedList = new LinkedList();
        if (!x8.K0(this.f186298g)) {
            linkedList = x8.P1(this.f186298g.split(";"));
        }
        this.f186297f = new xw4.e(this, a0Var, hVar, strArr, linkedList);
        this.f186296e.setOnItemClickListener(new xw4.c(this));
        this.f186296e.setAdapter((ListAdapter) this.f186297f);
        this.f186296e.setOnScrollListener(new xw4.d(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f186298g = getIntent().getStringExtra("Block_list");
        this.f186299h = getIntent().getStringExtra("Chatroom_member_list");
        getIntent().getStringExtra("Chat_User");
        this.f186302n = getIntent().getStringExtra("Add_address_titile");
        this.f186303o = getIntent().getLongExtra("key_biz_chat_id", -1L);
        cu0.h hVarG0 = x2.ya().G0(this.f186303o);
        this.f186300i = hVarG0;
        if (hVarG0.field_ownerUserId.equals(w1.s())) {
            f186295p = true;
        }
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f186297f.c();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        k7 k7Var = this.f186301m;
        if (k7Var != null) {
            k7Var.b();
        }
    }
}
