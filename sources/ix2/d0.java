package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f274898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274899e;

    public d0(GroupSolitatireEditUI groupSolitatireEditUI, int i16) {
        this.f274899e = groupSolitatireEditUI;
        this.f274898d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f274898d;
        if (i16 > 0) {
            GroupSolitatireEditUI groupSolitatireEditUI = this.f274899e;
            groupSolitatireEditUI.f133753f.smoothScrollBy(0, i16 + ((MMEditText) groupSolitatireEditUI.f133767w).getLineHeight());
        }
    }
}
