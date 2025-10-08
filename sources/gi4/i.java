package gi4;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public static final i f247273d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new q3(Looper.getMainLooper());
    }
}
