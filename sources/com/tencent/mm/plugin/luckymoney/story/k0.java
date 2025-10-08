package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;

/* loaded from: classes4.dex */
public class k0 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f137198d;

    public k0(String str) {
        this.f137198d = str;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        m2.j("MicroMsg.EnvelopeStoryVideoManager", "task callback: %s", Integer.valueOf(i16));
        if (i16 == 0) {
            return 0;
        }
        w6.h(this.f137198d);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
