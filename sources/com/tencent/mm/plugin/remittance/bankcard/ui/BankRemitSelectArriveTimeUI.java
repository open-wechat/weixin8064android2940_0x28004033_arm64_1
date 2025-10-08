package com.tencent.mm.plugin.remittance.bankcard.ui;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.model.EnterTimeParcel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import xk3.f1;
import xk3.i1;

/* loaded from: classes.dex */
public class BankRemitSelectArriveTimeUI extends MMPreference {

    /* renamed from: e, reason: collision with root package name */
    public r f147225e;

    /* renamed from: f, reason: collision with root package name */
    public List f147226f;

    /* renamed from: g, reason: collision with root package name */
    public List f147227g;

    /* renamed from: h, reason: collision with root package name */
    public int f147228h;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.layout.f44288jw;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f147225e = getPreferenceScreen();
        List list = this.f147226f;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f147227g = new ArrayList();
        for (int i16 = 0; i16 < this.f147226f.size(); i16++) {
            EnterTimeParcel enterTimeParcel = (EnterTimeParcel) this.f147226f.get(i16);
            int i17 = enterTimeParcel.f147159d;
            Preference preference = new Preference(this);
            preference.G = R.layout.f44287jv;
            preference.f186195v = false;
            StringBuilder sb6 = new StringBuilder("");
            int i18 = enterTimeParcel.f147159d;
            sb6.append(i18);
            preference.J(sb6.toString());
            preference.S(enterTimeParcel.f147160e);
            if (i18 == this.f147228h) {
                preference.H = R.layout.c0s;
            } else {
                preference.H = R.layout.c0t;
            }
            if (enterTimeParcel.f147162g == 0) {
                String str = enterTimeParcel.f147161f;
                if (!x8.K0(str)) {
                    preference.P(str);
                }
                preference.H(false);
            }
            preference.s().putParcelable("arrive_time", enterTimeParcel);
            ((h0) this.f147225e).d(preference, -1);
            this.f147227g.add(preference);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.f35541en)));
        View viewJ = getSupportActionBar().j();
        if (viewJ != null) {
            View viewFindViewById = viewJ.findViewById(R.id.d0v);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.f35550f3));
            }
            View viewFindViewById2 = viewJ.findViewById(android.R.id.text1);
            if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                ((TextView) viewFindViewById2).setTextColor(getResources().getColor(R.color.a0c));
            }
        }
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.f35541en));
        int i16 = BankRemitBaseUI.f147190e;
        getWindow().getDecorView().setSystemUiVisibility(8192);
        getContentView().setFitsSystemWindows(true);
        setMMTitle(R.string.aer);
        this.f147226f = getIntent().getParcelableArrayListExtra("key_arrive_time_parcel_list");
        this.f147228h = getIntent().getIntExtra("key_select_arrive_time", -1);
        initView();
        findViewById(android.R.id.list).setBackgroundColor(getResources().getColor(R.color.f35541en));
        setBackBtn(new f1(this), R.raw.actionbar_icon_dark_back);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        Iterator it = ((ArrayList) this.f147227g).iterator();
        while (it.hasNext()) {
            Preference preference2 = (Preference) it.next();
            if (preference2 == preference) {
                preference2.H = R.layout.c0s;
            } else {
                preference2.H = R.layout.c0t;
            }
        }
        ((h0) this.f147225e).notifyDataSetChanged();
        EnterTimeParcel enterTimeParcel = (EnterTimeParcel) preference.s().getParcelable("arrive_time");
        if (enterTimeParcel == null) {
            m2.j("MicroMsg.BankRemitSelectArriveTimeUI", "is header", null);
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("key_enter_time_scene", enterTimeParcel.f147159d);
        setResult(-1, intent);
        finish();
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(i1.class);
    }
}
