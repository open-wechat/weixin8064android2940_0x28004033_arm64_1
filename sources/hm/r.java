package hm;

import android.content.Intent;
import com.tencent.mm.ui.qc;
import r53.v2;

/* loaded from: classes4.dex */
public final class r implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f263298d;

    public r(v2 v2Var) {
        this.f263298d = v2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent bindData) {
        kotlin.jvm.internal.o.g(bindData, "bindData");
        if (i16 == 15002 && i17 == -1) {
            String stringExtra = bindData.getStringExtra("key_chat_room_open_id");
            v2 v2Var = this.f263298d;
            if (v2Var != null) {
                v2Var.a(true, null, stringExtra);
            }
        }
    }
}
