package fz3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f234376d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$checkHlgSupport$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$checkHlgSupport$2");
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_hdr_check_hlg, true));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$checkHlgSupport$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.config.ImproveSnsConfig$checkHlgSupport$2");
        return boolValueOf;
    }
}
