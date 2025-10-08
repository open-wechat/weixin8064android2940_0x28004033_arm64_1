package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f274958d;

    public o(GroupSolitatireEditUI groupSolitatireEditUI, Runnable runnable) {
        this.f274958d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f274958d.run();
    }
}
