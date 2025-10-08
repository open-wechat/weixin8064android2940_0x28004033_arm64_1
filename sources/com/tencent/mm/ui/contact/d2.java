package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class d2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactRemarkInfoModUI f193728d;

    public d2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f193728d = contactRemarkInfoModUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        int itemId = menuItem.getItemId();
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f193728d;
        if (itemId != 1) {
            if (itemId == 2 && (i17 = 3 - contactRemarkInfoModUI.f193438J) > 0) {
                Intent intent = new Intent();
                intent.putExtra("max_select_count", i17);
                intent.putExtra("show_header_view", false);
                intent.putExtra("query_source_type", 19);
                intent.putExtra("send_btn_string", contactRemarkInfoModUI.getResources().getString(R.string.f46412v5));
                intent.addFlags(67108864);
                intent.putExtra("gallery_report_tag", 19);
                oq4.l.n(contactRemarkInfoModUI, "gallery", ".ui.GalleryEntryUI", intent, 200);
                return;
            }
            return;
        }
        int i18 = ContactRemarkInfoModUI.N1;
        contactRemarkInfoModUI.getClass();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = contactRemarkInfoModUI.getContext();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), contactRemarkInfoModUI.getContext());
        if (zA) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            String strL = vj0.b.L();
            String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
            ((i70.e) oVar).getClass();
            if (com.tencent.mm.pluginsdk.ui.tools.g7.k(contactRemarkInfoModUI, strL, str, 100)) {
                return;
            }
            co.a.makeText(contactRemarkInfoModUI, contactRemarkInfoModUI.getString(R.string.igw), 1).show();
        }
    }
}
