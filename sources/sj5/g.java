package sj5;

import com.tencent.live.TXLivePluginDef;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public final class g implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final String f356877d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f356878e;

    public g(String str, boolean z16) {
        if (str == null) {
            a(0);
            throw null;
        }
        this.f356877d = str;
        this.f356878e = z16;
    }

    public static /* synthetic */ void a(int i16) {
        String str = (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) ? 2 : 3];
        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        }
        if (i16 == 1) {
            objArr[1] = "asString";
        } else if (i16 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i16 == 3 || i16 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY;
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static g j(String str) {
        if (str != null) {
            return str.startsWith("<") ? m(str) : k(str);
        }
        a(9);
        throw null;
    }

    public static g k(String str) {
        if (str != null) {
            return new g(str, false);
        }
        a(5);
        throw null;
    }

    public static boolean l(String str) {
        if (str == null) {
            a(6);
            throw null;
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    public static g m(String str) {
        if (str == null) {
            a(8);
            throw null;
        }
        if (str.startsWith("<")) {
            return new g(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': ".concat(str));
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f356877d.compareTo(((g) obj).f356877d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f356878e == gVar.f356878e && this.f356877d.equals(gVar.f356877d);
    }

    public String h() {
        String str = this.f356877d;
        if (str != null) {
            return str;
        }
        a(1);
        throw null;
    }

    public int hashCode() {
        return (this.f356877d.hashCode() * 31) + (this.f356878e ? 1 : 0);
    }

    public String i() {
        if (this.f356878e) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strH = h();
        if (strH != null) {
            return strH;
        }
        a(2);
        throw null;
    }

    public String toString() {
        return this.f356877d;
    }
}
