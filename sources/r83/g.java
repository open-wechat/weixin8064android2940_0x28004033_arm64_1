package r83;

import com.tencent.mm.autogen.mmdata.rpt.MultitalkScreenFunctionStruct;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: b */
    public static long f343356b = 0;

    /* renamed from: c */
    public static long f343357c = 0;

    /* renamed from: d */
    public static long f343358d = 0;

    /* renamed from: e */
    public static long f343359e = 0;

    /* renamed from: f */
    public static boolean f343360f = false;

    /* renamed from: g */
    public static String f343361g = "";

    /* renamed from: h */
    public static boolean f343362h = false;

    /* renamed from: i */
    public static int f343363i = -1;

    /* renamed from: j */
    public static int f343364j;

    /* renamed from: k */
    public static int f343365k;

    /* renamed from: m */
    public static int f343367m;

    /* renamed from: n */
    public static int f343368n;

    /* renamed from: o */
    public static int f343369o;

    /* renamed from: p */
    public static boolean f343370p;

    /* renamed from: q */
    public static boolean f343371q;

    /* renamed from: r */
    public static int f343372r;

    /* renamed from: a */
    public static final g f343355a = new g();

    /* renamed from: l */
    public static final HashSet f343366l = new HashSet();

    /* renamed from: s */
    public static final f f343373s = new f();

    /* renamed from: t */
    public static final f f343374t = new f();

    /* renamed from: u */
    public static final f f343375u = new f();

    /* renamed from: v */
    public static final f f343376v = new f();

    /* renamed from: w */
    public static final ArrayList f343377w = new ArrayList();

    public final void a(boolean z16) {
        if (f343362h) {
            m2.e("MultitalkFeatureReportH", "now is talking", null);
        }
        f343370p = false;
        f343360f = false;
        f343371q = false;
        f343368n = 0;
        f343367m = 0;
        f343372r = 0;
        f343364j = 0;
        f343365k = 0;
        f343366l.clear();
        f343377w.clear();
        ((ArrayList) f343373s.f343354a).clear();
        ((ArrayList) f343374t.f343354a).clear();
        ((ArrayList) f343375u.f343354a).clear();
        ((ArrayList) f343376v.f343354a).clear();
        f343362h = true;
        f343358d = System.currentTimeMillis();
        f343360f = z16;
    }

    public final void b(int i16, int i17) {
        if (i16 != 1) {
            f fVar = f343374t;
            if (i16 == 2) {
                fVar.b();
            } else if (i16 == 8) {
                fVar.a();
            }
        } else {
            f343371q = true;
            f343377w.add(Long.valueOf(System.currentTimeMillis()));
        }
        MultitalkScreenFunctionStruct multitalkScreenFunctionStruct = new MultitalkScreenFunctionStruct();
        if (f343360f) {
            multitalkScreenFunctionStruct.f56518i = f343356b;
        } else {
            multitalkScreenFunctionStruct.f56519j = 0L;
        }
        multitalkScreenFunctionStruct.f56514e = 1;
        multitalkScreenFunctionStruct.f56516g = i17;
        multitalkScreenFunctionStruct.f56517h = f343357c;
        multitalkScreenFunctionStruct.f56513d = multitalkScreenFunctionStruct.b("MultitalkGroupId", f343361g, true);
        multitalkScreenFunctionStruct.f56515f = i16;
        multitalkScreenFunctionStruct.k();
    }

    public final void c(List memberList) {
        o.g(memberList, "memberList");
        Iterator it = memberList.iterator();
        while (it.hasNext()) {
            f343366l.add(((MultiTalkGroupMember) it.next()).f67488d);
        }
        f343368n = Math.max(f343368n, memberList.size());
    }
}
