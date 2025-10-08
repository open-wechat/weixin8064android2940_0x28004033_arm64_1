package vg1;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.u1;
import kotlin.jvm.internal.o;
import wg1.j;
import wg1.k;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a */
    public static final d f381511a = new d();

    /* renamed from: b */
    public static final u1 f381512b;

    static {
        u1 u1Var = u1.f202608b;
        o.f(u1Var, "getInstance(...)");
        f381512b = u1Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final wg1.b a(int i16) {
        int iC = t0.c(i16);
        if (iC != 1) {
            if (iC == 3) {
                return new wg1.g();
            }
            if (iC == 34) {
                return new k();
            }
            if (iC != 37 && iC != 40) {
                if (iC != 62) {
                    if (iC != 66) {
                        if (iC != 570425393) {
                            switch (iC) {
                                case 42:
                                    break;
                                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                case 44:
                                    break;
                                default:
                                    switch (iC) {
                                        case 47:
                                            return new wg1.f();
                                        case 48:
                                        case 50:
                                            break;
                                        case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                                            return new wg1.e();
                                        default:
                                            switch (iC) {
                                                case 10000:
                                                case 10001:
                                                case 10002:
                                                    break;
                                                default:
                                                    m2.j("MicroMsg.RoamBackupItemFactory", "unknown type, type:" + i16, null);
                                                    return null;
                                            }
                                    }
                            }
                        }
                        return new wg1.i();
                    }
                }
                return new j();
            }
        }
        return new wg1.h();
    }

    public final boolean b(int i16) {
        return i16 == 3 || i16 == 43 || i16 == 44 || i16 == 62 || i16 == 34 || t0.c(i16) == 49;
    }
}
