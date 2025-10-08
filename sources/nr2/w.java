package nr2;

/* loaded from: classes14.dex */
public final class w {
    public w(kotlin.jvm.internal.i iVar) {
    }

    public final y a() {
        y yVar;
        y yVar2 = y.f313531e;
        if (yVar2 != null) {
            return yVar2;
        }
        synchronized (this) {
            yVar = y.f313531e;
            if (yVar == null) {
                yVar = new y();
                y.f313531e = yVar;
            }
        }
        return yVar;
    }
}
