package s01;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingCloudSession;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f351308d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingCloudSession()) == 1);
        m2.j("AffBizFeatureService", "useMMNet " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
