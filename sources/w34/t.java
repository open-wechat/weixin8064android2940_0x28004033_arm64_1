package w34;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes3.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388862d;

    public t(TalkRoomUI talkRoomUI) {
        this.f388862d = talkRoomUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TalkRoomUI talkRoomUI = this.f388862d;
        talkRoomUI.getClass();
        boolean z16 = false;
        if (x8.j1((Integer) n8.b().q().l(144641, null), 0) <= 0) {
            h2 h2Var = new h2(talkRoomUI, R.style.f50317wg);
            LinearLayout linearLayout = (LinearLayout) ad.b(a3.f181960a).inflate(R.layout.cxu, (ViewGroup) null);
            linearLayout.setMinimumWidth(10000);
            Button button = (Button) linearLayout.findViewById(R.id.h5h);
            h2Var.setCanceledOnTouchOutside(true);
            h2Var.setOnDismissListener(new a0(talkRoomUI));
            h2Var.setCancelable(false);
            button.setOnClickListener(new h(talkRoomUI, h2Var));
            h2Var.setContentView(linearLayout);
            h2Var.show();
            z16 = true;
        }
        if (!z16) {
            talkRoomUI.onBackPressed();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
