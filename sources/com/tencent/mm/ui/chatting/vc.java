package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.util.ArrayList;
import wq4.bm0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f190258d;

    public vc(TextPreviewUI textPreviewUI) {
        this.f190258d = textPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CharSequence charSequence;
        bm0 bm0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TextPreviewUI.f186689J;
        TextPreviewUI textPreviewUI = this.f190258d;
        textPreviewUI.getClass();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        if (textPreviewUI.f186704v != null && (charSequence = textPreviewUI.f186692g) != null) {
            com.tencent.mm.pluginsdk.model.x1.m(doFavoriteEvent, charSequence.toString(), 1);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = textPreviewUI;
            d4Var.f212569m = 43;
            tl0 tl0Var = d4Var.f212557a;
            if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null) {
                bm0Var.e(textPreviewUI.f186704v.V0());
                bm0Var.j(nt0.w1.s());
                doFavoriteEvent.e();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/TextPreviewUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
