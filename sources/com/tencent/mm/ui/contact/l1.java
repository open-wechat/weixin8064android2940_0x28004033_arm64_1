package com.tencent.mm.ui.contact;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ui.tools.MMGestureGallery;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f194066d;

    public l1(m1 m1Var) {
        this.f194066d = m1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int count;
        int itemId = menuItem.getItemId();
        m1 m1Var = this.f194066d;
        if (itemId == 0) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            ContactRemarkImagePreviewUI contactRemarkImagePreviewUI = m1Var.f194075d;
            String str = (String) contactRemarkImagePreviewUI.f193433h.get(contactRemarkImagePreviewUI.f193430e.getSelectedItemPosition());
            ContactRemarkImagePreviewUI contactRemarkImagePreviewUI2 = m1Var.f194075d;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.a(str, contactRemarkImagePreviewUI2);
            return;
        }
        if (itemId == 1) {
            ContactRemarkImagePreviewUI contactRemarkImagePreviewUI3 = m1Var.f194075d;
            int i17 = ContactRemarkImagePreviewUI.f193429p;
            contactRemarkImagePreviewUI3.getClass();
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 6, (String) contactRemarkImagePreviewUI3.f193433h.get(contactRemarkImagePreviewUI3.f193430e.getSelectedItemPosition()));
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = contactRemarkImagePreviewUI3;
            d4Var.f212569m = 46;
            doFavoriteEvent.e();
            return;
        }
        if (itemId != 2) {
            return;
        }
        ContactRemarkImagePreviewUI contactRemarkImagePreviewUI4 = m1Var.f194075d;
        MMGestureGallery mMGestureGallery = contactRemarkImagePreviewUI4.f193430e;
        if (mMGestureGallery == null || contactRemarkImagePreviewUI4.f193437o == null) {
            count = -1;
        } else {
            contactRemarkImagePreviewUI4.f193436n = true;
            int selectedItemPosition = mMGestureGallery.getSelectedItemPosition();
            if (selectedItemPosition >= 0 && selectedItemPosition < contactRemarkImagePreviewUI4.f193430e.getCount()) {
                ArrayList arrayList = contactRemarkImagePreviewUI4.f193437o.f194139d;
                if (arrayList != null) {
                    arrayList.remove(selectedItemPosition);
                }
                contactRemarkImagePreviewUI4.f193437o.notifyDataSetChanged();
            }
            count = contactRemarkImagePreviewUI4.f193437o.getCount();
        }
        if (count == 0) {
            m1Var.f194075d.L6();
        }
    }
}
