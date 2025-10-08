package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.widget.CheckedTextView;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.ui.base.MaxListView;
import com.tencent.mm.ui.xa;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class WalletCardSelectUI extends WalletBaseUI {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f169929t = 0;

    /* renamed from: g, reason: collision with root package name */
    public CheckedTextView f169932g;

    /* renamed from: h, reason: collision with root package name */
    public CheckedTextView f169933h;

    /* renamed from: i, reason: collision with root package name */
    public String f169934i;

    /* renamed from: n, reason: collision with root package name */
    public int f169936n;

    /* renamed from: r, reason: collision with root package name */
    public l3 f169940r;

    /* renamed from: s, reason: collision with root package name */
    public MaxListView f169941s;

    /* renamed from: e, reason: collision with root package name */
    public final List f169930e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final List f169931f = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f169935m = 3;

    /* renamed from: o, reason: collision with root package name */
    public int f169937o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f169938p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f169939q = -1;

    public final void L6(boolean z16) {
        this.f169941s.setVisibility(0);
        if (z16) {
            this.f169932g.setChecked(true);
            this.f169933h.setChecked(false);
            l3 l3Var = this.f169940r;
            l3Var.f170368e = this.f169930e;
            l3Var.notifyDataSetChanged();
            this.f169941s.clearChoices();
            int i16 = this.f169937o;
            if (i16 < 0) {
                enableOptionMenu(false);
                return;
            } else {
                this.f169941s.setItemChecked(i16, true);
                enableOptionMenu(true);
                return;
            }
        }
        this.f169932g.setChecked(false);
        this.f169933h.setChecked(true);
        l3 l3Var2 = this.f169940r;
        l3Var2.f170368e = this.f169931f;
        l3Var2.notifyDataSetChanged();
        this.f169941s.clearChoices();
        int i17 = this.f169938p;
        if (i17 < 0) {
            enableOptionMenu(false);
        } else {
            this.f169941s.setItemChecked(i17, true);
            enableOptionMenu(true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean checkProcLife() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d5u;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f169934i = getInput().getString("key_bank_type");
        this.f169936n = getInput().getInt("key_bankcard_type", 1);
        this.f169935m = getInput().getInt("key_support_bankcard", 1);
        this.f169939q = getInput().getInt("key_bind_scene", -1);
        this.f169941s = (MaxListView) findViewById(R.id.mpt);
        this.f169932g = (CheckedTextView) findViewById(R.id.bta);
        this.f169933h = (CheckedTextView) findViewById(R.id.btb);
        l3 l3Var = new l3(this, this);
        this.f169940r = l3Var;
        this.f169941s.setAdapter((ListAdapter) l3Var);
        this.f169941s.setOnItemClickListener(new e3(this));
        setBackBtn(new f3(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new g3(this), null, xa.GREEN);
        enableOptionMenu(false);
        this.f169932g.setOnClickListener(new h3(this));
        this.f169933h.setOnClickListener(new i3(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.kji);
        initView();
        ((LinkedList) this.f169931f).clear();
        ((LinkedList) this.f169930e).clear();
        if (((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344982b != null) {
            for (ElementQuery elementQuery : ((pb0.a3) bv4.n0.c(pb0.a3.class)).f326223d.f344982b) {
                if (this.f169939q == 5 && !elementQuery.R) {
                    elementQuery.f169633y = getString(R.string.l1t);
                }
                if (2 == elementQuery.f169626r) {
                    ((LinkedList) this.f169931f).add(elementQuery);
                } else if (elementQuery.b()) {
                    ((LinkedList) this.f169930e).add(elementQuery);
                }
            }
        }
        if (this.f169935m == 3 && !this.f169931f.isEmpty()) {
            if (((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().t()) {
                Collections.sort(this.f169931f, new j3(this));
            } else {
                Collections.sort(this.f169931f, new k3(this));
            }
        }
        if (this.f169930e.isEmpty()) {
            int size = ((LinkedList) this.f169931f).size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                if (((ElementQuery) ((LinkedList) this.f169931f).get(i16)).f169627s.equals(this.f169934i)) {
                    this.f169938p = i16;
                    L6(false);
                    enableOptionMenu(true);
                    break;
                }
                i16++;
            }
            if (this.f169938p < 0) {
                L6(false);
                enableOptionMenu(false);
            }
            this.f169932g.setVisibility(8);
            this.f169933h.setBackgroundResource(R.drawable.f38111q2);
            this.f169933h.setCheckMarkDrawable(R.drawable.axu);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f169934i)) {
            this.f169932g.setChecked(false);
            this.f169933h.setChecked(false);
            this.f169941s.setVisibility(8);
            return;
        }
        if (this.f169936n == 2) {
            int size2 = ((LinkedList) this.f169931f).size();
            int i17 = 0;
            while (true) {
                if (i17 >= size2) {
                    break;
                }
                if (((ElementQuery) ((LinkedList) this.f169931f).get(i17)).f169627s.equals(this.f169934i)) {
                    this.f169938p = i17;
                    L6(false);
                    enableOptionMenu(true);
                    break;
                }
                i17++;
            }
            if (this.f169938p < 0) {
                L6(false);
                enableOptionMenu(false);
                return;
            }
            return;
        }
        int size3 = ((LinkedList) this.f169930e).size();
        int i18 = 0;
        while (true) {
            if (i18 >= size3) {
                break;
            }
            if (((ElementQuery) ((LinkedList) this.f169930e).get(i18)).f169627s.equals(this.f169934i)) {
                this.f169937o = i18;
                L6(true);
                enableOptionMenu(true);
                break;
            }
            i18++;
        }
        if (this.f169937o < 0) {
            L6(false);
            enableOptionMenu(false);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 != 0 || i17 != 0) {
            return false;
        }
        boolean z16 = n1Var instanceof jf4.z;
        return false;
    }
}
