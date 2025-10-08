package ev0;

import com.tencent.mm.repairer.config.msgsync.RepairerConfigNewInitSpeedUp;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f224108d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = qy1.d.g().c(new RepairerConfigNewInitSpeedUp()) == 1;
        m2.j("MicroMsg.NetSceneInit.dkInit", "init speedUp:" + z16, null);
        return Boolean.valueOf(z16);
    }
}
