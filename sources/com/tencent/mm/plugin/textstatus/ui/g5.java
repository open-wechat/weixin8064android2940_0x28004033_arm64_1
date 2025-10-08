package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class g5 implements com.tencent.mm.plugin.textstatus.convert.dowhat.u {

    /* renamed from: a */
    public final /* synthetic */ TextStatusDoWhatActivity f163993a;

    public g5(TextStatusDoWhatActivity textStatusDoWhatActivity) {
        this.f163993a = textStatusDoWhatActivity;
    }

    @Override // com.tencent.mm.plugin.textstatus.convert.dowhat.u
    public void a(View v16, String iconId) {
        Button button;
        ImageView imageView;
        InputPanelLinearLayout inputPanelLinearLayout;
        e64.b0 b0Var;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(iconId, "iconId");
        boolean zB = kotlin.jvm.internal.o.b(iconId, "userdefine");
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f163993a;
        if (!zB) {
            TextStatusDoWhatActivity.L6(textStatusDoWhatActivity, iconId);
            return;
        }
        s44.d1 d1Var = textStatusDoWhatActivity.f163579m;
        if (d1Var != null) {
            d1Var.f218989p++;
        }
        textStatusDoWhatActivity.f163590x = textStatusDoWhatActivity.findViewById(R.id.cp_);
        textStatusDoWhatActivity.B = textStatusDoWhatActivity.findViewById(R.id.ovp);
        View view = textStatusDoWhatActivity.f163590x;
        if (view != null) {
            p64.z0 z0Var = p64.z0.f325517a;
            s44.d1 d1Var2 = textStatusDoWhatActivity.f163579m;
            view.setBackgroundResource(z0Var.b((d1Var2 == null || (b0Var = d1Var2.f218980d) == null) ? null : b0Var.f219032x));
        }
        View view2 = textStatusDoWhatActivity.f163590x;
        float f16 = is4.a.f(textStatusDoWhatActivity.getContext(), R.dimen.cn);
        if (view2 != null) {
            view2.setOutlineProvider(new p64.z1(true, true, f16));
        }
        if (view2 != null) {
            view2.setClipToOutline(true);
        }
        View view3 = textStatusDoWhatActivity.f163590x;
        textStatusDoWhatActivity.f163591y = view3 != null ? (EditText) view3.findViewById(R.id.cp8) : null;
        View view4 = textStatusDoWhatActivity.f163590x;
        textStatusDoWhatActivity.f163592z = view4 != null ? (WeImageView) view4.findViewById(R.id.cp9) : null;
        p64.f.U(p64.i.a(), textStatusDoWhatActivity.f163592z, "userdefine", null, null, null, false, false, 124, null);
        View view5 = textStatusDoWhatActivity.f163590x;
        if (view5 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view5, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = textStatusDoWhatActivity.B;
        if (view6 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view6, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity", "showCustomDialog", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = textStatusDoWhatActivity.B;
        if (view7 != null) {
            view7.setOnClickListener(h5.f164039d);
        }
        String str = textStatusDoWhatActivity.f163577h;
        if (str.length() > 0) {
            EditText editText = textStatusDoWhatActivity.f163591y;
            if (editText != null) {
                editText.setText(str);
            }
            EditText editText2 = textStatusDoWhatActivity.f163591y;
            if (editText2 != null) {
                editText2.setSelection(str.length());
            }
        }
        textStatusDoWhatActivity.M6();
        EditText editText3 = textStatusDoWhatActivity.f163591y;
        y4 y4Var = textStatusDoWhatActivity.A;
        if (editText3 != null) {
            editText3.removeTextChangedListener(y4Var);
        }
        EditText editText4 = textStatusDoWhatActivity.f163591y;
        if (editText4 != null) {
            editText4.addTextChangedListener(y4Var);
        }
        View view8 = textStatusDoWhatActivity.f163590x;
        if (view8 != null && (inputPanelLinearLayout = (InputPanelLinearLayout) view8.findViewById(R.id.cow)) != null) {
            inputPanelLinearLayout.a(textStatusDoWhatActivity);
        }
        View view9 = textStatusDoWhatActivity.f163590x;
        if (view9 != null && (imageView = (ImageView) view9.findViewById(R.id.hkr)) != null) {
            imageView.setOnClickListener(new i5(textStatusDoWhatActivity));
        }
        View view10 = textStatusDoWhatActivity.f163590x;
        if (view10 != null && (button = (Button) view10.findViewById(R.id.b0z)) != null) {
            button.setOnClickListener(new j5(textStatusDoWhatActivity, iconId));
        }
        View view11 = textStatusDoWhatActivity.f163590x;
        textStatusDoWhatActivity.C = view11 != null ? (TextView) view11.findViewById(R.id.oqc) : null;
        EditText editText5 = textStatusDoWhatActivity.f163591y;
        if (editText5 != null) {
            editText5.requestFocus();
        }
        textStatusDoWhatActivity.showVKB();
    }
}
