package j43;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class y1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276795d;

    public y1(MassSendMsgUI massSendMsgUI) {
        this.f276795d = massSendMsgUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendMsgUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ChatFooter chatFooter = this.f276795d.f139768i;
        if (chatFooter != null) {
            chatFooter.f0(true);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/masssend/ui/MassSendMsgUI$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
