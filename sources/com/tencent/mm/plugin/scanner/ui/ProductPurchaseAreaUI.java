package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class ProductPurchaseAreaUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f149958e;

    /* renamed from: f, reason: collision with root package name */
    public List f149959f;

    /* renamed from: g, reason: collision with root package name */
    public int f149960g;

    /* renamed from: h, reason: collision with root package name */
    public String f149961h;

    public final void M6(Context context, String str, int i16) {
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("jsapi_args_appid", com.tencent.mm.plugin.scanner.model.p0.a(i16));
        intent.putExtra("jsapiargs", bundle);
        intent.putExtra("rawUrl", str);
        intent.putExtra("pay_channel", 3);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50430be;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setBackBtn(new e0(this));
        this.f149958e = getPreferenceScreen();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        go3.e3 e3VarB = com.tencent.mm.plugin.scanner.model.p0.b(getIntent().getStringExtra("key_Product_xml"), getIntent().getIntExtra("key_Product_funcType", 0));
        if (e3VarB == null || e3VarB.f254886a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ProductPurchaseAreaUI", "Data product null", null);
            return;
        }
        this.f149961h = e3VarB.field_productid;
        this.f149960g = e3VarB.field_functionType;
        String stringExtra = getIntent().getStringExtra("referkey");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProductPurchaseAreaUI", "referkey:" + stringExtra, null);
        if (x8.K0(stringExtra)) {
            return;
        }
        for (int i16 = 0; i16 < e3VarB.f254886a.size(); i16++) {
            if (stringExtra.equals(((com.tencent.mm.plugin.scanner.model.b) e3VarB.f254886a.get(i16)).f149484d)) {
                this.f149959f = ((com.tencent.mm.plugin.scanner.model.b) e3VarB.f254886a.get(i16)).f149486f;
                setMMTitle(((com.tencent.mm.plugin.scanner.model.b) e3VarB.f254886a.get(i16)).f149482b);
                if (this.f149959f == null) {
                    return;
                }
                for (int i17 = 0; i17 < this.f149959f.size(); i17++) {
                    com.tencent.mm.plugin.scanner.model.a aVar = (com.tencent.mm.plugin.scanner.model.a) this.f149959f.get(i17);
                    String str = "" + i17;
                    if (aVar != null) {
                        b bVar = new b(this);
                        bVar.J(str);
                        bVar.S(aVar.f149454b);
                        bVar.P(aVar.f149455c);
                        bVar.P = aVar.f149459g;
                        ((com.tencent.mm.ui.base.preference.h0) this.f149958e).d(bVar, -1);
                        if (i17 != this.f149959f.size() - 1) {
                            ((com.tencent.mm.ui.base.preference.h0) this.f149958e).d(new q(getContext()), -1);
                        }
                    }
                }
                ((com.tencent.mm.ui.base.preference.h0) this.f149958e).notifyDataSetChanged();
                return;
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        com.tencent.mm.plugin.scanner.model.a aVar;
        String str;
        String str2;
        if (this.f149959f == null) {
            return false;
        }
        try {
            int iIntValue = Integer.valueOf(preference.f186190q).intValue();
            if (iIntValue < 0 || iIntValue >= ((LinkedList) this.f149959f).size() || (aVar = (com.tencent.mm.plugin.scanner.model.a) ((LinkedList) this.f149959f).get(iIntValue)) == null) {
                return false;
            }
            int i16 = aVar.f149453a;
            if (i16 == 1) {
                str = aVar.f149456d;
                if (x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ProductPurchaseAreaUI", "action link empty", null);
                } else {
                    M6(getContext(), aVar.f149456d, this.f149960g);
                }
            } else {
                if (i16 != 9) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProductPurchaseAreaUI", "Default go url:" + aVar.f149456d, null);
                    if (!x8.K0(aVar.f149456d)) {
                        M6(getContext(), aVar.f149456d, this.f149960g);
                    }
                    str2 = null;
                    rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.m0(this.f149961h, aVar.f149466n, aVar.f149453a, str2, ((LinkedList) this.f149959f).size(), 11294, aVar.f149460h, null));
                    return true;
                }
                str = aVar.f149467o;
                if (!x8.K0(str)) {
                    Intent intent = new Intent();
                    intent.putExtra("key_product_id", aVar.f149467o);
                    intent.putExtra("key_product_scene", 12);
                    oq4.l.j(this, "product", ".ui.MallProductUI", intent, null);
                }
            }
            str2 = str;
            rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.m0(this.f149961h, aVar.f149466n, aVar.f149453a, str2, ((LinkedList) this.f149959f).size(), 11294, aVar.f149460h, null));
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProductPurchaseAreaUI", "onPreferenceTreeClick, [%s]", e16.getMessage());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ProductPurchaseAreaUI", e16, "", new Object[0]);
            return false;
        }
    }
}
