package la;

import java.util.Map;

/* loaded from: classes14.dex */
public final class y extends a {

    /* renamed from: d, reason: collision with root package name */
    public final Object f296960d;

    /* renamed from: e, reason: collision with root package name */
    public Object f296961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z f296962f;

    public y(z zVar, Object obj, Object obj2) {
        this.f296962f = zVar;
        this.f296960d = obj;
        this.f296961e = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f296960d.equals(entry.getKey()) && this.f296961e.equals(entry.getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f296960d;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f296961e;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return this.f296960d.hashCode() ^ this.f296961e.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        Object objPut = this.f296962f.put(this.f296960d, obj);
        this.f296961e = obj;
        return objPut;
    }
}
