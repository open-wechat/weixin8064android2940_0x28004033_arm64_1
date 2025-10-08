package cu0;

import com.tencent.mm.sdk.platformtools.x8;
import gl.z0;

/* loaded from: classes7.dex */
public class a0 extends z0 {
    public static final ht4.e0 F = z0.initAutoDBInfo(a0.class);

    public boolean D0() {
        if (this.field_needToUpdate) {
            return true;
        }
        if (x8.K0(this.field_profileUrl) && x8.K0(this.field_headImageUrl)) {
            return true;
        }
        return x8.K0(this.field_userNamePY) && !x8.K0(this.field_userName);
    }

    @Override // gl.z0, ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    public boolean y0(int i16) {
        return (i16 & this.field_bitFlag) != 0;
    }
}
