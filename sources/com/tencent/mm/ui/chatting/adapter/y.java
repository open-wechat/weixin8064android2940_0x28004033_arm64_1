package com.tencent.mm.ui.chatting.adapter;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;
import com.tencent.mm.ui.chatting.gallery.n3;
import com.tencent.mm.ui.chatting.gallery.p3;
import com.tencent.mm.ui.chatting.presenter.n1;
import com.tencent.mm.ui.chatting.presenter.u1;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f186818d;

    public y(z zVar, a0 a0Var) {
        this.f186818d = zVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z zVar = this.f186818d;
        boolean z16 = !zVar.f186823h.isChecked();
        p3 p3Var = n3.f189191a;
        int iF = p3Var.f();
        CheckBox checkBox = zVar.f186823h;
        if (iF < 9 || !z16) {
            checkBox.setChecked(z16);
        }
        a0 a0Var = zVar.f186826n;
        if (a0Var.f186749p != null) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            w wVarV = a0Var.v(iIntValue);
            n1 n1Var = (n1) a0Var.f186749p;
            n1Var.getClass();
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[onCheck] isChecked :%s pos:%s", Boolean.valueOf(z16), Integer.valueOf(iIntValue));
            u1 u1Var = n1Var.f189965a;
            if (!z16 || p3Var.f() < 9) {
                if (z16) {
                    p3Var.a(wVarV.f186811b);
                } else {
                    p3Var.e(wVarV.f186811b);
                }
                ox4.d dVar = u1Var.f190015d;
                int iF2 = p3Var.f();
                MediaHistoryGalleryUI mediaHistoryGalleryUI = (MediaHistoryGalleryUI) dVar;
                mediaHistoryGalleryUI.setMMTitle(mediaHistoryGalleryUI.getString(R.string.fjy, Integer.valueOf(iF2)));
                mediaHistoryGalleryUI.K6(iF2);
            } else {
                Context context = u1Var.f190017f;
                co.a.makeText(context, context.getResources().getString(R.string.fjk, 9), 1).show();
                u1Var.f190020i.notifyItemChanged(iIntValue);
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/adapter/MediaHistoryGalleryAdapter$ViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
