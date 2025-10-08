package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274896d;

    public c0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274896d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f274896d.showVKB();
    }
}
