package com.tencent.mm.plugin.multitask;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public final class u0 {

    /* renamed from: a */
    public static final u0 f141695a = new u0();

    /* renamed from: b */
    public static final wu0.g f141696b;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417280a = true;
        fVar.f417288i = 1;
        fVar.f417291l = Bitmap.Config.RGB_565;
        f141696b = fVar.a();
    }

    public final boolean a(Bitmap bmp, String src, String destPath) {
        kotlin.jvm.internal.o.g(bmp, "bmp");
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bmp.getByteCount());
            bmp.copyPixelsToBuffer(byteBufferAllocate);
            return ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ba(byteBufferAllocate.array(), src, destPath, bmp.getWidth(), bmp.getHeight(), bmp.getWidth(), bmp.getHeight(), 2, 0, new byte[0]) == 0;
        } catch (OutOfMemoryError unused) {
            m2.s("MicroMsg.MultiTaskLogic", "convertBmp2Wxam bmp OutOfMemoryError!", null);
            return false;
        }
    }

    public final String b(String str) {
        StringBuilder sb6 = new StringBuilder();
        String str2 = v0.f141794a;
        sb6.append(v0.f141795b);
        sb6.append(str);
        return sb6.toString();
    }

    public final String c(MultiTaskInfo multiTaskInfo) {
        String str = multiTaskInfo != null ? multiTaskInfo.field_id : null;
        if (str == null) {
            str = "";
        }
        return b(str);
    }
}
