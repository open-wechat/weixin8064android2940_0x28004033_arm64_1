package fh3;

import com.tencent.mm.vfs.r6;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f229348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f229349e;

    public a0(c0 c0Var, int i16) {
        this.f229348d = c0Var;
        this.f229349e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        r6 r6Var = new r6(py2.a.a());
        boolean zM = r6Var.m();
        c0 c0Var = this.f229348d;
        if (!zM || !r6Var.w()) {
            d0.da(c0Var);
            return;
        }
        r6[] r6VarArrE = r6Var.E();
        if (r6VarArrE == null || r6VarArrE.length <= 0) {
            d0.da(c0Var);
            return;
        }
        int i16 = this.f229349e;
        String str = String.format("reader_%d_", Integer.valueOf(i16));
        String str2 = String.format("ReaderApp_%d", Integer.valueOf(i16));
        for (int i17 = 0; i17 < r6VarArrE.length; i17++) {
            if (c0Var != null && c0Var.a()) {
                d0.da(c0Var);
                return;
            }
            if (r6VarArrE[i17].getName().startsWith(str)) {
                r6VarArrE[i17].l();
            }
            if (r6VarArrE[i17].getName().startsWith(str2)) {
                r6VarArrE[i17].l();
            }
        }
        d0.da(c0Var);
    }

    public String toString() {
        return super.toString() + "|deleteAllPic";
    }
}
