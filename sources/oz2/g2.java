package oz2;

import android.content.Intent;
import android.view.View;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import com.tencent.mm.repairer.config.global.RepairerConfigNewSelectLabel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323314d;

    public g2(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323314d = contactLabelManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ContactLabelManagerUI contactLabelManagerUI = this.f323314d;
        int i16 = ContactLabelManagerUI.Y;
        contactLabelManagerUI.getClass();
        if (qy1.d.g().c(new RepairerConfigNewSelectLabel()) == 1) {
            sz2.t tVar = (sz2.t) d05.z.f207384a.a(contactLabelManagerUI).a(sz2.t.class);
            kz2.l.a(kz2.l.f294663a, tVar.getIntent().getIntExtra("key_label_click_source", 0), 4, 0, 0, 0, 28, null);
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(tVar.getActivity());
            tVar.f359972d = z3Var;
            z3Var.f197543b = tVar;
            com.tencent.mm.ui.tools.z3 z3Var2 = tVar.f359972d;
            if (z3Var2 != null) {
                z3Var2.e();
            }
            tw4.f3 f3Var = new tw4.f3(tVar.getActivity(), false);
            f3Var.y(48);
            f3Var.l(new sz2.q(tVar));
            f3Var.L.setText(tVar.getString(R.string.mbc));
            f3Var.M.setHint(tVar.getString(R.string.mbc));
            f3Var.N.setOnClickListener(new tw4.c3(f3Var, new sz2.r(tVar, f3Var)));
            f3Var.A();
            f3Var.M.postDelayed(new sz2.s(f3Var, tVar), 100L);
            tVar.f359974f = f3Var;
        } else {
            kz2.n.a(contactLabelManagerUI.getIntent().getIntExtra("key_label_click_source", 0), 4L, 0L, 0L, 0L);
            ArrayList arrayList2 = contactLabelManagerUI.C;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11347, 1, 0);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11347, 1, 1);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "dz[dealAddLabel]", null);
            Intent intent = new Intent();
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193826b, 1024));
            intent.putExtra("last_page_source_type", 1);
            intent.putExtra("list_type", 1);
            intent.putExtra("titile", contactLabelManagerUI.getString(R.string.g8s));
            intent.putExtra("show_too_many_member", false);
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 5);
            intent.putExtra("label_source", "label_source_Address");
            intent.putExtra("without_openim", true);
            oq4.l.v(contactLabelManagerUI, ".ui.contact.SelectContactUI", intent, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/ContactLabelManagerUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
