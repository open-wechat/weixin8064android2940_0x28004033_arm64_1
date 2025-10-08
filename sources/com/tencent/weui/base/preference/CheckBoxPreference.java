package com.tencent.weui.base.preference;

import android.content.Context;
import android.preference.Preference;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import kf5.a;

/* loaded from: classes.dex */
public class CheckBoxPreference extends Preference {

    /* renamed from: d, reason: collision with root package name */
    public boolean f204089d;

    /* renamed from: e, reason: collision with root package name */
    public MMSwitchBtn f204090e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f204091f;

    /* renamed from: g, reason: collision with root package name */
    public int f204092g;

    /* renamed from: h, reason: collision with root package name */
    public String f204093h;

    /* renamed from: i, reason: collision with root package name */
    public int f204094i;

    /* renamed from: m, reason: collision with root package name */
    public View f204095m;

    public CheckBoxPreference(Context context) {
        this(context, null);
    }

    public boolean h() {
        MMSwitchBtn mMSwitchBtn = this.f204090e;
        return mMSwitchBtn != null ? mMSwitchBtn.f197967x : this.f204089d;
    }

    public void i(int i16) {
        this.f204094i = i16;
        TextView textView = this.f204091f;
        if (textView != null) {
            textView.setVisibility(i16);
        }
    }

    public void j(boolean z16) {
        MMSwitchBtn mMSwitchBtn = this.f204090e;
        if (mMSwitchBtn != null) {
            this.f204089d = z16;
            mMSwitchBtn.setCheck(z16);
        }
    }

    @Override // android.preference.Preference
    public void onBindView(View view) {
        super.onBindView(view);
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) view.findViewById(R.id.btf);
        this.f204090e = mMSwitchBtn;
        mMSwitchBtn.setSwitchListener(new a(this));
        this.f204090e.setCheck(this.f204089d);
        if (!isEnabled()) {
            this.f204090e.setEnabled(false);
            ((TextView) view.findViewById(android.R.id.title)).setTextColor(view.getResources().getColor(R.color.f35558fb));
        }
        TextView textView = (TextView) view.findViewById(R.id.o_v);
        this.f204091f = textView;
        String str = this.f204093h;
        int i16 = this.f204092g;
        this.f204092g = i16;
        this.f204093h = str;
        if (textView != null) {
            if (i16 > 0) {
                textView.setBackgroundResource(i16);
            }
            if (!TextUtils.isEmpty(this.f204093h)) {
                this.f204091f.setText(this.f204093h);
            }
        }
        i(this.f204094i);
    }

    @Override // android.preference.Preference
    public View onCreateView(ViewGroup viewGroup) {
        View viewOnCreateView = super.onCreateView(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewOnCreateView.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(getContext(), R.layout.f45318c13, viewGroup2);
        this.f204095m = viewOnCreateView;
        return viewOnCreateView;
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f204089d = false;
        this.f204092g = -1;
        this.f204093h = "";
        this.f204094i = 8;
        setLayoutResource(R.layout.byv);
    }
}
