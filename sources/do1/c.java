package do1;

import android.content.Intent;
import com.tencent.mm.ui.v9;
import i40.x;

/* loaded from: classes13.dex */
public class c implements x {

    /* renamed from: a */
    public final /* synthetic */ v9 f215165a;

    public c(d dVar, v9 v9Var) {
        this.f215165a = v9Var;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) {
        this.f215165a.mmOnActivityResult(i16, i17, intent);
    }
}
