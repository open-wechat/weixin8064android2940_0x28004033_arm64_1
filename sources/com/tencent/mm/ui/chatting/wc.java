package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class wc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f193279d;

    public wc(TextPreviewUI textPreviewUI) {
        this.f193279d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextPreviewUI textPreviewUI = this.f193279d;
        com.tencent.mm.storage.i8 i8Var = textPreviewUI.f186704v;
        textPreviewUI.getClass();
        com.tencent.mm.storage.r2 r2VarQ = nt0.n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_POSITION_REMIND_MSG_TIP_IN_BOOLEAN;
        if (((Boolean) r2VarQ.m(y2Var, Boolean.TRUE)).booleanValue()) {
            tw4.e1.s(textPreviewUI.getContext(), textPreviewUI.getResources().getString(R.string.hy8), textPreviewUI.getResources().getString(R.string.hy9), new sc(textPreviewUI, i8Var));
            nt0.n8.b().q().x(y2Var, Boolean.FALSE);
        } else {
            textPreviewUI.R6(i8Var);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
