package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a */
    public static final d f381963a = new d();

    /* renamed from: b */
    public static final oh5.g f381964b = oh5.h.a(c.f381959d);

    public final void a(b what, List badges, String fromUrl) {
        kotlin.jvm.internal.o.g(what, "what");
        kotlin.jvm.internal.o.g(badges, "badges");
        kotlin.jvm.internal.o.g(fromUrl, "fromUrl");
        StringBuilder sb6 = new StringBuilder("#dataUpdate ");
        String str = what.f381954d;
        sb6.append(str);
        sb6.append(" fromUrl:");
        sb6.append(fromUrl);
        Object[] objArr = null;
        m2.j("LiveAnchorResRedDotUtil", sb6.toString(), null);
        String string = b().getString(str + "_last_url", "");
        if (kotlin.jvm.internal.o.b(string, fromUrl)) {
            m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case A. is equal for last update. do nothing.", null);
            return;
        }
        boolean z16 = string == null || string.length() == 0;
        d dVar = f381963a;
        if (z16) {
            m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case B. first time to fetch data.", null);
            b().putString(str + "_last_url", fromUrl);
            Iterator it = badges.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                StringBuilder sb7 = new StringBuilder("#dataUpdate ");
                sb7.append(str);
                sb7.append(" id=");
                sb7.append(aVar.f381946a);
                sb7.append(" base=");
                sb7.append(aVar.f381947b);
                sb7.append(" current=");
                int i16 = aVar.f381948c;
                sb7.append(i16);
                sb7.append(' ');
                m2.j("LiveAnchorResRedDotUtil", sb7.toString(), null);
                dVar.f(what, aVar.f381946a, i16);
            }
            return;
        }
        b().putString(str + "_last_url", fromUrl);
        Iterator it5 = badges.iterator();
        while (it5.hasNext()) {
            a aVar2 = (a) it5.next();
            String str2 = aVar2.f381946a;
            int i17 = dVar.b().getInt(str + "_key_" + str2, -1);
            m2.j("LiveAnchorResRedDotUtil", "#getVersion " + str + ' ' + str2 + '=' + i17, objArr);
            StringBuilder sb8 = new StringBuilder("#dataUpdate ");
            sb8.append(str);
            sb8.append(" id=");
            String str3 = aVar2.f381946a;
            sb8.append(str3);
            sb8.append(" base=");
            int i18 = aVar2.f381947b;
            sb8.append(i18);
            sb8.append(" current=");
            int i19 = aVar2.f381948c;
            sb8.append(i19);
            sb8.append("  localVersion=");
            sb8.append(i17);
            sb8.append(' ');
            m2.j("LiveAnchorResRedDotUtil", sb8.toString(), null);
            if (i19 > i18) {
                if (i19 != i17) {
                    m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case C-1.", null);
                    dVar.e(what, str3);
                } else {
                    m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case C-2.", null);
                }
            } else if (i19 != i18) {
                objArr = null;
                m2.e("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case ERROR-1. hell? why currentVersion < baselineVersion", null);
                dVar.f(what, str3, i19);
            } else if (i17 > i18) {
                m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case D-1.", null);
                dVar.d(what, str3);
            } else if (i17 == i18) {
                m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case D-2.", null);
                dVar.d(what, str3);
            } else {
                m2.j("LiveAnchorResRedDotUtil", "#dataUpdate " + str + " case D-3.", null);
                dVar.e(what, str3);
            }
            objArr = null;
            dVar.f(what, str3, i19);
        }
    }

    public final r4 b() {
        return (r4) ((oh5.n) f381964b).getValue();
    }

    public final boolean c(b what, String id6) {
        kotlin.jvm.internal.o.g(what, "what");
        kotlin.jvm.internal.o.g(id6, "id");
        StringBuilder sb6 = new StringBuilder("#hasRedDotMark ");
        String str = what.f381954d;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(id6);
        m2.j("LiveAnchorResRedDotUtil", sb6.toString(), null);
        boolean z16 = b().getBoolean(str + "_red_dot_" + id6, false);
        m2.j("LiveAnchorResRedDotUtil", "#isRedDotMark " + str + ' ' + id6 + '=' + z16, null);
        return z16;
    }

    public final void d(b what, String id6) {
        kotlin.jvm.internal.o.g(what, "what");
        kotlin.jvm.internal.o.g(id6, "id");
        StringBuilder sb6 = new StringBuilder("#removeRedDotMark ");
        String str = what.f381954d;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(id6);
        m2.j("LiveAnchorResRedDotUtil", sb6.toString(), null);
        b().remove(str + "_red_dot_" + id6);
    }

    public final void e(b what, String id6) {
        kotlin.jvm.internal.o.g(what, "what");
        kotlin.jvm.internal.o.g(id6, "id");
        StringBuilder sb6 = new StringBuilder("#saveRedDotMark ");
        String str = what.f381954d;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(id6);
        m2.j("LiveAnchorResRedDotUtil", sb6.toString(), null);
        b().putBoolean(str + "_red_dot_" + id6, true);
    }

    public final void f(b bVar, String str, int i16) {
        m2.j("LiveAnchorResRedDotUtil", "#saveVersion " + bVar.f381954d + ' ' + str + '=' + i16, null);
        r4 r4VarB = b();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(bVar.f381954d);
        sb6.append("_key_");
        sb6.append(str);
        r4VarB.putInt(sb6.toString(), i16);
    }
}
