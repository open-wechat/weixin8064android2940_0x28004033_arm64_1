package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.kinda.gen.ClearButtonMode;
import com.tencent.kinda.gen.KPhoneEditText;
import com.tencent.mm.R;
import tw4.e1;
import z95.x;

/* loaded from: classes10.dex */
public class KindaPhoneEditTextImpl extends MMKEditText implements KPhoneEditText {
    private ClearButtonMode clearButtonMode = ClearButtonMode.WHILEEDITING;

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.gen.KEditText
    public ClearButtonMode getClearButtonMode() {
        return this.clearButtonMode;
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.gen.KEditText
    public boolean getFocus() {
        return this.editText.isFocused();
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.gen.KEditText
    public String getText() {
        Editable text = this.editText.getText();
        if (text != null) {
            return text.toString();
        }
        return null;
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.gen.KEditText
    public void setFocus(boolean z16) {
        if (z16) {
            this.editText.requestFocus();
        } else {
            this.editText.clearFocus();
        }
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.gen.KEditText
    public void setText(String str) {
        if (str == null || getText().equals(str)) {
            return;
        }
        this.editText.setText(str);
        if (str.contains("+")) {
            this.editText.setSelection(str.length());
        }
    }

    @Override // com.tencent.kinda.gen.KPhoneEditText
    public void showTip(String str, String str2) throws Resources.NotFoundException {
        BaseFrActivity baseFrActivity = this.mBaseFrActivity;
        String string = baseFrActivity.getResources().getString(R.string.kix);
        String string2 = baseFrActivity.getResources().getString(R.string.kmf);
        x xVar = new x();
        View viewInflate = ((LayoutInflater) baseFrActivity.getSystemService("layout_inflater")).inflate(R.layout.d7w, (ViewGroup) null);
        if (str2 != null && !str2.isEmpty()) {
            ((TextView) viewInflate.findViewById(R.id.f43513ob5)).setText(str2);
        }
        baseFrActivity.addDialog(e1.v(baseFrActivity, string, string2, viewInflate, xVar));
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKEditText, com.tencent.kinda.framework.widget.base.MMKView
    public LinearLayout createView(Context context) throws Resources.NotFoundException {
        LinearLayout linearLayoutCreateView = super.createView(context);
        if (context instanceof BaseFrActivity) {
            setMaxLength(11);
            ((BaseFrActivity) context).setEditFocusListener(this.editText, 0, false);
        }
        ViewGroup.LayoutParams layoutParams = this.editText.getLayoutParams();
        layoutParams.height = -2;
        this.editText.setLayoutParams(layoutParams);
        return linearLayoutCreateView;
    }
}
