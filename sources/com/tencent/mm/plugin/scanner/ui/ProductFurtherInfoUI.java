package com.tencent.mm.plugin.scanner.ui;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMPageControlView;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class ProductFurtherInfoUI extends MMPreference {

    /* renamed from: e */
    public com.tencent.mm.ui.base.preference.r f149953e;

    /* renamed from: f */
    public MMPageControlView f149954f;

    /* renamed from: g */
    public ViewPager f149955g;

    /* renamed from: h */
    public go3.d3 f149956h;

    /* renamed from: i */
    public String f149957i;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.ca7;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ca6;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.bd;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle(getIntent().getStringExtra("key_title"));
        setBackBtn(new r(this));
        addIconOptionMenu(0, R.raw.icons_outlined_more, new t(this));
        this.f149953e = getPreferenceScreen();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f149956h.f254867a.iterator();
        while (it.hasNext()) {
            arrayList.add(((go3.b3) it.next()).f254845a);
        }
        this.f149955g = (ViewPager) findViewById(R.id.kod);
        MMPageControlView mMPageControlView = (MMPageControlView) findViewById(R.id.hc7);
        this.f149954f = mMPageControlView;
        mMPageControlView.setIndicatorLayoutRes(R.layout.c8v);
        this.f149954f.setVisibility(0);
        this.f149955g.setOnTouchListener(new u(this));
        this.f149955g.setOnPageChangeListener(new v(this));
        x xVar = new x(this, this);
        this.f149955g.setAdapter(xVar);
        if (arrayList.size() > 0) {
            xVar.f150438e = arrayList;
            MMPageControlView mMPageControlView2 = this.f149954f;
            mMPageControlView2.f185916e = arrayList.size();
            mMPageControlView2.a(0);
            xVar.notifyDataSetChanged();
            this.f149955g.setVisibility(0);
        }
        for (int i16 = 0; i16 < this.f149956h.f254868b.size(); i16++) {
            go3.c3 c3Var = (go3.c3) this.f149956h.f254868b.get(i16);
            Preference preference = new Preference(this);
            preference.J(i16 + "");
            preference.G = R.layout.c2y;
            preference.S(c3Var.f254851a);
            preference.P(c3Var.f254852b);
            ((com.tencent.mm.ui.base.preference.h0) this.f149953e).d(preference, -1);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f149953e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        go3.d3 d3Var;
        super.onCreate(bundle);
        go3.e3 e3VarB = com.tencent.mm.plugin.scanner.model.p0.b(getIntent().getStringExtra("key_Product_xml"), getIntent().getIntExtra("key_Product_funcType", 0));
        if (e3VarB == null || (d3Var = e3VarB.f254887b) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProductFurtherInfoUI", "initView(), product or product field detail null -> finish", null);
            finish();
        } else {
            this.f149956h = d3Var;
            this.f149957i = e3VarB.field_feedbackurl;
            initView();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        return false;
    }
}
