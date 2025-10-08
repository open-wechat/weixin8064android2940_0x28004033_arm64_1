package ix2;

import android.view.View;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class g0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f274936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274937e;

    public g0(GroupSolitatireEditUI groupSolitatireEditUI, MMEditText mMEditText) {
        this.f274937e = groupSolitatireEditUI;
        this.f274936d = mMEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        GroupSolitatireEditUI groupSolitatireEditUI;
        View view2;
        if (!z16 || (view2 = (groupSolitatireEditUI = this.f274937e).f133767w) == null || !groupSolitatireEditUI.H) {
            this.f274936d.setSelection(0);
        } else {
            view2.postDelayed(new e0(this), 200L);
            groupSolitatireEditUI.f133767w.postDelayed(new f0(this), 200L);
        }
    }
}
