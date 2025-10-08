package sj5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public final class c {

    /* renamed from: c */
    public static final c f356867c = new c("");

    /* renamed from: a */
    public final e f356868a;

    /* renamed from: b */
    public transient c f356869b;

    public c(String str) {
        if (str != null) {
            this.f356868a = new e(str, this);
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i17 = 2;
                break;
            case 8:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i16) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i16) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static c j(g gVar) {
        if (gVar == null) {
            a(14);
            throw null;
        }
        if (gVar != null) {
            return new c(new e(gVar.h(), f356867c.i(), gVar));
        }
        e.a(17);
        throw null;
    }

    public String b() {
        String str = this.f356868a.f356873a;
        if (str != null) {
            return str;
        }
        e.a(4);
        throw null;
    }

    public c c(g gVar) {
        if (gVar != null) {
            return new c(this.f356868a.b(gVar), this);
        }
        a(8);
        throw null;
    }

    public boolean d() {
        return this.f356868a.d();
    }

    public c e() {
        c cVar = this.f356869b;
        if (cVar != null) {
            if (cVar != null) {
                return cVar;
            }
            a(6);
            throw null;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        e eVar = this.f356868a;
        e eVar2 = eVar.f356875c;
        if (eVar2 == null) {
            if (eVar.d()) {
                throw new IllegalStateException("root");
            }
            eVar.c();
            eVar2 = eVar.f356875c;
            if (eVar2 == null) {
                e.a(8);
                throw null;
            }
        }
        c cVar2 = new c(eVar2);
        this.f356869b = cVar2;
        return cVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f356868a.equals(((c) obj).f356868a);
    }

    public g f() {
        g gVarG = this.f356868a.g();
        if (gVarG != null) {
            return gVarG;
        }
        a(9);
        throw null;
    }

    public g g() {
        g gVarG;
        e eVar = this.f356868a;
        if (eVar.d()) {
            gVarG = e.f356870e;
            if (gVarG == null) {
                e.a(12);
                throw null;
            }
        } else {
            gVarG = eVar.g();
            if (gVarG == null) {
                e.a(13);
                throw null;
            }
        }
        return gVarG;
    }

    public boolean h(g gVar) {
        if (gVar == null) {
            a(12);
            throw null;
        }
        e eVar = this.f356868a;
        if (gVar == null) {
            eVar.getClass();
            e.a(15);
            throw null;
        }
        if (eVar.d()) {
            return false;
        }
        String str = eVar.f356873a;
        int iIndexOf = str.indexOf(46);
        String strH = gVar.h();
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strH.length());
        }
        return str.regionMatches(0, strH, 0, iIndexOf);
    }

    public int hashCode() {
        return this.f356868a.hashCode();
    }

    public e i() {
        e eVar = this.f356868a;
        if (eVar != null) {
            return eVar;
        }
        a(5);
        throw null;
    }

    public String toString() {
        return this.f356868a.toString();
    }

    public c(e eVar) {
        if (eVar != null) {
            this.f356868a = eVar;
        } else {
            a(2);
            throw null;
        }
    }

    public c(e eVar, c cVar) {
        if (eVar != null) {
            this.f356868a = eVar;
            this.f356869b = cVar;
        } else {
            a(3);
            throw null;
        }
    }
}
