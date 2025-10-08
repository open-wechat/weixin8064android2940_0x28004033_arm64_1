package qz0;

import android.content.Intent;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.ui.v9;

/* loaded from: classes7.dex */
public class e4 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ rz0.a f340997d;

    /* renamed from: e */
    public final /* synthetic */ h4 f340998e;

    public e4(h4 h4Var, rz0.a aVar) {
        this.f340998e = h4Var;
        this.f340997d = aVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1) {
            ((MobileFriendUI) this.f340998e.f196425e).M6(this.f340997d);
        }
    }
}
