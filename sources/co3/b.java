package co3;

import com.tencent.mm.plugin.scanner.model.s2;
import gl.s9;
import ht4.i0;
import ht4.l0;

/* loaded from: classes11.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f25583e = {l0.getCreateSQLs(s2.D, "ScanTranslationResult")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f25584d;

    public b(i0 i0Var) {
        super(i0Var, s2.D, "ScanTranslationResult", null);
        this.f25584d = i0Var;
    }

    public boolean G0(s2 s2Var) {
        return x0(s2Var.field_originMD5) != null ? replace(s2Var) : super.insert(s2Var);
    }

    public s9 x0(String str) {
        s2 s2Var = new s2();
        s2Var.field_originMD5 = str;
        if (get(s2Var, new String[0])) {
            return s2Var;
        }
        return null;
    }
}
