package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274972d;

    public x(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274972d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMEditText) this.f274972d.f133767w).setCursorVisible(true);
    }
}
