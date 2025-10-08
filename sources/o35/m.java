package o35;

import android.view.View;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class m implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((View) obj).getHeight()), Integer.valueOf(((View) obj2).getHeight()));
    }
}
