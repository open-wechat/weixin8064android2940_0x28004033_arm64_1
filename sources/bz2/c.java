package bz2;

import gl.i6;
import ht4.e0;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class c extends i6 {

    /* renamed from: u, reason: collision with root package name */
    public static final e0 f18724u = i6.initAutoDBInfo(c.class);

    /* renamed from: t, reason: collision with root package name */
    public ArrayList f18725t;

    @Override // gl.i6, ht4.f0
    public e0 getDBInfo() {
        return f18724u;
    }

    public boolean y0(String str, String str2) {
        if (str != null || str2 == null) {
            return str == null || str.equals(str2);
        }
        return false;
    }
}
