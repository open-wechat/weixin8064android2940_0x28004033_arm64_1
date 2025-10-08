package com.tencent.liteav.videobase.c;

import android.opengl.GLES20;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* loaded from: classes13.dex */
public abstract class e extends com.tencent.liteav.videobase.a.a {

    /* renamed from: i */
    protected final GLConstants.ColorSpace f28226i;

    /* renamed from: j */
    protected final GLConstants.ColorRange f28227j;

    /* renamed from: k */
    private int f28228k;

    /* renamed from: l */
    private final int[] f28229l;

    /* renamed from: m */
    private int f28230m;

    /* renamed from: n */
    private int f28231n;

    public e(String str, String str2, GLConstants.ColorRange colorRange, GLConstants.ColorSpace colorSpace) {
        super(str, str2);
        int[] iArr = new int[2];
        this.f28229l = iArr;
        this.f28230m = 0;
        this.f28231n = 0;
        Arrays.fill(iArr, -1);
        this.f28226i = colorSpace == GLConstants.ColorSpace.UNKNOWN ? GLConstants.ColorSpace.BT601 : colorSpace;
        this.f28227j = colorRange == GLConstants.ColorRange.UNKNOWN ? GLConstants.ColorRange.VIDEO_RANGE : colorRange;
    }

    private void f() {
        int i16 = 0;
        while (true) {
            int[] iArr = this.f28229l;
            if (i16 >= iArr.length) {
                return;
            }
            OpenGlUtils.deleteTexture(iArr[i16]);
            this.f28229l[i16] = -1;
            i16++;
        }
    }

    public final void a(ByteBuffer byteBuffer, int i16, int i17) {
        if (this.f28230m != i16 || this.f28231n != i17) {
            f();
            this.f28230m = i16;
            this.f28231n = i17;
        }
        OpenGlUtils.loadYuv420DataToTextures(byteBuffer, e(), i16, i17, this.f28229l);
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void d() {
        f();
        super.d();
    }

    public abstract int e();

    @Override // com.tencent.liteav.videobase.a.a
    public void a(com.tencent.liteav.videobase.frame.e eVar) {
        super.a(eVar);
        this.f28228k = GLES20.glGetUniformLocation(this.f28162g, "uvTexture");
    }

    public e(String str, String str2) {
        this(str, str2, GLConstants.ColorRange.VIDEO_RANGE, GLConstants.ColorSpace.BT601);
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void a(int i16, com.tencent.liteav.videobase.frame.d dVar, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        super.a(this.f28229l[0], dVar, floatBuffer, floatBuffer2);
    }

    @Override // com.tencent.liteav.videobase.a.a
    public final void a(int i16) {
        super.a(i16);
        GLES20.glActiveTexture(33985);
        OpenGlUtils.bindTexture(b(), this.f28229l[1]);
        GLES20.glUniform1i(this.f28228k, 1);
    }
}
