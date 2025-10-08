package s3;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class a2 implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f351548d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final Context f351549e;

    public a2(Context context) {
        this.f351549e = context;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f351548d.iterator();
    }
}
