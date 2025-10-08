package r35;

import com.tencent.mm.repairer.config.global.RepairerConfigGlobalScreenListenSwitch;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f341837d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(qy1.d.g().c(new RepairerConfigGlobalScreenListenSwitch()) == 1);
    }
}
