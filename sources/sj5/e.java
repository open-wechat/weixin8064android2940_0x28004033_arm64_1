package sj5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: e */
    public static final g f356870e = g.m("<root>");

    /* renamed from: f */
    public static final Pattern f356871f = Pattern.compile("\\.");

    /* renamed from: g */
    public static final di5.l f356872g = new d();

    /* renamed from: a */
    public final String f356873a;

    /* renamed from: b */
    public transient c f356874b;

    /* renamed from: c */
    public transient e f356875c;

    /* renamed from: d */
    public transient g f356876d;

    public e(String str, c cVar) {
        if (str == null) {
            a(0);
            throw null;
        }
        if (cVar == null) {
            a(1);
            throw null;
        }
        this.f356873a = str;
        this.f356874b = cVar;
    }

    public static /* synthetic */ void a(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                i17 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        if (i16 != 1) {
            switch (i16) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "other";
                    break;
                case 17:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i16) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 18:
                objArr[1] = "toString";
                break;
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
            case 16:
                objArr[2] = "startsWith";
                break;
            case 17:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public e b(g gVar) {
        String strH;
        if (gVar == null) {
            a(9);
            throw null;
        }
        if (d()) {
            strH = gVar.h();
        } else {
            strH = this.f356873a + "." + gVar.h();
        }
        return new e(strH, this, gVar);
    }

    public final void c() {
        String str = this.f356873a;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f356876d = g.j(str.substring(iLastIndexOf + 1));
            this.f356875c = new e(str.substring(0, iLastIndexOf));
        } else {
            this.f356876d = g.j(str);
            this.f356875c = c.f356867c.i();
        }
    }

    public boolean d() {
        return this.f356873a.isEmpty();
    }

    public boolean e() {
        if (this.f356874b == null) {
            String str = this.f356873a;
            if (str == null) {
                a(4);
                throw null;
            }
            if (str.indexOf(60) >= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f356873a.equals(((e) obj).f356873a);
    }

    public List f() {
        List listEmptyList;
        if (d()) {
            listEmptyList = Collections.emptyList();
        } else {
            String[] strArrSplit = f356871f.split(this.f356873a);
            di5.l transform = f356872g;
            o.g(strArrSplit, "<this>");
            o.g(transform, "transform");
            ArrayList arrayList = new ArrayList(strArrSplit.length);
            for (String str : strArrSplit) {
                arrayList.add(((d) transform).invoke(str));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList != null) {
            return listEmptyList;
        }
        a(14);
        throw null;
    }

    public g g() {
        g gVar = this.f356876d;
        if (gVar != null) {
            if (gVar != null) {
                return gVar;
            }
            a(10);
            throw null;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        c();
        g gVar2 = this.f356876d;
        if (gVar2 != null) {
            return gVar2;
        }
        a(11);
        throw null;
    }

    public c h() {
        c cVar = this.f356874b;
        if (cVar == null) {
            c cVar2 = new c(this);
            this.f356874b = cVar2;
            return cVar2;
        }
        if (cVar != null) {
            return cVar;
        }
        a(5);
        throw null;
    }

    public int hashCode() {
        return this.f356873a.hashCode();
    }

    public String toString() {
        String strH = d() ? f356870e.h() : this.f356873a;
        if (strH != null) {
            return strH;
        }
        a(18);
        throw null;
    }

    public e(String str) {
        if (str != null) {
            this.f356873a = str;
        } else {
            a(2);
            throw null;
        }
    }

    public e(String str, e eVar, g gVar) {
        if (str != null) {
            this.f356873a = str;
            this.f356875c = eVar;
            this.f356876d = gVar;
            return;
        }
        a(3);
        throw null;
    }
}
