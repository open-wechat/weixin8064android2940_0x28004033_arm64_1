package wk5;

/* loaded from: classes8.dex */
public final class n extends ph5.h {

    /* renamed from: e */
    public final /* synthetic */ q f393301e;

    public n(q qVar) {
        this.f393301e = qVar;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // ph5.b
    public int d() {
        return this.f393301e.f393304a.groupCount() + 1;
    }

    @Override // java.util.List
    public Object get(int i16) {
        String strGroup = this.f393301e.f393304a.group(i16);
        return strGroup == null ? "" : strGroup;
    }

    @Override // ph5.h, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // ph5.h, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
