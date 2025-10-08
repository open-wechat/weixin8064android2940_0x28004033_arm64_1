package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164480d;

    public z5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f164480d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164480d;
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        if (mMEditText != null) {
            mMEditText.requestFocus();
        }
        textStatusDoWhatActivityV2.X6();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
