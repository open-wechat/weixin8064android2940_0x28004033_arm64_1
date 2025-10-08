package ix2;

import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes7.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274967d;

    public t0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274967d = groupSolitatireEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        rt.c0 c0Var = (rt.c0) bv4.n0.c(rt.c0.class);
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274967d;
        String str = groupSolitatireEditUI.C.field_creator;
        ((com.tencent.mm.feature.avatar.w) c0Var).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null) {
            groupSolitatireEditUI.f133754g.setImageResource(R.drawable.bhm);
        } else {
            groupSolitatireEditUI.f133754g.setImageBitmap(bitmapA);
        }
    }
}
