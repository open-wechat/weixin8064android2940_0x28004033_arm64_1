package lv0;

import ht4.q0;
import s53.i0;

/* loaded from: classes7.dex */
public class r extends q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f300842e = {"CREATE TABLE IF NOT EXISTS oplog2 ( id INTEGER PRIMARY KEY , inserTime long , cmdId int , buffer blob , reserved1 int , reserved2 long , reserved3 text , reserved4 text ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f300843d;

    public r(xu4.a0 a0Var) {
        this.f300843d = a0Var;
    }

    public boolean e0(i0 i0Var) {
        if (i0Var == null) {
            return true;
        }
        String str = "" + i0Var.f351959b;
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(i0Var.f351960c);
        return this.f300843d.delete("oplog2", "id= ? AND inserTime= ?", new String[]{str, sb6.toString()}) >= 0;
    }
}
