package cg1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f23634d;

    /* renamed from: e */
    public final /* synthetic */ y0 f23635e;

    public v0(y0 y0Var, int i16) {
        this.f23635e = y0Var;
        this.f23634d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.BackupMoveRecoverUI", "backupmove pause click stop merge button.", null);
        tw4.e1.l(this.f23635e.f23641d, R.string.a7y, R.string.a7x, R.string.a9f, R.string.a72, false, new u0(this), null, R.color.ek);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backupmoveui/BackupMoveRecoverUI$1$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
