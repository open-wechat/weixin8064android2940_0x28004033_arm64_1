package cg1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23609d;

    /* renamed from: e */
    public final /* synthetic */ y0 f23610e;

    public j0(y0 y0Var, int i16) {
        this.f23610e = y0Var;
        this.f23609d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.e1.l(this.f23610e.f23641d, R.string.a80, R.string.a7z, R.string.a9g, R.string.a72, false, new i0(this), null, R.color.ek);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
