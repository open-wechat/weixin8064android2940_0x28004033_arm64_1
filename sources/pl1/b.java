package pl1;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import nt0.kc;
import nt0.s9;
import nt0.w1;
import r53.i3;
import rg0.j1;
import sn0.g0;
import wq4.ap;
import wq4.fp;
import wq4.xo;

/* loaded from: classes7.dex */
public final class b extends a {

    /* renamed from: i */
    public final int f328120i;

    /* renamed from: m */
    public final String f328121m;

    /* renamed from: n */
    public final String f328122n;

    /* renamed from: o */
    public final String f328123o;

    /* renamed from: p */
    public final IEmojiInfo f328124p;

    static {
        String str = z.f182616a;
    }

    public b(int i16, String session_id, String from_username, String to_username, IEmojiInfo emoji, long j16, String talker) {
        o.g(session_id, "session_id");
        o.g(from_username, "from_username");
        o.g(to_username, "to_username");
        o.g(emoji, "emoji");
        o.g(talker, "talker");
        ap apVar = new ap();
        apVar.f394979r = new xo();
        apVar.f394974m = session_id;
        apVar.f394970f = to_username;
        apVar.f394969e = from_username;
        apVar.f394968d = 47;
        apVar.f394971g = z2.a(w1.s()) + session_id + j16 + '_' + (kc.c() / 1000);
        apVar.f394972h = s9.n();
        super(i16, apVar);
        this.f328120i = i16;
        this.f328121m = session_id;
        this.f328122n = from_username;
        this.f328123o = to_username;
        this.f328124p = emoji;
        xo xoVar = this.f328116d.f394979r;
        xoVar.f414504d = emoji.getMd5();
        xoVar.f414507g = emoji.getType();
        xoVar.f414505e = emoji.getSize();
        xoVar.f414508h = emoji.j();
        xoVar.f414510m = 0;
        i8 i8VarN = g0.U0.n(talker, j16);
        if (i8VarN != null) {
            i8VarN.g1(from_username + i8VarN.j());
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarN, true);
        }
    }

    @Override // pl1.a
    public void L(int i16, int i17, String str, fp resp) {
        o.g(resp, "resp");
        m2.e("Byp.CgiBypSendEmoij", "[onSendFailed] bizType=" + this.f328120i + " sessionId=" + this.f328121m + " toUsername=" + this.f328123o + " fromUsername=" + this.f328122n + " errCode:" + i17 + " errMsg:" + str, null);
    }

    @Override // pl1.a
    public void M(fp resp) {
        o.g(resp, "resp");
        m2.j("Byp.CgiBypSendEmoij", "[onSendSuccessfully] bizType=" + this.f328120i + " msgSvrId=" + resp.f399271d + "  sessionId=" + this.f328121m + " toUsername=" + this.f328123o + " fromUsername=" + this.f328122n, null);
    }
}
