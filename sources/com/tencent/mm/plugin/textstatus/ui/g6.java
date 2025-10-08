package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class g6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163994d;

    public g6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f163994d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163994d;
        textStatusDoWhatActivityV2.U6().f309176h.f226109b++;
        textStatusDoWhatActivityV2.P = "userdefine";
        ImageView imageView = textStatusDoWhatActivityV2.G;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
        p64.f.U(textStatusDoWhatActivityV2.T6(), textStatusDoWhatActivityV2.G, textStatusDoWhatActivityV2.P, null, null, null, false, false, 124, null);
        textStatusDoWhatActivityV2.Q6();
        textStatusDoWhatActivityV2.hideVKB();
        textStatusDoWhatActivityV2.X6();
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
