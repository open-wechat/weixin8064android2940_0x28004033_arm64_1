package ix2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class i0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274941d;

    public i0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274941d = groupSolitatireEditUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int actionMasked = motionEvent.getActionMasked();
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274941d;
        if (actionMasked == 1 && (view instanceof MMEditText) && groupSolitatireEditUI.G) {
            ((MMEditText) view).setCursorVisible(true);
        }
        if (motionEvent.getActionMasked() == 1 && (view instanceof MMEditText)) {
            MMEditText mMEditText = (MMEditText) view;
            if (((Integer) mMEditText.getTag(R.id.guj)).intValue() == 3 && groupSolitatireEditUI.M) {
                mMEditText.setCursorVisible(true);
            }
        }
        MMEditText mMEditText2 = (MMEditText) view;
        int i16 = GroupSolitatireEditUI.V;
        groupSolitatireEditUI.getClass();
        if (mMEditText2.getLineCount() > mMEditText2.getMaxLines()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            groupSolitatireEditUI.L = true;
            if (motionEvent.getAction() == 1) {
                groupSolitatireEditUI.L = false;
                view.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
