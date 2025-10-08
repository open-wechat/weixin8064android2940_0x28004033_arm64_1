package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import cv0.a;
import cv0.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xf4.d1;
import xf4.e1;
import xf4.f1;
import xf4.h1;
import xf4.i1;

/* loaded from: classes10.dex */
public class WalletPhoneInputView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public WalletFormView f170683d;

    /* renamed from: e, reason: collision with root package name */
    public WalletFormView f170684e;

    /* renamed from: f, reason: collision with root package name */
    public TenpaySecureEditText f170685f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f170686g;

    /* renamed from: h, reason: collision with root package name */
    public int f170687h;

    /* renamed from: i, reason: collision with root package name */
    public Map f170688i;

    /* renamed from: m, reason: collision with root package name */
    public String f170689m;

    /* renamed from: n, reason: collision with root package name */
    public String f170690n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f170691o;

    /* renamed from: p, reason: collision with root package name */
    public String f170692p;

    public WalletPhoneInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170687h = 0;
        this.f170689m = "";
        this.f170690n = "";
        this.f170691o = true;
        a(context);
        b(context, attributeSet, -1);
    }

    public final void a(Context context) {
        View.inflate(context, R.layout.d7y, this);
        this.f170683d = (WalletFormView) findViewById(R.id.f42627ku0);
        this.f170684e = (WalletFormView) findViewById(R.id.kue);
        this.f170686g = (TextView) findViewById(R.id.kyc);
        this.f170683d.setOnClickListener(new d1(this));
        this.f170685f = (TenpaySecureEditText) this.f170684e.findViewById(R.id.f42698l30);
        if (getContext() instanceof MMActivity) {
            this.f170684e.setOnInfoIvClickListener(new e1(this));
            this.f170684e.getInfoIv().setContentDescription(getContext().getString(R.string.kix));
            this.f170684e.setLogicDelegate(new f1(this));
        }
        ArrayList arrayList = new ArrayList(b.d(null, null, true).values());
        this.f170688i = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            ((HashMap) this.f170688i).put(aVar.f206379b, aVar);
        }
    }

    public final void b(Context context, AttributeSet attributeSet, int i16) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178371j, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f170684e.setHint(context.getString(resourceId));
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId2 != 0) {
            this.f170684e.setTitleText(context.getString(resourceId2));
        }
    }

    public void c() {
        this.f170687h = 1;
        a aVar = (a) ((HashMap) this.f170688i).get("86");
        this.f170690n = aVar.f206379b;
        String str = aVar.f206380c;
        this.f170689m = str;
        this.f170683d.setText(str);
        this.f170685f.setText(this.f170690n);
        this.f170683d.setVisibility(0);
        this.f170685f.setVisibility(0);
        this.f170686g.setVisibility(0);
        this.f170685f.addTextChangedListener(new h1(this));
        this.f170685f.setOnFocusChangeListener(new i1(this));
    }

    public boolean d(int i16, int i17, Intent intent) {
        if (i16 != 65521) {
            return false;
        }
        if (i17 != 100) {
            return true;
        }
        String stringExtra = intent.getStringExtra("country_name");
        String stringExtra2 = intent.getStringExtra("couttry_code");
        m2.j("MicroMsg.WalletPhoneInputView", "countryName: %s, countryCode: %s", this.f170689m, this.f170690n);
        if (x8.K0(stringExtra) || x8.K0(stringExtra2)) {
            m2.j("MicroMsg.WalletPhoneInputView", "cancel pick", null);
            return true;
        }
        this.f170689m = stringExtra;
        this.f170690n = stringExtra2;
        this.f170691o = false;
        this.f170683d.setText(stringExtra);
        this.f170685f.setText(this.f170690n);
        this.f170685f.clearFocus();
        return true;
    }

    public String getCountryCode() {
        return this.f170687h == 0 ? "86" : this.f170685f.getText().toString();
    }

    public WalletFormView getPhoneNumberEt() {
        return this.f170684e;
    }

    public WalletPhoneInputView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170687h = 0;
        this.f170689m = "";
        this.f170690n = "";
        this.f170691o = true;
        a(context);
        b(context, attributeSet, i16);
    }
}
