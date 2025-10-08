package i05;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.contact.ContactRemarkInfoModUI;
import java.util.ArrayList;
import java.util.Collections;
import tw4.t4;

/* loaded from: classes.dex */
public class q implements t4 {

    /* renamed from: d */
    public final /* synthetic */ String f266049d;

    /* renamed from: e */
    public final /* synthetic */ r f266050e;

    public q(r rVar, String str) {
        this.f266050e = rVar;
        this.f266049d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent();
        r rVar = this.f266050e;
        intent.setClass(rVar.f266052d.getContext(), ContactRemarkInfoModUI.class);
        intent.putExtra("Contact_User", this.f266049d);
        intent.putExtra("view_mode", true);
        AppCompatActivity context = rVar.f266052d.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/contact/privacy/ContactMgrUIBase$4$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/contact/privacy/ContactMgrUIBase$4$2", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
