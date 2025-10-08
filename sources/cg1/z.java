package cg1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23642d;

    /* renamed from: e */
    public final /* synthetic */ y0 f23643e;

    public z(y0 y0Var, int i16) {
        this.f23643e = y0Var;
        this.f23642d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.BackupMoveRecoverUI", "backupmove click stop merge button.", null);
        tw4.e1.l(this.f23643e.f23641d, R.string.a7y, R.string.a7x, R.string.a9f, R.string.a72, false, new y(this), null, R.color.ek);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
