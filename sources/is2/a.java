package is2;

/* loaded from: classes9.dex */
public abstract class a implements h {
    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        h hVar = (h) obj;
        if (getPriority() < hVar.getPriority()) {
            return -1;
        }
        return getPriority() > hVar.getPriority() ? 1 : 0;
    }
}
