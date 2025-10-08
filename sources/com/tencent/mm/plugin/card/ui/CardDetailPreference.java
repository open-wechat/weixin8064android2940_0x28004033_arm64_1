package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.widget.CardTextPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.PreferenceSmallCategory;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.s20;

/* loaded from: classes13.dex */
public class CardDetailPreference extends MMPreference {

    /* renamed from: e */
    public final List f89386e = new ArrayList();

    /* renamed from: f */
    public cm1.j f89387f;

    /* renamed from: g */
    public com.tencent.mm.ui.base.preference.r f89388g;

    /* renamed from: h */
    public TextView f89389h;

    public final void M6() {
        ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(new PreferenceSmallCategory(this, null), -1);
    }

    public final void N6(String str) {
        PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(this, null);
        if (TextUtils.isEmpty(str)) {
            preferenceTitleCategory.S(" ");
        } else {
            preferenceTitleCategory.S(str);
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(preferenceTitleCategory, -1);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getFooterView() {
        View viewInflate = getLayoutInflater().inflate(R.layout.cvb, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.ne6);
        this.f89389h = textView;
        textView.setVisibility(8);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.k;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        TextView textView;
        cm1.j jVar = (cm1.j) getIntent().getParcelableExtra("key_card_info_data");
        this.f89387f = jVar;
        if (jVar == null || jVar.x0() == null || this.f89387f.q0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardDetailPreference", "mCardInfo == null or mCardInfo.getCardTpInfo() == null or mCardInfo.getDataInfo() == null", null);
            finish();
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f89387f.x0().f397589y)) {
            sb6.append(this.f89387f.x0().f397589y);
        }
        sb6.append(getString(R.string.as7));
        setMMTitle(sb6.toString());
        setBackBtn(new n(this));
        this.f89388g = getPreferenceScreen();
        ArrayList arrayList = (ArrayList) this.f89386e;
        arrayList.clear();
        if (this.f89387f.q0().f416318h != null && this.f89387f.q0().f416318h.size() > 0) {
            arrayList.addAll(um1.a0.c(this.f89387f.q0().f416318h));
        }
        if (this.f89387f.q0().f416319i != null && this.f89387f.q0().f416319i.size() > 0) {
            ArrayList arrayList2 = (ArrayList) um1.a0.c(this.f89387f.q0().f416319i);
            ((gm1.b) arrayList2.get(0)).f254381u = true;
            arrayList.addAll(arrayList2);
        }
        M6();
        if (this.f89387f.x0().f397580t != null && this.f89387f.x0().f397580t != null) {
            for (int i16 = 0; i16 < this.f89387f.x0().f397580t.size(); i16++) {
                s20 s20Var = (s20) this.f89387f.x0().f397580t.get(i16);
                if (!TextUtils.isEmpty(s20Var.f409522e)) {
                    CardTextPreference cardTextPreference = new CardTextPreference(this);
                    cardTextPreference.G = R.layout.byv;
                    cardTextPreference.S(s20Var.f409522e);
                    cardTextPreference.T(false);
                    cardTextPreference.N = false;
                    N6(s20Var.f409521d);
                    ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(cardTextPreference, -1);
                }
            }
            M6();
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            gm1.b bVar = (gm1.b) arrayList.get(i17);
            Preference preference = new Preference(this);
            preference.G = R.layout.byv;
            preference.J(bVar.f410998d);
            preference.S(bVar.f410998d);
            if (!TextUtils.isEmpty(bVar.f410999e)) {
                preference.P(bVar.f410999e);
            }
            if (bVar.f254381u) {
                M6();
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(preference, -1);
        }
        if (!TextUtils.isEmpty(this.f89387f.x0().f397582u)) {
            CardTextPreference cardTextPreference2 = new CardTextPreference(this);
            cardTextPreference2.G = R.layout.byv;
            cardTextPreference2.S(getString(R.string.auj));
            cardTextPreference2.J("key_pic_detail");
            cardTextPreference2.T(false);
            cardTextPreference2.N = false;
            M6();
            ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(cardTextPreference2, -1);
        }
        if (!TextUtils.isEmpty(this.f89387f.x0().f397576r)) {
            M6();
            CardTextPreference cardTextPreference3 = new CardTextPreference(this);
            cardTextPreference3.G = R.layout.byv;
            cardTextPreference3.J("card_phone");
            cardTextPreference3.R(R.string.aty);
            cardTextPreference3.P(this.f89387f.x0().f397576r);
            int color = getResources().getColor(R.color.vo);
            cardTextPreference3.L = color;
            TextView textView2 = cardTextPreference3.K;
            if (textView2 != null && color != 0) {
                textView2.setTextColor(color);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f89388g).d(cardTextPreference3, -1);
            N6("");
        }
        if (this.f89387f.x0() == null || TextUtils.isEmpty(this.f89387f.x0().f397586w) || (textView = this.f89389h) == null) {
            return;
        }
        textView.setText(this.f89387f.x0().f397586w);
        this.f89389h.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (preference.f186190q.equals("card_phone")) {
            String str = this.f89387f.x0().f397576r;
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setFlags(268435456);
            intent.setData(Uri.parse("tel:" + str));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/util/CardActivityHelper", "doDial", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/card/util/CardActivityHelper", "doDial", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        if (!preference.f186190q.equals("key_pic_detail")) {
            int i16 = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) this.f89386e;
                if (i16 >= arrayList2.size()) {
                    break;
                }
                gm1.b bVar = (gm1.b) arrayList2.get(i16);
                String str2 = bVar.f410998d;
                if (str2 != null && str2.equals(preference.f186190q) && !TextUtils.isEmpty(bVar.f411001g)) {
                    if (um1.d.d(this.f89387f.g(), bVar.f411006o, bVar.f411007p, 1028, 0)) {
                        return false;
                    }
                    um1.d.j(this, bVar.f411001g, 1);
                }
                i16++;
            }
        } else {
            um1.d.j(this, this.f89387f.x0().f397582u, 0);
        }
        return false;
    }
}
