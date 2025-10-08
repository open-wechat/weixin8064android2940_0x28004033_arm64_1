package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.tools.z3;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274964d;

    public s(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274964d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        z3 z3Var = this.f274964d.f133769y;
        if (z3Var != null) {
            z3Var.e();
        }
    }
}
