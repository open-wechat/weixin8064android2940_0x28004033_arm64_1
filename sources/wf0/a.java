package wf0;

import android.database.Cursor;
import android.text.TextUtils;
import gl.o3;
import ht4.i0;
import ht4.l0;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f391533e;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f391534d;

    static {
        lt4.i0 i0Var = o3.f251434m;
        f391533e = new String[]{l0.getCreateSQLs(o3.f251443v, "FewShotLearning")};
    }

    public a(i0 i0Var) {
        super(i0Var, o3.f251443v, "FewShotLearning", f391533e);
        this.f391534d = i0Var;
        i0Var.i("FewShotLearning", "Alter table FewShotLearning add tag INT");
    }

    public boolean G0(String str, String str2, String str3, int i16) throws Throwable {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str)) {
            return false;
        }
        byte[] bArrB = qg0.b.b(str3.getBytes(StandardCharsets.ISO_8859_1));
        o3 o3Var = new o3();
        o3Var.field_feature_str = new String(bArrB, StandardCharsets.ISO_8859_1);
        o3Var.field_label = i16;
        o3Var.field_sample_uid = str2;
        o3Var.field_time = System.currentTimeMillis();
        o3Var.field_model = str;
        return insert(o3Var);
    }

    public final int x0(String str, int i16) {
        Cursor cursorJ = this.f391534d.j("select * from FewShotLearning where model='" + str + "' and label=" + i16, new String[0]);
        int count = cursorJ.getCount();
        cursorJ.close();
        return count;
    }
}
