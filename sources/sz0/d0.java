package sz0;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.MenuItem;
import android.widget.TextView;
import java.util.HashMap;
import tw4.l4;

/* loaded from: classes6.dex */
public class d0 implements l4 {

    /* renamed from: a */
    public final /* synthetic */ HashMap f359721a;

    /* renamed from: b */
    public final /* synthetic */ PackageManager f359722b;

    public d0(i0 i0Var, HashMap map, PackageManager packageManager) {
        this.f359721a = map;
        this.f359722b = packageManager;
    }

    @Override // tw4.l4
    public void a(TextView textView, MenuItem menuItem) {
        CharSequence charSequenceLoadLabel = ((ResolveInfo) this.f359721a.get(((Object) menuItem.getTitle()) + "")).loadLabel(this.f359722b);
        if (charSequenceLoadLabel != null) {
            textView.setText(charSequenceLoadLabel.toString());
        } else {
            textView.setText("");
        }
    }
}
