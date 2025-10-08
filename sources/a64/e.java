package a64;

import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f1454d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f1455e;

    public e(String str, ArrayList doWhatItemList) {
        o.g(doWhatItemList, "doWhatItemList");
        this.f1454d = str;
        this.f1455e = doWhatItemList;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 3;
    }
}
