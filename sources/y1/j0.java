package y1;

/* loaded from: classes12.dex */
public enum j0 implements i0 {
    Active,
    ActiveParent,
    Captured,
    Deactivated,
    DeactivatedParent,
    Inactive;

    public final boolean h() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3 || iOrdinal == 4) {
                return true;
            }
            if (iOrdinal != 5) {
                throw new oh5.j();
            }
        }
        return false;
    }

    public boolean i() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                throw new oh5.j();
            }
        }
        return false;
    }
}
