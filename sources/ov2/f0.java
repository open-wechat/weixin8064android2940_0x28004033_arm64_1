package ov2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322629d;

    public f0(PostCommentDialogUI postCommentDialogUI) {
        this.f322629d = postCommentDialogUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        PostCommentDialogUI.K6(this.f322629d);
        ie0.a.i(false, this, "com/tencent/mm/plugin/game/luggage/ui/circle/PostCommentDialogUI$init$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
