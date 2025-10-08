package wd4;

import com.tencent.mm.plugin.voip_cs.model.g;

/* loaded from: classes13.dex */
public final class a implements com.tencent.mm.plugin.voip.model.b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f391260a = new a();

    @Override // com.tencent.mm.plugin.voip.model.b
    public final int a(byte[] bArr, int i16) {
        int length = bArr.length;
        return g.da().f444390a.playCallback(bArr, i16) != 0 ? 1 : 0;
    }
}
