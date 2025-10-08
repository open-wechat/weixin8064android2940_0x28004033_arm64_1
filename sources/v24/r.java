package v24;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class r implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377969d;

    public r(FMessageConversationUI fMessageConversationUI) {
        this.f377969d = fMessageConversationUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            FMessageConversationUI fMessageConversationUI = this.f377969d;
            fMessageConversationUI.f162272i = rawX;
            fMessageConversationUI.f162273m = (int) motionEvent.getRawY();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
