package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public class y0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f137243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f137244e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f137245f;

    public y0(z0 z0Var, String str, String str2) {
        this.f137245f = z0Var;
        this.f137243d = str;
        this.f137244e = str2;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "cdn callback: %s, %s", str, Integer.valueOf(i16));
        if (i16 != 0) {
            w6.h(this.f137243d);
            b1 b1Var = (b1) this.f137245f.f137248d.get();
            if (b1Var != null && b1Var.f137132a.equals(str)) {
                m2.s("MicroMsg.EnvelopeStoryVideoManager", "download video fail: %s", this.f137244e);
                b1Var.f137149r.setVisibility(0);
                b1Var.f137149r.setOnClickListener(new x0(this, b1Var));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19228, b1Var.f137134c, Integer.valueOf(b1Var.f137144m.getVideoDurationSec()), 2, Integer.valueOf(b1Var.f137140i), Integer.valueOf(b1Var.f137144m.getRealPlayDurationSec()), Integer.valueOf(b1Var.f137139h), 0, -9999);
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
