package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.os.Bundle;
import android.os.Looper;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import rt.a0;
import rw4.a;
import wq4.ok5;
import wq4.uj5;
import x24.n;
import x24.o;
import x24.p;

/* loaded from: classes7.dex */
public class ContactSearchResultUI extends MMActivity {

    /* renamed from: e */
    public ListView f162519e;

    /* renamed from: f */
    public LinkedList f162520f = new LinkedList();

    /* renamed from: g */
    public LinkedList f162521g = new LinkedList();

    /* renamed from: h */
    public Map f162522h;

    static {
        new q3(Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a2s;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.bkf);
        setBackBtn(new n(this));
        this.f162522h = new HashMap();
        this.f162519e = (ListView) findViewById(R.id.m1s);
        this.f162519e.setEmptyView((TextView) findViewById(R.id.dez));
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("result");
        int intExtra = getIntent().getIntExtra("add_more_friend_search_scene", 0);
        if (byteArrayExtra != null) {
            try {
                uj5 uj5Var = (uj5) new uj5().parseFrom(byteArrayExtra);
                if (uj5Var != null) {
                    this.f162520f = uj5Var.E;
                    this.f162521g = uj5Var.N;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.ContactSearchResultUI", e16, "SearchContactResponse", new Object[0]);
                try {
                    this.f162521g.add((ok5) new ok5().parseFrom(byteArrayExtra));
                } catch (Exception e17) {
                    m2.n("MicroMsg.ContactSearchResultUI", e17, "SearchOpenIMContactItem", new Object[0]);
                }
            }
        }
        if (this.f162520f.size() == 0 && this.f162521g.isEmpty()) {
            return;
        }
        this.f162519e.setAdapter((ListAdapter) new p(this, this));
        this.f162519e.setOnItemClickListener(new o(this, intExtra));
        this.f162519e.setOnScrollListener(new a());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((w) ((a0) n0.c(a0.class))).getClass();
        b1.aa().a();
        Map map = this.f162522h;
        if (map != null) {
            ((HashMap) map).clear();
        }
        super.onDestroy();
    }
}
