package u22;

import java.util.Observable;
import kotlin.jvm.internal.i;

/* loaded from: classes2.dex */
public final class a extends Observable {

    /* renamed from: a, reason: collision with root package name */
    public int f369184a;

    public a(int i16, int i17, i iVar) {
        this.f369184a = (i17 & 1) != 0 ? 0 : i16;
    }

    public final void a(int i16) {
        this.f369184a = i16;
        setChanged();
    }
}
