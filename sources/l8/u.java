package l8;

import c8.x;

/* loaded from: classes15.dex */
public abstract class u {
    public static boolean a(int i16, j9.p pVar, boolean z16) throws x {
        if (pVar.f278623c - pVar.f278622b < 7) {
            if (z16) {
                return false;
            }
            throw new x("too short header: " + (pVar.f278623c - pVar.f278622b));
        }
        if (pVar.m() != i16) {
            if (z16) {
                return false;
            }
            throw new x("expected header type " + Integer.toHexString(i16));
        }
        if (pVar.m() == 118 && pVar.m() == 111 && pVar.m() == 114 && pVar.m() == 98 && pVar.m() == 105 && pVar.m() == 115) {
            return true;
        }
        if (z16) {
            return false;
        }
        throw new x("expected characters 'vorbis'");
    }
}
