package tc1;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class w extends o55.r {

    /* renamed from: l1, reason: collision with root package name */
    public final /* synthetic */ View f363573l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(View view, Context context) {
        super(context);
        this.f363573l1 = view;
    }

    @Override // o55.r
    public boolean m() {
        View view = this.f363573l1;
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        view.setBackgroundResource(R.drawable.f37641dt);
        return n(0, 0);
    }

    @Override // o55.r, android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        View view = this.f363573l1;
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        view.setBackgroundResource(R.color.a9e);
        super.onDismiss();
    }
}
