package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274945d;

    public k0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274945d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f274945d.f133753f.fullScroll(33);
    }
}
