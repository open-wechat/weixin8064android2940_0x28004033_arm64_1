package nh;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class a extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f311200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16) {
        super(i16);
        this.f311200d = i16;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        return super.size() > this.f311200d;
    }
}
