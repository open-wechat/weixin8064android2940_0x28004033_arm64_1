package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.KCardNumberEditView;
import com.tencent.kinda.gen.KCardNumberEditViewOnTextChangedCallback;
import com.tencent.kinda.gen.KCardNumberEditViewOnTextEndEditingCallback;
import com.tencent.kinda.gen.KViewOnClickCallback;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.mm.wallet_core.b;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class KindaCardNumberEditViewImpl extends MMKView<TenpaySecureEditText> implements KCardNumberEditView {
    private KCardNumberEditViewOnTextChangedCallback m_callback;
    private KCardNumberEditViewOnTextEndEditingCallback m_endEditingCallback;
    private TenpaySecureEditText cardNumberView = null;
    private DynamicColor normalColor = new DynamicColor(-1, 0);
    private DynamicColor hintColor = new DynamicColor(-1, 0);

    public void callbackKindaTextEndEditing() {
        KCardNumberEditViewOnTextEndEditingCallback kCardNumberEditViewOnTextEndEditingCallback = this.m_endEditingCallback;
        if (kCardNumberEditViewOnTextEndEditingCallback != null) {
            TenpaySecureEditText tenpaySecureEditText = this.cardNumberView;
            b.a().g();
            kCardNumberEditViewOnTextEndEditingCallback.onTextEndEditing(tenpaySecureEditText.getEncryptDataWithHash(false, true));
        }
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public boolean getFocus() {
        return this.cardNumberView.isFocused();
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public String getHint() {
        return this.cardNumberView.getHint().toString();
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public DynamicColor getHintColor() {
        return this.hintColor;
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public int getInputTextLength() {
        return this.cardNumberView.getInputLength();
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public DynamicColor getTextColor() {
        return this.normalColor;
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public String getValue() {
        TenpaySecureEditText tenpaySecureEditText = this.cardNumberView;
        b.a().g();
        return tenpaySecureEditText.getEncryptDataWithHash(false, true);
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public boolean isBankCardNumber() {
        return this.cardNumberView.isBankcardNum();
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setFocus(boolean z16) {
        if (z16 && this.cardNumberView.isFocused()) {
            this.cardNumberView.clearFocus();
        }
        if (z16) {
            this.cardNumberView.requestFocus();
        } else {
            this.cardNumberView.clearFocus();
            callbackKindaTextEndEditing();
        }
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setHint(String str) {
        this.cardNumberView.setHint(str);
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setHintColor(DynamicColor dynamicColor) {
        if (ColorUtil.getColorByModeNoCompat(this.hintColor) != ColorUtil.getColorByMode(dynamicColor)) {
            this.hintColor = dynamicColor;
        }
        this.cardNumberView.setHintTextColor((int) ColorUtil.getColorByModeNoCompat(this.hintColor));
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setOnTextChangedCallback(KCardNumberEditViewOnTextChangedCallback kCardNumberEditViewOnTextChangedCallback) {
        this.m_callback = kCardNumberEditViewOnTextChangedCallback;
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setOnTextEndEditingCallback(KCardNumberEditViewOnTextEndEditingCallback kCardNumberEditViewOnTextEndEditingCallback) {
        this.m_endEditingCallback = kCardNumberEditViewOnTextEndEditingCallback;
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setText(String str) {
        this.cardNumberView.setText(str);
        TenpaySecureEditText tenpaySecureEditText = this.cardNumberView;
        tenpaySecureEditText.setSelection(tenpaySecureEditText.getText().toString().length());
        this.cardNumberView.clearFocus();
    }

    @Override // com.tencent.kinda.gen.KCardNumberEditView
    public void setTextColor(DynamicColor dynamicColor) {
        if (ColorUtil.getColorByModeNoCompat(this.normalColor) != ColorUtil.getColorByMode(dynamicColor)) {
            this.normalColor = dynamicColor;
        }
        this.cardNumberView.setTextColor((int) ColorUtil.getColorByModeNoCompat(this.normalColor));
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public TenpaySecureEditText createView(Context context) throws Resources.NotFoundException {
        TenpaySecureEditText tenpaySecureEditText = new TenpaySecureEditText(context);
        this.cardNumberView = tenpaySecureEditText;
        tenpaySecureEditText.setIsBankcardFormat(true);
        this.cardNumberView.setBackground(null);
        this.cardNumberView.setInputType(131072);
        this.cardNumberView.setSingleLine(false);
        this.cardNumberView.setTextSize(0, MMKViewUtil.dpToPx(context, MMKViewUtil.getScaleSize(context) * 17.0f));
        this.cardNumberView.setPadding(0, 0, lk.a(context, 4), 0);
        this.cardNumberView.setCursorStyle(R.drawable.afr);
        this.cardNumberView.setregExFilterInput("[^0-9]");
        if (ColorUtil.ifCompatKindaDarkModeDefaultColor()) {
            this.cardNumberView.setClearBtnDrawableId(com.tencent.kinda.framework.R.raw.kinda_actionbar_icon_light_clear, 0, 16, 16);
        } else {
            this.cardNumberView.setClearBtnDrawableId(com.tencent.kinda.framework.R.raw.kinda_actionbar_icon_dark_clear, 0, 16, 16);
        }
        TenpaySecureEditText.setSalt(r1.D());
        this.cardNumberView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(24)});
        this.cardNumberView.addTextChangedListener(new TextWatcher() { // from class: com.tencent.kinda.framework.widget.base.KindaCardNumberEditViewImpl.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                if (KindaCardNumberEditViewImpl.this.m_callback != null) {
                    KCardNumberEditViewOnTextChangedCallback kCardNumberEditViewOnTextChangedCallback = KindaCardNumberEditViewImpl.this.m_callback;
                    TenpaySecureEditText tenpaySecureEditText2 = KindaCardNumberEditViewImpl.this.cardNumberView;
                    b.a().g();
                    kCardNumberEditViewOnTextChangedCallback.onTextChanged(tenpaySecureEditText2.getEncryptDataWithHash(false, true));
                }
            }
        });
        if (context instanceof BaseFrActivity) {
            ((BaseFrActivity) context).setEditFocusListener(this.cardNumberView, 0, false);
        }
        this.cardNumberView.setId(com.tencent.kinda.framework.R.id.kinda_bank_card_input);
        this.cardNumberView.setKindaEditTextCallBackListener(new TenpaySecureEditText.IKindaEditTextCallBackListener() { // from class: com.tencent.kinda.framework.widget.base.KindaCardNumberEditViewImpl.2
            @Override // com.tenpay.android.wechat.TenpaySecureEditText.IKindaEditTextCallBackListener
            public void onCallBackKinda() {
                KViewOnClickCallback onClickCallback = KindaCardNumberEditViewImpl.this.getOnClickCallback();
                if (onClickCallback != null) {
                    onClickCallback.onClick(KindaCardNumberEditViewImpl.this);
                }
            }
        });
        return this.cardNumberView;
    }
}
