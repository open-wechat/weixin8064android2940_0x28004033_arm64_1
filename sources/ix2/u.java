package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274968d;

    public u(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274968d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f274968d.showVKB();
    }
}
