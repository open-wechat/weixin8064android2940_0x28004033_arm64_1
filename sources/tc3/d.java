package tc3;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class d implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final d f363598d = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((c) obj).getPriority() - ((c) obj2).getPriority();
    }
}
