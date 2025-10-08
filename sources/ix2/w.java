package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274970d;

    public w(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274970d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMEditText) this.f274970d.f133767w).setCursorVisible(false);
    }
}
