package com.tencent.mm.plugin.profile.half_screen;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f144658d;

    /* renamed from: e */
    public final /* synthetic */ PhonePreviewUI f144659e;

    public b1(String str, PhonePreviewUI phonePreviewUI) {
        this.f144658d = str;
        this.f144659e = phonePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("copy phone num, size: ");
        String str = this.f144658d;
        sb6.append(str.length());
        m2.j("MicroMsg.PhonePreviewUI", sb6.toString(), null);
        PhonePreviewUI phonePreviewUI = this.f144659e;
        com.tencent.mm.sdk.platformtools.b0.d(phonePreviewUI.getContext(), null, str, null);
        AppCompatActivity context = phonePreviewUI.getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.d(R.string.st);
        b4Var.f198356f = false;
        b4Var.c();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/PhonePreviewUI$loadCustomView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
