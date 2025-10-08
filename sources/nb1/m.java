package nb1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public enum m {
    PORTRAIT(1),
    UNSPECIFIED(-1),
    LANDSCAPE_SENSOR(6),
    LANDSCAPE_LOCKED(0),
    LANDSCAPE_LEFT(8),
    LANDSCAPE_RIGHT(0);


    /* renamed from: n */
    public static final m[] f309628n;

    /* renamed from: d */
    public final int f309630d;

    static {
        m mVar = LANDSCAPE_SENSOR;
        m mVar2 = LANDSCAPE_LOCKED;
        f309628n = new m[]{LANDSCAPE_LEFT, LANDSCAPE_RIGHT, mVar2, mVar};
    }

    m(int i16) {
        this.f309630d = i16;
    }

    public static boolean b(m mVar) {
        return ym5.a.b(f309628n, mVar);
    }

    public static m c(String str) {
        m mVar;
        if (!"landscape".equals(str)) {
            if (!"portrait".equals(str)) {
                if (!"landscapeLeft".equals(str)) {
                    if (!"landscapeRight".equals(str)) {
                        if (!"auto".equals(str) && !"UNSPECIFIED".equalsIgnoreCase(str)) {
                            m[] mVarArrValues = values();
                            int length = mVarArrValues.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length) {
                                    mVar = null;
                                    break;
                                }
                                m mVar2 = mVarArrValues[i16];
                                if (mVar2.name().equalsIgnoreCase(str)) {
                                    mVar = mVar2;
                                    break;
                                }
                                i16++;
                            }
                        } else {
                            mVar = UNSPECIFIED;
                        }
                    } else {
                        mVar = LANDSCAPE_RIGHT;
                    }
                } else {
                    mVar = LANDSCAPE_LEFT;
                }
            } else {
                mVar = PORTRAIT;
            }
        } else {
            mVar = LANDSCAPE_SENSOR;
        }
        Object[] objArr = new Object[3];
        objArr[0] = str;
        objArr[1] = mVar != null ? mVar.name() : null;
        objArr[2] = Integer.valueOf(mVar == null ? -1 : mVar.f309630d);
        m2.j("Luggage.WXA.Window.Orientation", "parseOrientationString [%s]->[%s][%d]", objArr);
        return mVar;
    }

    public static m d(int i16) {
        for (m mVar : values()) {
            if (mVar.f309630d == i16) {
                return mVar;
            }
        }
        return UNSPECIFIED;
    }

    public boolean a(m mVar) {
        if (this != mVar) {
            m mVar2 = LANDSCAPE_SENSOR;
            m mVar3 = LANDSCAPE_LOCKED;
            if ((this != mVar2 || mVar != mVar3) && (this != mVar3 || mVar != mVar2)) {
                return false;
            }
        }
        return true;
    }
}
