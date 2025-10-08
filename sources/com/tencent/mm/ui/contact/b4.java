package com.tencent.mm.ui.contact;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.ForwardToWeWorkStruct;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class b4 {
    public static final int a(com.tencent.mm.storage.i8 i8Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (i8Var == null) {
            return -1;
        }
        int type = i8Var.getType();
        if (i8Var.n2()) {
            type = 49;
        }
        int i16 = 1;
        if (type != 1) {
            i16 = 2;
            if (type != 3) {
                if (type == 34) {
                    return 10;
                }
                if (type == 1040187441) {
                    return 11;
                }
                if (type == 42) {
                    return 20;
                }
                if (type == 43) {
                    return 3;
                }
                if (type == 66 || type == 67) {
                    return 20;
                }
                switch (type) {
                    case 47:
                        com.tencent.mm.feature.emoji.api.z5 z5Var = (com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class);
                        String strI0 = i8Var.I0();
                        IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) z5Var).ga(strI0 != null ? strI0 : "");
                        ((com.tencent.mm.feature.emoji.b1) ((com.tencent.mm.feature.emoji.api.d6) bv4.n0.c(com.tencent.mm.feature.emoji.api.d6.class))).getClass();
                        kotlin.jvm.internal.o.f(com.tencent.mm.smiley.g.b(), "getInstance(...)");
                        return ru1.m.e(iEmojiInfoGa);
                    case 48:
                        return 6;
                    case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                        bn4.b bVar = new bn4.b();
                        String strX1 = i8Var.X1();
                        if (strX1 == null) {
                            strX1 = "";
                        }
                        bVar.fromXml(strX1, "");
                        int integer = bVar.getInteger(bVar.f437858d + 6);
                        if (integer != 2) {
                            if (integer == 24) {
                                return 13;
                            }
                            i16 = 5;
                            if (integer != 33 && integer != 36) {
                                if (integer == 51) {
                                    return 8;
                                }
                                if (integer == 63) {
                                    return 12;
                                }
                                if (integer != 5) {
                                    return integer != 6 ? -1 : 4;
                                }
                                return 7;
                            }
                        }
                        return i16;
                    default:
                        return -1;
                }
            }
        }
        return i16;
    }

    public static final void b(Integer num, String str, Integer num2, Integer num3, String str2, int i16) {
        ForwardToWeWorkStruct forwardToWeWorkStruct = new ForwardToWeWorkStruct();
        forwardToWeWorkStruct.f55400d = num != null ? num.intValue() : 0L;
        if (str == null) {
            str = "";
        }
        forwardToWeWorkStruct.f55401e = forwardToWeWorkStruct.b("ChatName", str, true);
        forwardToWeWorkStruct.f55402f = num2 != null ? num2.intValue() : 0L;
        forwardToWeWorkStruct.f55403g = num3 != null ? num3.intValue() : 0L;
        if (str2 == null) {
            str2 = "";
        }
        forwardToWeWorkStruct.p(str2);
        forwardToWeWorkStruct.f55405i = i16;
        forwardToWeWorkStruct.k();
        String strN = forwardToWeWorkStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("ForwardReporter", "report%s %s", 27331, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
