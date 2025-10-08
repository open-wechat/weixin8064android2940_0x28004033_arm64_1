package tl3;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes9.dex */
public final class f0 {

    /* renamed from: a */
    public static final f0 f365501a = new f0();

    /* renamed from: b */
    public static final String f365502b;

    /* renamed from: c */
    public static final String f365503c;

    /* renamed from: d */
    public static final j0 f365504d;

    /* renamed from: e */
    public static final String f365505e;

    /* renamed from: f */
    public static final String f365506f;

    /* renamed from: g */
    public static final String f365507g;

    /* renamed from: h */
    public static final String f365508h;

    /* renamed from: i */
    public static final String f365509i;

    /* renamed from: j */
    public static final String f365510j;

    /* renamed from: k */
    public static final String f365511k;

    static {
        String str = vj0.b.Y() + "app_ringtone";
        f365502b = str;
        f365503c = str + '/';
        f365504d = new j0();
        f365505e = "phonering.mp3";
        f365506f = "playend.mp3";
        f365507g = "close_sound.mp3";
        f365508h = "voip_bad_netstatus_hint.mp3";
        f365509i = "animation_ringonte_ring.wxam";
        f365510j = "animation_ringonte_ring_dark.wxam";
        f365511k = "animation_ringtone_ring_gold.wxam";
    }

    public static final Object b(String str, boolean z16, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new c0(str, z16, null), continuation);
    }

    public static final Uri c(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder();
        String str = f365503c;
        sb6.append(str);
        String str2 = f365506f;
        sb6.append(str2);
        z7 z7VarA = z7.a(sb6.toString());
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            f365501a.a();
        }
        Uri uriB = i1.b(context, new r6(str + str2));
        kotlin.jvm.internal.o.f(uriB, "getUriForFile(...)");
        return uriB;
    }

    public static final String f(boolean z16) {
        f0 f0Var = f365501a;
        return z16 ? f0Var.d(f365510j) : f0Var.d(f365509i);
    }

    public static final String g(String toUser, String fileName) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        String strR = wk5.i0.r(fileName, "/", " ", false);
        if (strR.length() == 0) {
            strR = String.valueOf(System.currentTimeMillis());
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f365503c);
        sb6.append(toUser.length() > 0 ? toUser.concat("/") : "");
        sb6.append(strR);
        r6 r6Var = new r6(sb6.toString());
        r6 r6VarR = r6Var.r();
        if (r6VarR != null && !r6VarR.m()) {
            r6VarR.H();
        }
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public static final boolean h() {
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_bluetooth_sco_ringtone_fix, true);
    }

    public static final boolean i() {
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_forbid_setmode_while_invited_ringing, false);
    }

    public static final boolean j() {
        if (!eo.h.c(29)) {
            return false;
        }
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_ringtone_ringtone_channel_grant_permission, true);
    }

    public final void a() {
        r6 r6Var = new r6(f365502b);
        if (r6Var.x()) {
            r6Var.l();
        }
        if (!r6Var.m()) {
            r6Var.H();
        }
        System.currentTimeMillis();
        if (!eo.q.b("phonering")) {
            m2.s("MicroMsg.RingBackHelper", "copyRingtone failed, expansions not ready.", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("assets:///");
        String str = f365505e;
        sb6.append(str);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        String str2 = f365503c;
        sb7.append(str2);
        sb7.append(str);
        w6.c(string, sb7.toString());
        StringBuilder sb8 = new StringBuilder("assets:///");
        String str3 = f365506f;
        sb8.append(str3);
        w6.c(sb8.toString(), str2 + str3);
        StringBuilder sb9 = new StringBuilder("assets:///");
        String str4 = f365507g;
        sb9.append(str4);
        w6.c(sb9.toString(), str2 + str4);
        StringBuilder sb10 = new StringBuilder("assets:///");
        String str5 = f365508h;
        sb10.append(str5);
        w6.c(sb10.toString(), str2 + str5);
        StringBuilder sb11 = new StringBuilder("assets:///");
        String str6 = f365509i;
        sb11.append(str6);
        w6.c(sb11.toString(), str2 + str6);
        StringBuilder sb12 = new StringBuilder("assets:///");
        String str7 = f365510j;
        sb12.append(str7);
        w6.c(sb12.toString(), str2 + str7);
        StringBuilder sb13 = new StringBuilder("assets:///");
        String str8 = f365511k;
        sb13.append(str8);
        w6.c(sb13.toString(), str2 + str8);
        System.currentTimeMillis();
    }

    public final String d(String str) {
        StringBuilder sb6 = new StringBuilder();
        String str2 = f365503c;
        sb6.append(str2);
        sb6.append(str);
        z7 z7VarA = z7.a(sb6.toString());
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            a();
        }
        String strO = new r6(str2 + str).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    public final String e(int i16, String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        return f365503c + i16 + '_' + mediaId + ".ringtone";
    }

    public final boolean k() {
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_multitalk_start_sco_when_ring, false);
    }
}
