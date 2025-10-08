package hm;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.qc;
import r53.v2;
import r53.w2;

/* loaded from: classes4.dex */
public final class l implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f263272d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f263273e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f263274f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v2 f263275g;

    public l(w2 w2Var, s sVar, Context context, v2 v2Var) {
        this.f263272d = w2Var;
        this.f263273e = sVar;
        this.f263274f = context;
        this.f263275g = v2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) throws ClassNotFoundException {
        if (i16 == 15001 && i17 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            m2.j("MicroMsg.ChatRoomOpenService", "on select contact return:" + stringExtra, null);
            w2 w2Var = this.f263272d;
            w2Var.f342451m = stringExtra;
            w2Var.f342452n = intent != null ? intent.getIntExtra("key_has_create_new_group", 0) : 0;
            this.f263273e.getClass();
            Context context = this.f263274f;
            MMFragmentActivity mMFragmentActivity = context instanceof MMFragmentActivity ? (MMFragmentActivity) context : null;
            if (mMFragmentActivity == null) {
                m2.e("MicroMsg.ChatRoomOpenService", "context is not MMActivity", null);
                return;
            }
            Intent intent2 = new Intent();
            intent2.setClassName(mMFragmentActivity, "com.tencent.mm.chatroom.ui.ChatRoomBindAppUI");
            intent2.putExtra("key_bind_param", w2Var);
            mMFragmentActivity.setMMOnFragmentActivityResult(new r(this.f263275g));
            mMFragmentActivity.startActivityForResult(intent2, 15002);
        }
    }
}
