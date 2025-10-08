package fe5;

import android.os.HandlerThread;
import java.util.ArrayList;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f228426d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 1; i16 <= 50; i16++) {
            arrayList.add(new HandlerThread("#StubHT-" + i16));
        }
        return arrayList;
    }
}
