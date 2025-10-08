package wz4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import d30.c0;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import nt0.oa;
import o30.r;
import p53.k1;
import qr.x0;
import qt1.s;
import wk5.i0;

/* loaded from: classes7.dex */
public abstract class m {
    public static final ju0.f a(ju0.f fVar, i8 msgInfo, IEmojiInfo emoji, boolean z16, Context context) {
        o.g(fVar, "<this>");
        o.g(msgInfo, "msgInfo");
        o.g(emoji, "emoji");
        o.g(context, "context");
        fVar.x(msgInfo.J0() == 1 ? 2 : 1);
        String md52 = emoji.getMd5();
        o.f(md52, "getMd5(...)");
        fVar.y(md52);
        fVar.u(msgInfo.getMsgId());
        fVar.z(z16);
        if (emoji.k()) {
            String name = emoji.getName();
            o.f(name, "getName(...)");
            if (i0.w(name, "jsb_j", false)) {
                String string = context.getString(R.string.bwl);
                o.f(string, "getString(...)");
                fVar.w(string);
            } else {
                String name2 = emoji.getName();
                o.f(name2, "getName(...)");
                if (i0.w(name2, "jsb_s", false)) {
                    String string2 = context.getString(R.string.bwm);
                    o.f(string2, "getString(...)");
                    fVar.w(string2);
                } else {
                    String name3 = emoji.getName();
                    o.f(name3, "getName(...)");
                    if (i0.w(name3, "jsb_b", false)) {
                        String string3 = context.getString(R.string.bwk);
                        o.f(string3, "getString(...)");
                        fVar.w(string3);
                    } else {
                        String name4 = emoji.getName();
                        o.f(name4, "getName(...)");
                        if (i0.w(name4, "dice", false)) {
                            String name5 = emoji.getName();
                            o.f(name5, "getName(...)");
                            fVar.w(i0.r(i0.r(name5, "dice_", "", false), ".png", "", false));
                        }
                    }
                }
            }
        } else {
            String strU = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).u(emoji.getMd5());
            boolean z17 = x8.f182599a;
            fVar.w(strU != null ? strU : "");
        }
        return fVar;
    }

    public static final ju0.l b(ju0.l lVar, i8 msgInfo) {
        o.g(lVar, "<this>");
        o.g(msgInfo, "msgInfo");
        String strI0 = msgInfo.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        lVar.y(strI0);
        on4.a aVarA = lq4.c.a(msgInfo);
        lVar.C(aVarA.u());
        lVar.B(aVarA.r());
        lVar.z(msgInfo.J0() == 1);
        if (lVar.u()) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            if (c2.ya().v2(msgInfo) != null) {
                x0 x0Var = (x0) n0.c(x0.class);
                g73.a aVarA2 = k1.a(msgInfo);
                r rVar = (r) x0Var;
                rVar.getClass();
                String str = String.format("%s_%s", Arrays.copyOf(new Object[]{aVarA2.a(), Long.valueOf(aVarA2.f236580a)}, 2));
                o.f(str, "format(...)");
                Float f16 = (Float) rVar.Pa().get(str);
                float fFloatValue = (f16 == null ? 0.0f : f16.floatValue()) * 100;
                StringBuilder sb6 = new StringBuilder();
                sb6.append((int) fFloatValue);
                sb6.append('%');
                lVar.E(sb6.toString());
                lVar.D(msgInfo.S0() != 1);
                lVar.A(!lVar.w());
            } else {
                lVar.D(false);
            }
        } else {
            lVar.D(true);
        }
        g73.e eVar = new g73.e();
        oa.a(eVar, msgInfo);
        lVar.x(eVar);
        return lVar;
    }
}
