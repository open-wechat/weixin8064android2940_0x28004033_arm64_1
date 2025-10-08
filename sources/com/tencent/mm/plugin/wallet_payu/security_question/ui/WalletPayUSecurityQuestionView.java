package com.tencent.mm.plugin.wallet_payu.security_question.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxpay.j;
import com.tencent.mm.ui.tools.CustomFitTextView;

/* loaded from: classes3.dex */
public class WalletPayUSecurityQuestionView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f171252d;

    /* renamed from: e, reason: collision with root package name */
    public CustomFitTextView f171253e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f171254f;

    /* renamed from: g, reason: collision with root package name */
    public String f171255g;

    public WalletPayUSecurityQuestionView(Context context, AttributeSet attributeSet, int i16) {
        String string;
        String str;
        boolean z16;
        super(context, attributeSet);
        this.f171254f = context;
        string = "";
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f178362a, -1, 0);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(13, 0);
            String string2 = resourceId != 0 ? context.getString(resourceId) : "";
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(8, 0);
            string = resourceId2 != 0 ? context.getString(resourceId2) : "";
            boolean z17 = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
            z16 = z17;
            str = string;
            string = string2;
        } else {
            str = "";
            z16 = false;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c9_, (ViewGroup) this, true);
        this.f171252d = (TextView) viewInflate.findViewById(R.id.o_q);
        this.f171253e = (CustomFitTextView) viewInflate.findViewById(R.id.l26);
        this.f171252d.setText(string);
        CustomFitTextView customFitTextView = this.f171253e;
        customFitTextView.d(str, customFitTextView.f196813h, customFitTextView.f196816n, customFitTextView.f196814i, customFitTextView.getResources().getColor(R.color.f36062tk));
        if (!z16) {
            this.f171253e.setEnabled(false);
            this.f171253e.setFocusable(false);
            this.f171253e.setClickable(false);
            this.f171253e.setBackgroundResource(R.drawable.f38936b84);
            setBackgroundResource(R.drawable.bfj);
            return;
        }
        this.f171253e.setEnabled(false);
        this.f171253e.setTextColor(getResources().getColor(R.color.a_r));
        this.f171253e.setFocusable(false);
        this.f171253e.setClickable(false);
        this.f171253e.setBackgroundResource(R.drawable.f38936b84);
        setBackgroundResource(R.drawable.f38111q2);
    }

    public String getCurrentQuestion() {
        return this.f171255g;
    }

    public void setQuestionText(String str) {
        this.f171255g = str;
        KeyListener keyListener = this.f171253e.getKeyListener();
        this.f171253e.setInputType(1);
        this.f171253e.setKeyListener(null);
        setValStr(str);
        this.f171253e.setKeyListener(keyListener);
    }

    public void setValStr(String str) {
        CustomFitTextView customFitTextView = this.f171253e;
        customFitTextView.d(str, 3, false, -1, customFitTextView.getCurrentTextColor());
    }

    public WalletPayUSecurityQuestionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
