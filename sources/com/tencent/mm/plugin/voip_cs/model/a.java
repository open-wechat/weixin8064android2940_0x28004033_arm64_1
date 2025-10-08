package com.tencent.mm.plugin.voip_cs.model;

import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class a extends v2protocal {
    int field_voipcsChannelInfoLength;
    int field_voipcsEngineInfoLength;

    /* renamed from: s2, reason: collision with root package name */
    public final byte[] f167156s2;

    /* renamed from: t2, reason: collision with root package name */
    public final byte[] f167157t2;

    public a(q3 q3Var) {
        super(q3Var);
        this.f167156s2 = new byte[2048];
        this.f167157t2 = new byte[2048];
        this.field_voipcsChannelInfoLength = 0;
        this.field_voipcsEngineInfoLength = 0;
    }
}
