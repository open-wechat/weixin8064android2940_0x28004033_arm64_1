package b72;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f12888d;

    public h(di5.p pVar) {
        this.f12888d = pVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            this.f12888d.invoke(0, stringArrayListExtra);
        }
    }
}
