package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class ea implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderHighLightTopicEditView f124113d;

    public ea(FinderHighLightTopicEditView finderHighLightTopicEditView) {
        this.f124113d = finderHighLightTopicEditView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        FinderHighLightTopicEditView finderHighLightTopicEditView = this.f124113d;
        String string = finderHighLightTopicEditView.f123349f.getText().toString();
        finderHighLightTopicEditView.f123354n = string;
        int iB = com.tencent.mm.ui.tools.q3.b(32, string) / 2;
        TextView textView = finderHighLightTopicEditView.f123350g;
        textView.setText((16 - iB) + "/16");
        TextView textView2 = finderHighLightTopicEditView.f123348e;
        if (iB >= 0) {
            textView.setTextColor(finderHighLightTopicEditView.getResources().getColor(R.color.FG_2));
            textView2.setEnabled(true);
            textView2.setTextColor(finderHighLightTopicEditView.getResources().getColor(R.color.an));
            textView2.setBackgroundResource(R.drawable.wj);
            return;
        }
        textView.setTextColor(finderHighLightTopicEditView.getResources().getColor(R.color.Red_100));
        textView2.setEnabled(false);
        textView2.setTextColor(finderHighLightTopicEditView.getResources().getColor(R.color.mq));
        textView2.setBackgroundResource(R.drawable.wh);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
