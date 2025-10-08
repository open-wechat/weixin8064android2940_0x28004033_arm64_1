package rf4;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.pb;
import java.util.ArrayList;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public class d1 extends pb {

    /* renamed from: z */
    public static final ht4.e0 f344993z = pb.initAutoDBInfo(d1.class);

    /* renamed from: x */
    public ArrayList f344994x = new ArrayList();

    /* renamed from: y */
    public SparseArray f344995y;

    public d1() {
        new ArrayList();
        new ArrayList();
        this.f344995y = new SparseArray();
    }

    @Override // gl.pb, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        String str = this.field_function_list;
        String str2 = this.field_new_list;
        String str3 = this.field_banner_list;
        String str4 = this.field_type_name_list;
        try {
            if (!x8.K0(str)) {
                this.f344994x = sf4.d.h(new JSONArray(str));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.WalletFunciontListInfo", e16, "", new Object[0]);
        }
        try {
            if (!x8.K0(str2)) {
                sf4.d.i(new JSONArray(str2));
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.WalletFunciontListInfo", e17, "", new Object[0]);
        }
        try {
            if (!x8.K0(str3)) {
                sf4.d.g(new JSONArray(str3));
            }
        } catch (Exception e18) {
            m2.n("MicroMsg.WalletFunciontListInfo", e18, "", new Object[0]);
        }
        try {
            if (x8.K0(str4)) {
                return;
            }
            this.f344995y = sf4.d.k(new JSONArray(str4));
        } catch (Exception e19) {
            this.f344995y = null;
            m2.n("MicroMsg.WalletFunciontListInfo", e19, "", new Object[0]);
        }
    }

    @Override // gl.pb, ht4.f0
    public ht4.e0 getDBInfo() {
        return f344993z;
    }
}
