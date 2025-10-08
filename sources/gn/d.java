package gn;

import ah0.v;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: d */
    public static int f254627d;

    /* renamed from: i */
    public static long f254632i;

    /* renamed from: a */
    public static final d f254624a = new d();

    /* renamed from: b */
    public static final ConcurrentHashMap f254625b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f254626c = new ConcurrentHashMap();

    /* renamed from: e */
    public static String f254628e = "";

    /* renamed from: f */
    public static di5.l f254629f = a.f254621d;

    /* renamed from: g */
    public static final ArrayList f254630g = new ArrayList();

    /* renamed from: h */
    public static final oh5.g f254631h = oh5.h.a(b.f254622d);

    public final int a(Context context, i8 msgInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        int iC = c(f254628e);
        if (iC != 1) {
            if (iC != 2) {
                return iC;
            }
            f254627d = 0;
            e().x(f254628e, 0);
            return 0;
        }
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198356f = false;
        b4Var.d(R.string.ncx);
        b4Var.c();
        f254632i = msgInfo.getMsgId();
        f(msgInfo);
        e().x(f254628e, 2);
        int iN = e().n("enable_times", 0);
        m2.j("MicroMsg.AutoTranslationCache", "buttonClick() auto translation enable times: " + iN, null);
        if (iN == 0 || iN == 1) {
            e().x("enable_times", iN + 1);
        } else if (iN == 2) {
            e().x("enable_times", iN + 1);
            m2.j("MicroMsg.AutoTranslationCache", "buttonClick() auto translation insert system tips after: [" + msgInfo.j() + "](" + msgInfo.getMsgId() + ')', null);
            String strV0 = msgInfo.V0();
            long msgId = msgInfo.getMsgId();
            m2.j("MicroMsg.AutoTranslationSysTipHelper", "insertSysTip talkerMap:" + strV0 + ", msgId:" + msgId, null);
            v.J(null, new f(new i8(), strV0, msgId));
        }
        return 2;
    }

    public final void b(boolean z16, long j16) {
        if (z16) {
            return;
        }
        if (!(f254628e.length() == 0) && c(f254628e) == 0) {
            int i16 = f254627d + 1;
            if (i16 <= 3) {
                f254630g.add(Long.valueOf(j16));
            }
            if (i16 >= 3) {
                e().x(f254628e, 1);
            }
            f254627d = i16;
        }
    }

    public final int c(String talker) {
        kotlin.jvm.internal.o.g(talker, "talker");
        if (e().i("enable_globally", false)) {
            return 2;
        }
        return e().n(talker, 0);
    }

    public final int d(String talker, long j16) {
        Long l16;
        boolean z16;
        kotlin.jvm.internal.o.g(talker, "talker");
        if (!e().i("enable_globally", false) && (l16 = (Long) f254625b.get(talker)) != null && l16.longValue() == j16) {
            Iterator it = f254630g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                if (((Number) it.next()).longValue() == j16) {
                    z16 = true;
                    break;
                }
            }
            if (!z16) {
                return c(talker);
            }
        }
        return 0;
    }

    public final r4 e() {
        return (r4) ((oh5.n) f254631h).getValue();
    }

    public final void f(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        f254629f.invoke(msgInfo);
        f254626c.put(Long.valueOf(msgInfo.getMsgId()), Boolean.TRUE);
        String talker = f254628e;
        long createTime = msgInfo.getCreateTime();
        kotlin.jvm.internal.o.g(talker, "talker");
        if (createTime > e().p(talker.concat("@last_translation"), 0L)) {
            e().y(f254628e + "@last_translation", createTime);
        }
    }
}
