package com.tencent.wechat.mm.brand_service.jni;

import android.content.Context;
import bu0.k1;
import com.tencent.mm.pluginsdk.model.c;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.biz.b1;
import com.tencent.wechat.mm.biz.i2;
import com.tencent.wechat.mm.biz.z0;
import com.tencent.wechat.mm.brand_service.h;
import com.tencent.wechat.mm.brand_service.i;
import gu.l;
import gu.r;
import gu.r0;
import jf5.a;
import jh4.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import ql3.f;
import rg0.j1;
import rj1.f0;
import sj1.u;
import vk4.w;
import wk5.h0;
import xu.d;
import zc1.o0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0002H\u0007J\b\u0010\t\u001a\u00020\bH\u0007J\b\u0010\n\u001a\u00020\bH\u0007J\b\u0010\u000b\u001a\u00020\bH\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0007J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fR$\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/wechat/mm/brand_service/jni/BrandServiceAffBridge;", "", "", "hello", "sayHello", "Lcom/tencent/wechat/mm/brand_service/h;", "callJava", "getUserAgent", "", "getResortContext", "doDataMigrate", "doNotiDataMigrate", "", "msgId", "getResortCardContext", "Ljf5/a;", "cb", "Loh5/f0;", "setCallBack", "callback", "Ljf5/a;", "getCallback", "()Ljf5/a;", "setCallback", "(Ljf5/a;)V", "<init>", "()V", "plugin-brandecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class BrandServiceAffBridge {
    public static final BrandServiceAffBridge INSTANCE = new BrandServiceAffBridge();
    private static a callback;

    private BrandServiceAffBridge() {
    }

    public static final h callJava(h hello) {
        o.g(hello, "hello");
        h hVar = new h();
        hVar.f203802f = "use_from_java";
        return hVar;
    }

    public static final byte[] doDataMigrate() {
        i iVarA;
        if (callback != null) {
            try {
                iVarA = d.f427632a.a();
                if (iVarA.f203825d.size() == 0) {
                    f.INSTANCE.t(2053L, 23L, 1L);
                }
            } catch (Throwable th6) {
                f.INSTANCE.t(2053L, 118L, 1L);
                r rVar = r.f256012a;
                StringBuilder sb6 = new StringBuilder("markBrandServiceDataMigrateCrash key:");
                String str = l.f255961a;
                sb6.append(str);
                m2.j("MicroMsg.BrandEcsFlutterHelper", sb6.toString(), null);
                rVar.c().C(str, true);
                throw th6;
            }
        } else {
            iVarA = i.f203824h;
        }
        byte[] byteArray = iVarA.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final byte[] doNotiDataMigrate() {
        byte[] byteArray = i.f203824h.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final byte[] getResortCardContext(long msgId) {
        z0 z0Var;
        if (callback != null) {
            z0Var = new z0();
            i2 i2Var = new i2();
            String strValueOf = String.valueOf(msgId);
            k1 k1Var = k1.f17877g;
            r0 r0Var = r0.f256019a;
            o.g(strValueOf, "<this>");
            i2Var.f203246d = k1Var.o("totalExpCount_" + strValueOf + '}', 0);
            i2Var.f203247e = (int) k1Var.q(r0Var.b(strValueOf), 0L);
            i2Var.f203248f = k1Var.o("minExpIndex_" + strValueOf + '}', 0);
            z0Var.f203672d = i2Var;
        } else {
            z0Var = z0.f203671e;
        }
        byte[] byteArray = z0Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final byte[] getResortContext() {
        b1 b1Var;
        Long lH;
        if (callback != null) {
            b1Var = new b1();
            c cVar = c.f178957a;
            b1Var.f203062g = cVar.a();
            b1Var.f203063h = cVar.d();
            String str = r0.f256024f;
            if (str == null) {
                str = "";
            }
            b1Var.f203061f = str;
            b1Var.f203060e = ((f0) ((u) j1.s(u.class))).k();
            long jLongValue = 0;
            if (r0.f256030l) {
                b1Var.f203064i = 7;
                b1Var.f203065m = r0.f256038t;
                b1Var.f203059d = 0L;
            } else {
                b1Var.f203064i = 0;
                if (!r0.f256034p && (lH = h0.h(r0.f256033o)) != null) {
                    jLongValue = lH.longValue();
                }
                b1Var.f203059d = jLongValue;
            }
        } else {
            b1Var = b1.f203058v;
        }
        byte[] byteArray = b1Var.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final String getUserAgent() {
        if (callback == null) {
            return "";
        }
        Context context = a3.f181960a;
        String strA = w.f384093f.a();
        g gVar = m.f280087d;
        String strA2 = o0.a(context, strA, (w) ((n) m.f280087d).getValue());
        o.d(strA2);
        return strA2;
    }

    public static final String sayHello(String hello) {
        o.g(hello, "hello");
        return "hello from java ".concat(hello);
    }

    public final a getCallback() {
        return callback;
    }

    public final void setCallBack(a cb6) {
        o.g(cb6, "cb");
        callback = cb6;
    }

    public final void setCallback(a aVar) {
        callback = aVar;
    }
}
