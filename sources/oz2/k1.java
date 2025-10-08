package oz2;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ContactLabelEditStruct;
import com.tencent.mm.plugin.label.ui.ContactLabelEditUI;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class k1 implements xp4.c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactLabelEditUI f323351a;

    public k1(ContactLabelEditUI contactLabelEditUI) {
        this.f323351a = contactLabelEditUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
        ContactLabelEditUI contactLabelEditUI = this.f323351a;
        contactLabelEditUI.F.f53011i = 1;
        String strC = zw.a.c(contactLabelEditUI.f134753q, i16);
        contactLabelEditUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[dealRemoveContact]", null);
        ArrayList arrayList = contactLabelEditUI.f134759w;
        if (arrayList != null && arrayList.contains(strC)) {
            contactLabelEditUI.f134759w.remove(strC);
            ContactLabelEditStruct contactLabelEditStruct = contactLabelEditUI.F;
            contactLabelEditStruct.f53012j++;
            contactLabelEditStruct.f53013k = contactLabelEditStruct.b("DeleteUinlist", contactLabelEditStruct.f53013k + ";" + strC, true);
        }
        ArrayList arrayList2 = contactLabelEditUI.f134760x;
        if (arrayList2 != null && arrayList2.contains(strC)) {
            contactLabelEditUI.A.add(strC);
        }
        HashSet hashSet = contactLabelEditUI.f134761y;
        if (hashSet != null && hashSet.contains(strC)) {
            hashSet.remove(strC);
            contactLabelEditUI.f134762z.remove(strC);
        }
        q3 q3Var = contactLabelEditUI.G;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(TXLiteAVCode.WARNING_IGNORE_UPSTREAM_FOR_AUDIENCE);
        }
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        ContactLabelEditUI contactLabelEditUI = this.f323351a;
        contactLabelEditUI.F.f53011i = 1;
        contactLabelEditUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelEditUI", "cpan[dealAddContact]", null);
        Intent intent = new Intent();
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193826b, 1024));
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", contactLabelEditUI.getString(R.string.g8s));
        intent.putExtra("show_too_many_member", false);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        ArrayList arrayList = contactLabelEditUI.f134759w;
        if (arrayList != null) {
            intent.putExtra("always_select_contact", x8.c1(arrayList, ","));
        }
        oq4.l.v(contactLabelEditUI, ".ui.contact.SelectContactUI", intent, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL);
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference = this.f323351a.f134753q;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        ContactLabelEditUI contactLabelEditUI = this.f323351a;
        zw.f fVar = contactLabelEditUI.f134753q.L;
        if (fVar != null ? ((xp4.t1) fVar).f426119f.g(i16) : false) {
            contactLabelEditUI.F.f53010h++;
            String strC = zw.a.c(contactLabelEditUI.f134753q, i16);
            String strA = zw.a.a(contactLabelEditUI.f134753q, i16);
            if (x8.K0(strC)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", strC);
            intent.putExtra("Contact_RoomNickname", strA);
            intent.putExtra("CONTACT_INFO_UI_SOURCE", contactLabelEditUI.E ? 17 : 15);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, contactLabelEditUI);
        }
    }
}
