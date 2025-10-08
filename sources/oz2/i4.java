package oz2;

import android.content.Intent;
import android.view.View;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f323333d;

    public i4(l4 l4Var) {
        this.f323333d = l4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/HeaderAddDataItem$HeaderAddViewItem$setHolderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k4 k4Var = this.f323333d.B;
        if (k4Var == null) {
            kotlin.jvm.internal.o.o("onAddItemClickListener");
            throw null;
        }
        ContactEditLabel contactEditLabel = ((w) k4Var).f323459a;
        com.tencent.mm.sdk.platformtools.m2.j(contactEditLabel.f134716e, "cpan[dealAddContact]", null);
        Intent intent = new Intent();
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193826b, 1024));
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", contactEditLabel.getString(R.string.g8s));
        intent.putExtra("show_too_many_member", false);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 6);
        intent.putExtra("without_openim", true);
        intent.putExtra("always_select_contact", x8.c1(contactEditLabel.f134726r, ","));
        oq4.l.v(contactEditLabel, ".ui.contact.SelectContactUI", intent, TXLiteAVCode.WARNING_AUDIO_RECORDING_WRITE_FAIL);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/HeaderAddDataItem$HeaderAddViewItem$setHolderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
