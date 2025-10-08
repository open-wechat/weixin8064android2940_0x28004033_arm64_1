package rf4;

import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.ElementQuery;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes10.dex */
public class b1 {

    /* renamed from: a */
    public SparseArray f344981a = null;

    /* renamed from: b */
    public List f344982b = null;

    /* renamed from: c */
    public List f344983c;

    public ElementQuery a(String str) {
        List list = this.f344982b;
        if (list == null || list.size() == 0) {
            m2.s("MicroMsg.WalletBankElementManager", "hy: no element from given banktype", null);
            return null;
        }
        for (ElementQuery elementQuery : this.f344982b) {
            String str2 = elementQuery.f169627s;
            if (str2 != null && str2.equals(str)) {
                return elementQuery;
            }
        }
        m2.s("MicroMsg.WalletBankElementManager", "hy: not found given banktype: %s", str);
        return null;
    }

    public String b(Context context, int i16) {
        SparseArray sparseArray = this.f344981a;
        if (sparseArray != null) {
            String str = (String) sparseArray.get(i16);
            if (!x8.K0(str)) {
                return str;
            }
        }
        return context.getString(R.string.khl);
    }
}
