package j43;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.mvvm.MvvmContactListUI;
import d35.f3;
import d35.j4;
import d35.l3;
import d35.s3;
import d35.w2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276648d;

    public a1(MassSendHistoryUI massSendHistoryUI) {
        this.f276648d = massSendHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SensorController sensorController = MassSendHistoryUI.f139749r;
        MassSendHistoryUI massSendHistoryUI = this.f276648d;
        massSendHistoryUI.getClass();
        Intent intent = new Intent(massSendHistoryUI, (Class<?>) MvvmContactListUI.class);
        intent.putExtra("titile", massSendHistoryUI.getContext().getString(R.string.m6m));
        intent.putExtra("list_type", 0);
        intent.putExtra("list_attr", 64);
        intent.putExtra("menu_mode", 2);
        intent.putExtra("key_confirm_menu_name", massSendHistoryUI.getString(R.string.df7));
        intent.putExtra("recommend_chatroom", true);
        intent.putExtra("need_show_expand_btn", true);
        intent.putExtra("default_multi_search", true);
        intent.putExtra("need_show_multiSelect_bottom", true);
        intent.putExtra("block_contact", x8.J1(h5.c(), ","));
        intent.putExtra("max_limit_num", h43.k0.fa().c());
        intent.putExtra("too_many_member_tip_string", massSendHistoryUI.getString(R.string.m69, Integer.valueOf(h43.k0.fa().c())));
        intent.putExtra("too_many_member_tip_ok_string", massSendHistoryUI.getString(R.string.f46425vi));
        d05.j0.a(intent, i45.b1.class);
        d05.j0.a(intent, i45.t.class);
        d05.j0.a(intent, i45.g1.class);
        d05.j0.a(intent, d35.d1.class);
        d05.j0.a(intent, b35.g1.class);
        d05.j0.a(intent, b35.i.class);
        d05.j0.a(intent, s3.class);
        d05.j0.a(intent, j4.class);
        d05.j0.a(intent, d35.s.class);
        d05.j0.a(intent, f3.class);
        d05.j0.a(intent, l3.class);
        d05.j0.a(intent, w2.class);
        d05.j0.a(intent, d35.l2.class);
        massSendHistoryUI.startActivityForResult(intent, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
