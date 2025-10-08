package b72;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f12889d;

    public i(di5.p pVar) {
        this.f12889d = pVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            this.f12889d.invoke(1, stringArrayListExtra);
        }
    }
}
