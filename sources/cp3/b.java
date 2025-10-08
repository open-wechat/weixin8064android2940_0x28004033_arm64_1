package cp3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import mh3.v;
import nt0.g9;
import nt0.kc;
import nt0.s9;
import nt0.v1;
import nt0.w1;
import oh3.x1;
import org.xmlpull.v1.XmlPullParserException;
import rj.k;
import wq4.b4;
import wq4.dw;
import wq4.nh5;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a */
    public static final b f205222a = new b();

    public final b4 a(Context context, i8 msg, String str) throws XmlPullParserException, IllegalStateException, IOException, IllegalArgumentException {
        String string;
        o.g(context, "context");
        o.g(msg, "msg");
        b4 b4Var = new b4();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = msg.V0();
        oh5Var.f406578e = true;
        b4Var.f395284e = oh5Var;
        if (msg.J0() == 1) {
            oh5 oh5Var2 = new oh5();
            oh5Var2.f406577d = str;
            oh5Var2.f406578e = true;
            b4Var.f395285f = oh5Var2;
        } else {
            int iT = g9.t(msg.j());
            if (iT != -1) {
                String strJ = msg.j();
                o.f(strJ, "getContent(...)");
                String strSubstring = strJ.substring(0, iT);
                o.f(strSubstring, "substring(...)");
                int length = strSubstring.length() - 1;
                int i16 = 0;
                boolean z16 = false;
                while (i16 <= length) {
                    boolean z17 = o.i(strSubstring.charAt(!z16 ? i16 : length), 32) <= 0;
                    if (z16) {
                        if (!z17) {
                            break;
                        }
                        length--;
                    } else if (z17) {
                        i16++;
                    } else {
                        z16 = true;
                    }
                }
                String string2 = strSubstring.subSequence(i16, length + 1).toString();
                if (string2.length() > 0) {
                    str = string2;
                }
            }
            oh5 oh5Var3 = new oh5();
            oh5Var3.f406577d = str;
            oh5Var3.f406578e = true;
            b4Var.f395285f = oh5Var3;
        }
        b4Var.f395288i = 4;
        b4Var.f395289m = msg.S0();
        b4Var.f395290n = new nh5();
        b4Var.f395291o = (int) (msg.getCreateTime() / 1000);
        b4Var.f395294r = msg.P0();
        b4Var.f395286g = msg.n2() ? 49 : msg.getType();
        oh5 oh5Var4 = new oh5();
        String strJ2 = msg.j();
        boolean z18 = x8.f182599a;
        if (strJ2 == null) {
            strJ2 = "";
        }
        oh5Var4.f406577d = strJ2;
        oh5Var4.f406578e = true;
        b4Var.f395287h = oh5Var4;
        ((x1) ((v) n0.c(v.class))).aa(context, msg, b4Var);
        oh5 oh5Var5 = b4Var.f395287h;
        if (oh5Var5 != null && (string = oh5Var5.f406577d) != null) {
            int iT2 = g9.t(string);
            if (iT2 != -1) {
                String strSubstring2 = string.substring(iT2 + 1);
                o.f(strSubstring2, "substring(...)");
                int length2 = strSubstring2.length() - 1;
                int i17 = 0;
                boolean z19 = false;
                while (i17 <= length2) {
                    boolean z26 = o.i(strSubstring2.charAt(!z19 ? i17 : length2), 32) <= 0;
                    if (z19) {
                        if (!z26) {
                            break;
                        }
                        length2--;
                    } else if (z26) {
                        i17++;
                    } else {
                        z19 = true;
                    }
                }
                string = strSubstring2.subSequence(i17, length2 + 1).toString();
            }
            oh5 oh5Var6 = new oh5();
            oh5Var6.f406577d = str + ":\n" + string;
            oh5Var6.f406578e = true;
            b4Var.f395287h = oh5Var6;
        }
        return b4Var;
    }

    public final long b(b4 addMsg) throws NoSuchAlgorithmException {
        o.g(addMsg, "addMsg");
        String str = "msg_" + addMsg.f395284e + '_' + addMsg.f395285f + '_' + addMsg.f395294r + '_' + v1.a(w1.s(), kc.a()).hashCode();
        Charset charset = wk5.c.f393260a;
        byte[] bytes = str.getBytes(charset);
        o.f(bytes, "getBytes(...)");
        String strG = k.g(bytes);
        o.d(strG);
        byte[] bytes2 = strG.getBytes(charset);
        o.f(bytes2, "getBytes(...)");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bytes2);
        o.f(byteBufferWrap, "wrap(...)");
        long j16 = byteBufferWrap.getLong();
        m2.g();
        return j16;
    }

    public final dw c(List list) {
        if (list == null) {
            return null;
        }
        dw dwVar = new dw();
        String strS = w1.s();
        ArrayList<i8> arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(i8.P1((i8) it.next()));
        }
        Context context = a3.f181960a;
        for (i8 i8Var : arrayList) {
            b bVar = f205222a;
            o.d(context);
            b4 b4VarA = bVar.a(context, i8Var, strS);
            b4VarA.f395292p = s9.P(i8Var.G, i8Var.getCreateTime(), b4VarA.f395294r, bVar.b(b4VarA));
            dwVar.f397700d.add(b4VarA);
        }
        return dwVar;
    }
}
