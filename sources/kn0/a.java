package kn0;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class a extends w63.u {

    /* renamed from: J */
    public final ArrayList f291597J;

    public a(int i16, int i17, int i18, boolean z16) {
        super(i16, i17, i18, null, z16);
        this.f291597J = new ArrayList();
    }

    @Override // w63.u
    public boolean j() {
        return true;
    }

    @Override // w63.u
    public void k(ByteBuffer outputBuffer, MediaCodec.BufferInfo info) {
        kotlin.jvm.internal.o.g(outputBuffer, "outputBuffer");
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = this.f291597J;
        if (arrayList.size() < 0 || this.f389342u) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.sight.base.h) it.next()).d(outputBuffer, info.size, info.presentationTimeUs, (56 & 8) != 0 ? -1 : 0, (56 & 16) != 0 ? -1 : 0, (56 & 32) != 0 ? -1 : 0);
        }
    }

    @Override // w63.u
    public void l(ByteBuffer byteBuffer, MediaCodec.BufferInfo info, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = this.f291597J;
        if (arrayList.size() < 0 || byteBuffer == null || this.f389342u) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.sight.base.h) it.next()).d(byteBuffer, info.size, info.presentationTimeUs, i16, i17, i18);
        }
    }

    public final int n(com.tencent.mm.plugin.sight.base.h sightEncode, String tempPath) {
        kotlin.jvm.internal.o.g(sightEncode, "sightEncode");
        kotlin.jvm.internal.o.g(tempPath, "tempPath");
        ArrayList arrayList = this.f291597J;
        arrayList.clear();
        arrayList.add(sightEncode);
        return c(sightEncode.f152663a, tempPath);
    }
}
