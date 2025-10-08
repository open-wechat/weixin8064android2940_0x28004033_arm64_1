package ia4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268950d;

    public e0(l0 l0Var) {
        this.f268950d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f268950d;
        int iOrdinal = l0Var.B.ordinal();
        if (iOrdinal == 0) {
            l0Var.B = m.f268988d;
            l0Var.C(6);
        } else if (iOrdinal == 1) {
            l0Var.B = m.f268988d;
            l0.z(l0Var, false);
            l0.y(l0Var, true);
            ChatFooterPanel chatFooterPanel = l0Var.f268979t;
            if (chatFooterPanel != null) {
                chatFooterPanel.setVisibility(8);
            }
            MMEditText mMEditText = l0Var.f268972n;
            if (mMEditText != null) {
                mMEditText.setCursorVisible(false);
            }
            l0Var.B(false);
        } else if (iOrdinal == 2) {
            l0Var.E(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
