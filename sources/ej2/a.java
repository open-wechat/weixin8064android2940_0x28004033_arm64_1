package ej2;

import java.util.Comparator;
import sf2.d3;

/* loaded from: classes2.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((d3) obj).field_fileFormat.hashCode()), Integer.valueOf(((d3) obj2).field_fileFormat.hashCode()));
    }
}
