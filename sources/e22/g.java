package e22;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import g32.u5;
import kotlin.jvm.internal.o;
import rg0.j1;
import tw4.t4;
import wq4.al2;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class g implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f218023d;

    public g(i iVar) {
        this.f218023d = iVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String username;
        if (menuItem.getItemId() == 10001) {
            i iVar = this.f218023d;
            sw0 sw0Var = iVar.f218026g;
            if (sw0Var == null) {
                m2.j("FinderActivityShareHandler", "closeActivity invalid eventInfo null", null);
                return;
            }
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            AppCompatActivity activity = iVar.f441035d;
            o.g(activity, "activity");
            al2 al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
            new u5(1, Long.valueOf(sw0Var.getLong(0)), username, null, al2VarJ3).M(activity, activity.getResources().getString(R.string.f9y), 500L);
            j1.d().g(new u5(1, Long.valueOf(sw0Var.getLong(0)), username, null, al2VarJ3));
        }
    }
}
