package oz2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;
import com.tencent.mm.ui.vj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class h3 implements tz2.a {

    /* renamed from: a */
    public boolean f323325a = false;

    /* renamed from: b */
    public final /* synthetic */ ContactLabelSelectUI f323326b;

    public h3(ContactLabelSelectUI contactLabelSelectUI) {
        this.f323326b = contactLabelSelectUI;
    }

    @Override // tz2.a
    public void a() {
        tz2.v vVar = this.f323326b.C;
        if (vVar.f368299q != vVar.f368298p) {
            vVar.f368297o++;
        }
        vVar.f368299q = -1;
        vVar.f368298p = -1;
        this.f323325a = false;
    }

    @Override // tz2.a
    public void b(int i16) {
    }

    @Override // tz2.a
    public void onItemSelected(int i16) {
        this.f323326b.C.f368299q = i16;
        if (!this.f323325a) {
            vj.a();
        }
        this.f323325a = true;
    }

    @Override // tz2.a
    public boolean onMove(int i16, int i17) throws Resources.NotFoundException {
        ContactLabelSelectUI contactLabelSelectUI = this.f323326b;
        tz2.v vVar = contactLabelSelectUI.C;
        vVar.f368298p = i17;
        boolean z16 = false;
        if (i17 == 0) {
            return false;
        }
        ArrayList arrayList = vVar.f368290e;
        if (arrayList != null) {
            z16 = true;
            if (!vVar.f368289d) {
                if (!contactLabelSelectUI.M) {
                    contactLabelSelectUI.M = true;
                    String string = contactLabelSelectUI.getResources().getString(R.string.g9y);
                    f3 f3Var = new f3(this);
                    com.tencent.mm.ui.widget.dialog.g0 g0Var = contactLabelSelectUI.V;
                    if (g0Var == null || !g0Var.isShowing()) {
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(contactLabelSelectUI);
                        r1Var.g(string);
                        r1Var.m(R.string.vi);
                        r1Var.l(new i3(contactLabelSelectUI, f3Var));
                        contactLabelSelectUI.V = r1Var.f198589c;
                        r1Var.o();
                    }
                }
                return true;
            }
            Collections.swap(arrayList, i16, i17);
            contactLabelSelectUI.C.notifyItemMoved(i16, i17);
        }
        return z16;
    }
}
