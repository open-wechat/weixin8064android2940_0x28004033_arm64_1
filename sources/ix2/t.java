package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274966d;

    public t(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274966d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f274966d.showVKB();
    }
}
