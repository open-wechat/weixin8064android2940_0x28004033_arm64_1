package com.tencent.kinda.framework.widget.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.KCountryCallingCodeView;
import com.tencent.kinda.gen.KCountryCallingCodeViewOnSelectCallback;
import com.tencent.mm.R;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import cv0.a;
import cv0.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import od0.f;

/* loaded from: classes10.dex */
public class KCountryCallingCodeViewImpl extends MMKView implements KCountryCallingCodeView {
    private static final String TAG = "KCountryCallingCodeView";
    private String[] mBannedCountryIsoCodes;
    private KCountryCallingCodeViewOnSelectCallback mCallback;
    private String mCountryCode;
    private HashMap<String, a> mCountryCodeMap;
    private String mCountryIsoCode;
    private String mCountryName;
    private EditText mEditText;
    private boolean mHideCode;
    private HashMap<String, a> mISOCountryCodeMap;
    private UIPageFragmentActivity mUIPageFragmentActivity;

    private void initData(Activity activity) {
        ArrayList arrayList = new ArrayList(b.d(null, null, true).values());
        this.mCountryCodeMap = new HashMap<>();
        this.mISOCountryCodeMap = new HashMap<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                this.mCountryCodeMap.put(aVar.f206379b, aVar);
                this.mISOCountryCodeMap.put(aVar.f206378a, aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCountryName() {
        String str = this.mCountryName;
        if (str != null && str.length() > 0) {
            this.mEditText.setText(this.mCountryName);
            this.mEditText.setTextColor(this.mUIPageFragmentActivity.getResources().getColor(R.color.a0c));
            return;
        }
        String string = this.mEditText.getHint() != null ? this.mEditText.getHint().toString() : null;
        if (string == null || string.length() == 0) {
            this.mEditText.setText(R.string.kwl);
            this.mEditText.setTextColor(this.mUIPageFragmentActivity.getResources().getColor(R.color.f36314a31));
        }
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public View createView(Context context) {
        EditText editText = new EditText(context);
        this.mEditText = editText;
        editText.setInputType(0);
        this.mEditText.setFocusable(false);
        this.mEditText.setBackground(null);
        this.mEditText.setTextSize(0, MMKViewUtil.dpToPx(context, MMKViewUtil.getScaleSize(context) * 16.0f));
        this.mEditText.setPadding(0, 0, 0, 0);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (topOrUIPageFragmentActivity instanceof UIPageFragmentActivity) {
            this.mUIPageFragmentActivity = (UIPageFragmentActivity) topOrUIPageFragmentActivity;
            initData(topOrUIPageFragmentActivity);
        } else {
            m2.e(TAG, "\u6ca1\u6709\u627e\u5230UIPageFragmentActivity\uff0c\u5374\u5c55\u793a\u4e86KCountryCallingCodeView", null);
        }
        return this.mEditText;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public String getCountryCode() {
        return this.mCountryCode;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public boolean getFocus() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public boolean getHideCode() {
        return this.mHideCode;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public String getNationality() {
        return this.mCountryIsoCode;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public String getPlaceHolder() {
        return this.mEditText.getHint().toString();
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setCountryCode(String str) {
        if (this.mCountryCodeMap != null) {
            if (str.contains("+")) {
                str = str.substring(1);
            }
            if (str.equals("1") && this.mCountryIsoCode.equals("CA")) {
                return;
            }
            if (str.equals("1") && this.mCountryIsoCode.equals("US")) {
                return;
            }
            if (!this.mCountryCodeMap.containsKey(str) || this.mCountryCodeMap.get(str) == null) {
                m2.j(TAG, "country code is %s, can not found valid data, reset data to null", str);
                this.mCountryName = "";
                this.mCountryCode = "";
                this.mCountryIsoCode = "";
            } else {
                a aVar = this.mCountryCodeMap.get(str);
                m2.j(TAG, "country code is %s, find target data, country name is %s", str, this.mCountryName);
                this.mCountryCode = str;
                this.mCountryName = aVar.f206380c;
                this.mCountryIsoCode = aVar.f206378a;
            }
        } else {
            m2.e(TAG, "\u8f93\u5165\u56fd\u5bb6\u4ee3\u7801\u540e\u65e0\u6cd5\u627e\u5230\u56fd\u5bb6\u540d\u79f0\uff0c\u56e0\u4e3a\u56fd\u5bb6\u4ee3\u7801\u3001\u540d\u79f0\u6620\u5c04\u8868\u4e3a\u7a7a\uff01", null);
        }
        updateCountryName();
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setFocus(boolean z16) throws ClassNotFoundException {
        if (!z16 || this.mUIPageFragmentActivity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("CountryCodeUI_isShowCountryCode", !this.mHideCode);
        intent.putExtra("exclude_countries_iso", this.mBannedCountryIsoCodes);
        intent.setClassName(this.mUIPageFragmentActivity, "com.tencent.mm.ui.tools.CountryCodeUI");
        this.mUIPageFragmentActivity.startActivityForResult(intent, (hashCode() & 16777215) + ShareElfFile.SectionHeader.SHN_ABS);
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setHideCode(boolean z16) {
        this.mHideCode = z16;
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setNationality(String str) {
        HashMap<String, a> map = this.mISOCountryCodeMap;
        if (map != null) {
            Iterator<a> it = map.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a next = it.next();
                if (next.f206378a.equals(str)) {
                    this.mCountryCode = next.f206379b;
                    this.mCountryName = next.f206380c;
                    this.mCountryIsoCode = next.f206378a;
                    break;
                }
            }
        }
        updateCountryName();
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setNationalityExcludeArray(ArrayList<String> arrayList) {
        if (arrayList != null) {
            this.mBannedCountryIsoCodes = x8.d1(arrayList);
        }
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setOnSelectCallback(KCountryCallingCodeViewOnSelectCallback kCountryCallingCodeViewOnSelectCallback) {
        this.mCallback = kCountryCallingCodeViewOnSelectCallback;
        f fVar = new f() { // from class: com.tencent.kinda.framework.widget.base.KCountryCallingCodeViewImpl.1
            @Override // od0.f
            public void handle(int i16, Intent intent) {
                String stringExtra = intent.getStringExtra("country_name");
                String stringExtra2 = intent.getStringExtra("couttry_code");
                String stringExtra3 = intent.getStringExtra("iso_code");
                if (x8.K0(stringExtra) || x8.K0(stringExtra2)) {
                    m2.j(KCountryCallingCodeViewImpl.TAG, "countryName or countrycode is null , user cancel case", null);
                    return;
                }
                KCountryCallingCodeViewImpl.this.mCountryName = stringExtra;
                KCountryCallingCodeViewImpl.this.mCountryCode = stringExtra2;
                KCountryCallingCodeViewImpl.this.mCountryIsoCode = stringExtra3;
                m2.j(KCountryCallingCodeViewImpl.TAG, "handle back mCountryName:%s.mCountryCode:%s mCountryIsoCode:%s", KCountryCallingCodeViewImpl.this.mCountryName, KCountryCallingCodeViewImpl.this.mCountryCode, KCountryCallingCodeViewImpl.this.mCountryIsoCode);
                KCountryCallingCodeViewImpl.this.updateCountryName();
                KCountryCallingCodeViewImpl.this.mCallback.onSelect(KCountryCallingCodeViewImpl.this.mCountryCode, KCountryCallingCodeViewImpl.this.mCountryIsoCode);
            }
        };
        UIPageFragmentActivity uIPageFragmentActivity = this.mUIPageFragmentActivity;
        if (uIPageFragmentActivity != null) {
            uIPageFragmentActivity.f64166t.put(Integer.valueOf((hashCode() & 16777215) + ShareElfFile.SectionHeader.SHN_ABS), fVar);
        }
    }

    @Override // com.tencent.kinda.gen.KCountryCallingCodeView
    public void setPlaceHolder(String str) {
        this.mEditText.setHint(str);
    }
}
