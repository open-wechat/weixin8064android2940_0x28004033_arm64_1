package xa3;

import android.app.Activity;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import rg0.j1;
import wq4.i72;

/* loaded from: classes7.dex */
public final class f0 {

    /* renamed from: b */
    public static boolean f421892b = true;

    /* renamed from: c */
    public static String f421893c = "";

    /* renamed from: d */
    public static int f421894d;

    /* renamed from: e */
    public static Integer f421895e;

    /* renamed from: f */
    public static Long f421896f;

    /* renamed from: h */
    public static boolean f421898h;

    /* renamed from: i */
    public static i72 f421899i;

    /* renamed from: j */
    public static com.tencent.mm.protobuf.g f421900j;

    /* renamed from: k */
    public static final List f421901k;

    /* renamed from: l */
    public static final ArrayList f421902l;

    /* renamed from: m */
    public static final HashMap f421903m;

    /* renamed from: n */
    public static final HashMap f421904n;

    /* renamed from: o */
    public static final HashMap f421905o;

    /* renamed from: p */
    public static final HashMap f421906p;

    /* renamed from: q */
    public static za3.t f421907q;

    /* renamed from: r */
    public static int f421908r;

    /* renamed from: s */
    public static boolean f421909s;

    /* renamed from: t */
    public static Activity f421910t;

    /* renamed from: a */
    public static final f0 f421891a = new f0();

    /* renamed from: g */
    public static final HashMap f421897g = new HashMap();

    static {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        f421901k = listSynchronizedList;
        f421902l = new ArrayList();
        f421903m = new HashMap();
        f421904n = new HashMap();
        f421905o = new HashMap();
        f421906p = new HashMap();
        new q3(Looper.getMainLooper(), e0.f421888d);
    }

    public final void a(boolean z16) {
        f421898h = z16;
        i72 i72Var = f421899i;
        String string = i72Var != null ? i72Var.getString(5) : null;
        com.tencent.mm.protobuf.g gVar = f421900j;
        if (string == null || gVar == null) {
            return;
        }
        j1.d().g(new za3.r(string, gVar, z16, 0));
    }

    public final void b() {
        StringBuilder sb6 = new StringBuilder("onSessionEnd, songName:");
        i72 i72Var = f421899i;
        sb6.append(i72Var != null ? i72Var.getString(0) : null);
        sb6.append(", singer:");
        i72 i72Var2 = f421899i;
        sb6.append(i72Var2 != null ? i72Var2.getString(1) : null);
        m2.j("MicroMsg.Mv.MvChattingDataManger", sb6.toString(), null);
        a(true);
        f421902l.clear();
        f421892b = true;
    }
}
