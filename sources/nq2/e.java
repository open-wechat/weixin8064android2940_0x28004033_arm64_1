package nq2;

import android.os.Bundle;
import com.tencent.mm.modelbase.u0;

/* loaded from: classes8.dex */
public class e implements a {
    @Override // nq2.a
    public void a(int i16, long j16, String str, String str2, String str3, String str4, int i17, float f16, int i18, boolean z16, int i19, u0 u0Var) {
        Bundle bundle = new Bundle();
        bundle.putString("err_msg", "ok");
        bundle.putString("key_pic_cdn_id", str);
        bundle.putString("key_cdn_aes_key", str2);
        bundle.putString("k_bio_id", j16 + "");
        bundle.putInt("check_alive_type", i17);
        bundle.putBoolean("selfHandle", true);
        d dVar = new d();
        dVar.f313335d = bundle;
        u0Var.onSceneEnd(0, 0, "ok", dVar);
    }

    @Override // nq2.a
    public String b() {
        return "faceverify_ticket";
    }

    @Override // nq2.a
    public int getType() {
        return 0;
    }
}
