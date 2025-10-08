package com.tencent.mm.xwebutil;

import android.content.Intent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.y9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import nt0.u6;
import rg0.j1;

/* loaded from: classes7.dex */
public class h implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f201455d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f201456e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f201457f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f201458g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f201459h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f201460i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MMActivity f201461m;

    public h(boolean z16, long j16, String str, String str2, String str3, String str4, MMActivity mMActivity) {
        this.f201455d = z16;
        this.f201456e = j16;
        this.f201457f = str;
        this.f201458g = str2;
        this.f201459h = str3;
        this.f201460i = str4;
        this.f201461m = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        u6 u6Var;
        if (i16 != 1 || i17 != -1) {
            m2.e("XFilesReaderLogic", "sendFileToFriend, mmOnActivityResult fail, resultCode not ok", null);
            return;
        }
        if (intent == null) {
            m2.e("XFilesReaderLogic", "sendFileToFriend, mmOnActivityResult fail, retData is null", null);
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Conv_User");
        String stringExtra2 = intent.getStringExtra("custom_send_text");
        if (stringExtra == null || stringExtra.length() == 0) {
            m2.e("XFilesReaderLogic", "sendFileToFriend, mmOnActivityResult fail, toUser is null", null);
            return;
        }
        boolean zQ = a3.q();
        String toUser = this.f201457f;
        long j16 = this.f201456e;
        if (zQ && ((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa() && this.f201455d) {
            kotlin.jvm.internal.o.g(toUser, "toUser");
            if (a3.q()) {
                i8 i8VarK = sn0.g0.U0.k(toUser, j16);
                if (i8VarK != null) {
                    u6Var = new u6();
                    u6Var.f314487b = i8VarK.getMsgId();
                    u6Var.f314488c = i8VarK.V0();
                } else {
                    u6Var = null;
                }
                js.b0 b0Var = new js.b0(toUser, "");
                b0Var.f283268g = u6Var;
                if (u6Var != null) {
                    b0Var.f283266e = "forward_file_msg";
                } else {
                    b0Var.f283266e = "forward_file_path";
                }
                kotlinx.coroutines.flow.j jVarKa = ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ka(((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Ca(b0Var));
                LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
                if (lifecycleScope != null) {
                    us4.i.d(lifecycleScope, null, new b(jVarKa, null), 1, null);
                }
            } else {
                m2.e("MicroMsg.File.FileForwardHelper", "forwardFileMsg, not main process", null);
            }
        } else {
            StringBuilder sb6 = new StringBuilder("sendFileToFriend, send broadcast, filePath: ");
            String str = this.f201458g;
            sb6.append(str);
            m2.j("XFilesReaderLogic", sb6.toString(), null);
            Intent intent2 = new Intent();
            intent2.setAction("MINIQB_OPEN_RET");
            intent2.putExtra("op_type", "SEND_TO_FRIENDS");
            intent2.putExtra("file_path", str);
            intent2.putExtra("file_name", this.f201459h);
            intent2.putExtra("file_ext", this.f201460i);
            intent2.putExtra("forward_msgid", j16);
            intent2.putExtra("forward_msg_talker", toUser);
            intent2.putExtra("to_user", stringExtra);
            intent2.putExtra("send_text", stringExtra2);
            intent2.setPackage(a3.f181961b);
            this.f201461m.sendBroadcast(intent2, y9.a());
        }
        x3.h(new g(this));
    }
}
