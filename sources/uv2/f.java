package uv2;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;
import d30.z;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class f implements qc {

    /* renamed from: d */
    public final /* synthetic */ i f376252d;

    /* renamed from: e */
    public final /* synthetic */ String f376253e;

    /* renamed from: f */
    public final /* synthetic */ MMFragmentActivity f376254f;

    /* renamed from: g */
    public final /* synthetic */ String f376255g;

    /* renamed from: h */
    public final /* synthetic */ HashMap f376256h;

    public f(i iVar, String str, MMFragmentActivity mMFragmentActivity, String str2, HashMap map) {
        this.f376252d = iVar;
        this.f376253e = str;
        this.f376254f = mMFragmentActivity;
        this.f376255g = str2;
        this.f376256h = map;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1001) {
            i iVar = this.f376252d;
            if (i17 != -1) {
                a aVar = iVar.f376263c;
                if (aVar != null) {
                    aVar.onCancel();
                }
                m2.j("MiniGameVideoShareProcessor", "gamelog.share , share video ,shareToFriend cancel", null);
                return;
            }
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            if (x8.K0(stringExtra)) {
                a aVar2 = iVar.f376263c;
                if (aVar2 != null) {
                    aVar2.a("toUser is null");
                }
                m2.e("MiniGameVideoShareProcessor", "gamelog.share , share video , toUser is null", null);
            }
            String stringExtra2 = intent != null ? intent.getStringExtra("custom_send_text") : null;
            z zVar = (z) n0.c(z.class);
            String str = this.f376253e;
            ((c30.i) zVar).da(str, new e(this.f376252d, this.f376254f, this.f376255g, str, stringExtra, this.f376256h, stringExtra2));
        }
    }
}
