package ol4;

import android.content.Context;
import android.os.SystemClock;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class z implements d4 {

    /* renamed from: d */
    public final /* synthetic */ a0 f320614d;

    public z(a0 a0Var) {
        this.f320614d = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        a0 a0Var = this.f320614d;
        if (a0Var.f320529e == -1) {
            boolean z16 = x8.f182599a;
            a0Var.f320529e = SystemClock.elapsedRealtime();
        }
        long j16 = a0Var.f320529e;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (jElapsedRealtime >= 3590000 && jElapsedRealtime <= 3600000) {
            Toast toast = a0Var.f320530f;
            if (toast == null) {
                Context context = a3.f181960a;
                a0Var.f320530f = co.a.makeText(context, context.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))), 0);
            } else {
                toast.setText(a3.f181960a.getString(R.string.c_3, Integer.valueOf((int) ((3600000 - jElapsedRealtime) / 1000))));
            }
            a0Var.f320530f.show();
        }
        if (jElapsedRealtime < 3600000) {
            return true;
        }
        a0Var.f320528d = true;
        a0Var.b();
        ql4.a aVar = a0Var.f320536l;
        if (aVar != null) {
            ((NoteEditorUI) aVar).q7(false);
        }
        return false;
    }
}
