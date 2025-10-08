package xw4;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.ui.bizchat.BizChatAtSomeoneUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatAtSomeoneUI f428018d;

    public c(BizChatAtSomeoneUI bizChatAtSomeoneUI) {
        this.f428018d = bizChatAtSomeoneUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/bizchat/BizChatAtSomeoneUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        Intent intent = new Intent();
        BizChatAtSomeoneUI bizChatAtSomeoneUI = this.f428018d;
        if (i16 == 0 && BizChatAtSomeoneUI.f186295p) {
            intent.putExtra("Select_Conv_User", bizChatAtSomeoneUI.getString(R.string.a6j, ""));
            intent.putExtra("select_raw_user_name", "notify@all");
        } else {
            cu0.a0 a0Var = (cu0.a0) bizChatAtSomeoneUI.f186297f.getItem(i16);
            cu0.h hVar = bizChatAtSomeoneUI.f186300i;
            String strE0 = hVar == null ? null : hVar.E0(a0Var.field_userId);
            intent.putExtra("select_raw_user_name", a0Var.field_userId);
            intent.putExtra("Select_Conv_User", strE0);
        }
        bizChatAtSomeoneUI.setResult(-1, intent);
        bizChatAtSomeoneUI.finish();
        ie0.a.h(this, "com/tencent/mm/ui/bizchat/BizChatAtSomeoneUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
