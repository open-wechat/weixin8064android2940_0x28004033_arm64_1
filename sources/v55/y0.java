package v55;

import com.tencent.mm.plugin.repairer.ui.RepairerMainUI;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y0 f379116d = new y0();

    public y0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        try {
            HashSet hashSet = RepairerMainUI.f;
            z16 = true;
        } catch (Throwable unused) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
