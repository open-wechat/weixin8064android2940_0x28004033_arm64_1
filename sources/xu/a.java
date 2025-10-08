package xu;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i1;
import com.tencent.mm.storage.i8;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import rn0.p0;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f427628a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f427629b = {"gh_43f2581f6fd6", "gh_3dfda90e39d6", "gh_b4af18eac3d5", "gh_f0a92aa7146c", "gh_e087bb5b95e6", "gh_579db1f2cf89", "gh_25d9ac85a4bc", "gh_22b87fa7cb3c", "gh_6e99ff560306", "notifymessage", "qqmail", "qmessage", "tmessage", "floatbottle", "facebookapp", "qqfriend", "newsapp", "feedsapp", "masssendapp", "blogapp", "voipapp", "voicevoipapp", "voiceinputapp", "googlecontact", "fmessage", "medianote", "qqsync", "lbsapp", "shakeapp", "linkedinplugin", "weixin", "gh_051d9102de63"};

    public final boolean a(i8 msg, int i16, int i17) {
        p0 p0VarG;
        o.g(msg, "msg");
        if (msg.getType() == 34 || msg.getType() == 3 || msg.getType() == 1 || msg.getType() == 452984881 || msg.getType() == 520093745 || msg.getType() == 369098801 || msg.getType() == 452984881 || msg.getType() == 520093745 || msg.getType() == 754974769 || msg.getType() == 1241514033 || msg.getType() == 979370033) {
            return false;
        }
        return (i16 == 3 || i17 == 9 || i17 == 15 || i17 == 17) && msg.w2() && (p0VarG = i1.g(msg)) != null && !x8.L0(p0VarG.f347349i);
    }

    public final boolean b(i8 msg) {
        o.g(msg, "msg");
        o.f(msg.V0(), "getTalker(...)");
        if (!xn.a.b(f427629b, r0)) {
            String strV0 = msg.V0();
            o.f(strV0, "getTalker(...)");
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(strV0, true);
            if (!(d3VarN == null ? false : d3VarN.z2())) {
                return true;
            }
        }
        return false;
    }
}
