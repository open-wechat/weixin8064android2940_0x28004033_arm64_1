package bm;

import android.text.TextUtils;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wechat.aff.cara.CaraAndroidSoBase;
import java.util.Optional;

/* loaded from: classes9.dex */
public class d implements CaraAndroidSoBase {
    @Override // com.tencent.wechat.aff.cara.CaraAndroidSoBase
    public Optional getSoPath() {
        String strD = yl.d.d();
        if (!TextUtils.isEmpty(strD)) {
            z7 z7VarA = z7.a(strD);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                return Optional.of(strD);
            }
        }
        return Optional.empty();
    }
}
