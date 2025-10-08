package sg1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final y f355980d = new y();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NoSuchAlgorithmException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/migration/MigrationBanner$onInitializeView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MM.Mig.MigrationBanner", "on close icon clicked", null);
        ((t) ((tt.u) bv4.n0.c(tt.u.class))).fa();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/migration/MigrationBanner$onInitializeView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
