package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.widget.EditText;
import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.FontStyle;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KBankEditView;
import com.tencent.kinda.gen.KBankEditViewOnSeletBankCallback;
import com.tencent.kinda.gen.TraitsType;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.BankEditSelectedEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.e;
import dl.n0;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class KindaBankEditViewImpl extends MMKView<EditText> implements KBankEditView {
    private byte _hellAccFlag_;
    private byte[] mBankLiskBuffer;
    private String mBankType;
    private byte[] mBankTypeLiskBuffer;
    private KBankEditViewOnSeletBankCallback mCallBack;
    private Context mContext;
    private EditText mEditText;
    private byte[] mMajorBankLiskBuffer;
    String TAG = "KindaBank.KindaBankEditViewImpl";
    private DynamicColor normalColor = new DynamicColor(-1, 0);
    private FontStyle fontStyle = FontStyle.REGULAR;
    private IListener<BankEditSelectedEvent> bankEditSelectedEventIListener = new IListener<BankEditSelectedEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.widget.base.KindaBankEditViewImpl.1
        {
            this.__eventId = -1230036023;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(BankEditSelectedEvent bankEditSelectedEvent) {
            String str;
            if (KindaWrapBankEditActivity.FLAG_ACTIVITY_CLOSE.equals(bankEditSelectedEvent.f51343g.f213635a)) {
                KindaBankEditViewImpl.this.bankEditSelectedEventIListener.dead();
                return false;
            }
            n0 n0Var = bankEditSelectedEvent.f51343g;
            if (KindaWrapBankEditActivity.FLAG_ACTIVITY_BACK.equals(n0Var.f213635a)) {
                KindaBankEditViewImpl.this.mCallBack.onSeletBank("", "");
                return false;
            }
            if (x8.M0(KindaBankEditViewImpl.this.mBankTypeLiskBuffer)) {
                str = n0Var.f213635a;
            } else {
                str = n0Var.f213635a + " " + n0Var.f213637c;
            }
            KindaBankEditViewImpl.this.mEditText.setText(str);
            if (KindaBankEditViewImpl.this.mCallBack == null) {
                return false;
            }
            KindaBankEditViewImpl.this.mBankType = n0Var.f213636b;
            KindaBankEditViewImpl.this.mCallBack.onSeletBank(str, KindaBankEditViewImpl.this.mBankType);
            return false;
        }
    };

    @Override // com.tencent.kinda.gen.KBankEditView
    public boolean getFocus() {
        return this.mEditText.isFocused();
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public FontStyle getFontStyle() {
        return this.fontStyle;
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public String getSelectedBankType() {
        return this.mBankType;
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public DynamicColor getTextColor() {
        return this.normalColor;
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public float getTextSize() {
        return this.mEditText.getTextSize();
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void openBankSelectView() throws Resources.NotFoundException {
        setFocus(true);
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setData(ITransmitKvData iTransmitKvData) {
        this.mBankLiskBuffer = iTransmitKvData.getBinary("bank_list");
        this.mBankTypeLiskBuffer = iTransmitKvData.getBinary("bank_type_list");
        this.mMajorBankLiskBuffer = iTransmitKvData.getBinary("major_bank_list");
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setFocus(boolean z16) throws Resources.NotFoundException {
        if (z16) {
            this.bankEditSelectedEventIListener.alive();
            Context context = this.mContext;
            if (context instanceof BaseFrActivity) {
                ((BaseFrActivity) context).hideTenpayKB();
            }
            Intent intent = new Intent(this.mContext, (Class<?>) KindaWrapBankEditActivity.class);
            intent.putExtra("bank_list", this.mBankLiskBuffer);
            intent.putExtra("bank_type_list", this.mBankTypeLiskBuffer);
            intent.putExtra("major_bank_list", this.mMajorBankLiskBuffer);
            Context context2 = this.mContext;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            a.d(context2, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/KindaBankEditViewImpl", "setFocus", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            a.f(context2, "com/tencent/kinda/framework/widget/base/KindaBankEditViewImpl", "setFocus", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setFontStyle(FontStyle fontStyle) {
        this.fontStyle = fontStyle;
        if (fontStyle == FontStyle.BOLD) {
            this.mEditText.setTypeface(null, 1);
        } else {
            this.mEditText.setTypeface(null, 0);
        }
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setOnSeletBankCallback(KBankEditViewOnSeletBankCallback kBankEditViewOnSeletBankCallback) {
        this.mCallBack = kBankEditViewOnSeletBankCallback;
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setSelected(String str) {
        this.mEditText.setText(str);
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setTextColor(DynamicColor dynamicColor) {
        if (ColorUtil.getColorByModeNoCompat(this.normalColor) != ColorUtil.getColorByMode(dynamicColor)) {
            this.normalColor = dynamicColor;
        }
        this.mEditText.setTextColor((int) ColorUtil.getColorByModeNoCompat(this.normalColor));
    }

    @Override // com.tencent.kinda.gen.KBankEditView
    public void setTextSize(float f16) {
        this.mEditText.setTextSize(0, MMKViewUtil.dpToPx(a3.f181960a, f16 * MMKViewUtil.getScaleSize(a3.f181960a)));
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public EditText createView(Context context) {
        EditText editText = new EditText(context);
        this.mEditText = editText;
        editText.setInputType(0);
        this.mEditText.setFocusable(false);
        this.mEditText.setBackground(null);
        this.mEditText.setHint(R.string.f49327kv0);
        this.mEditText.setTextSize(0, MMKViewUtil.dpToPx(context, MMKViewUtil.getScaleSize(context) * 17.0f));
        EditText editText2 = this.mEditText;
        editText2.setPadding(0, editText2.getHeight() / 2, 0, this.mEditText.getHeight() / 2);
        this.mEditText.setGravity(16);
        this.mEditText.setInputType(131072);
        this.mEditText.setSingleLine(false);
        e eVar = new e();
        eVar.setViewType(TraitsType.BUTTON);
        this.mEditText.setAccessibilityDelegate(eVar);
        if (ColorUtil.ifCompatKindaDarkModeDefaultColor()) {
            this.mEditText.setHintTextColor(context.getResources().getColor(R.color.f36062tk));
            this.mEditText.setTextColor(context.getResources().getColor(R.color.a0c));
        }
        this.mContext = context;
        m2.j(this.TAG, "BankEditSelected callback\uff0c\u6ce8\u518c\u76d1\u542c\uff0c\u5f53\u524d\u7ebf\u7a0b\uff1a" + Thread.currentThread().getId(), null);
        return this.mEditText;
    }
}
