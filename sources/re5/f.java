package re5;

/* loaded from: classes15.dex */
public abstract class f {
    public abstract int a(int i16);

    public abstract int b(int i16);

    public abstract int c(int i16);

    public final he5.g[] d(he5.g[] gVarArr) {
        he5.g[] gVarArr2 = new he5.g[gVarArr.length];
        for (int i16 = 0; i16 < gVarArr.length; i16++) {
            he5.g gVar = gVarArr[i16];
            int iC = c(gVar.f260965d);
            i iVar = (i) this;
            me5.b bVar = iVar.f344696p;
            int i17 = gVar.f260967f;
            int iE = bVar.e(i17);
            if (iE >= 0) {
                i17 = bVar.f304618e[iE];
            } else if (i17 >= 0 && iVar.F.a(i17)) {
                i17 = -1;
            }
            gVarArr2[i16] = new he5.g(iC, gVar.f260966e, i17);
        }
        return gVarArr2;
    }

    public abstract int e(int i16);

    public abstract int f(int i16);

    public abstract int g(int i16);
}
