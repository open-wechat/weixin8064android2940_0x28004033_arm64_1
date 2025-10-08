package qn3;

import bv4.n0;
import com.tencent.mm.repairer.config.scan.RepairerConfigEnableLocalOCRForLongPressImage;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f338223d = new c();

    public c() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iTa = ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigEnableLocalOCRForLongPressImage());
        m2.j("MicroMsg.BizImageOCRManager", "scanConfig enableLocalOcr: " + iTa, null);
        return Boolean.valueOf(iTa == 1);
    }
}
