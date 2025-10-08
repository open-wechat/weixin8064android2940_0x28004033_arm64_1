package com.tencent.liteav.videobase.c;

import android.opengl.GLES20;
import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: classes13.dex */
public final class a extends e {

    /* renamed from: k, reason: collision with root package name */
    private static final float[] f28216k = {1.1644f, 1.1644f, 1.1644f, 0.0f, -0.3918f, 2.0172f, 1.596f, -0.813f, 0.0f};

    /* renamed from: l, reason: collision with root package name */
    private static final float[] f28217l = {1.0f, 1.0f, 1.0f, 0.0f, -0.3441f, 1.772f, 1.402f, -0.7141f, 0.0f};

    /* renamed from: m, reason: collision with root package name */
    private static final float[] f28218m = {1.1644f, 1.1644f, 1.1644f, 0.0f, -0.2132f, 2.1124f, 1.7927f, -0.5329f, 0.0f};

    /* renamed from: n, reason: collision with root package name */
    private static final float[] f28219n = {1.0f, 1.0f, 1.0f, 0.0f, -0.1873f, 1.8556f, 1.5748f, -0.4681f, 0.0f};

    /* renamed from: o, reason: collision with root package name */
    private static final float[] f28220o = {-0.0627451f, -0.5019608f, -0.5019608f};

    /* renamed from: p, reason: collision with root package name */
    private static final float[] f28221p = {0.0f, -0.5019608f, -0.5019608f};

    /* renamed from: q, reason: collision with root package name */
    private int f28222q;

    /* renamed from: r, reason: collision with root package name */
    private int f28223r;

    /* renamed from: com.tencent.liteav.videobase.c.a$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28224a;

        static {
            int[] iArr = new int[GLConstants.ColorRange.values().length];
            f28224a = iArr;
            try {
                iArr[GLConstants.ColorRange.FULL_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28224a[GLConstants.ColorRange.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28224a[GLConstants.ColorRange.VIDEO_RANGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(GLConstants.ColorRange colorRange, GLConstants.ColorSpace colorSpace) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying highp vec2 textureCoordinate;\nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "precision highp float;\nvarying vec2 textureCoordinate;\nuniform sampler2D inputImageTexture;\nuniform sampler2D uvTexture;\nuniform mat3 convertMatrix;\nuniform vec3 offset;\n\nvoid main()\n{\n    highp vec3 yuvColor;\n    highp vec3 rgbColor;\n\n    // Get the YUV values\n    yuvColor.x = texture2D(inputImageTexture, textureCoordinate).r;\n    yuvColor.y = texture2D(uvTexture, vec2(textureCoordinate.x, textureCoordinate.y * 0.5)).r;\n    yuvColor.z = texture2D(uvTexture, vec2(textureCoordinate.x, textureCoordinate.y * 0.5 + 0.5)).r;\n\n    // Do the color transform\n    yuvColor += offset;\n    rgbColor = convertMatrix * yuvColor;\n\n    gl_FragColor = vec4(rgbColor, 1.0);\n}", colorRange, colorSpace);
    }

    @Override // com.tencent.liteav.videobase.c.e, com.tencent.liteav.videobase.a.a
    public final void a(com.tencent.liteav.videobase.frame.e eVar) {
        super.a(eVar);
        this.f28222q = GLES20.glGetUniformLocation(this.f28162g, "convertMatrix");
        this.f28223r = GLES20.glGetUniformLocation(this.f28162g, "offset");
        Runnable runnableA = b.a(this);
        com.tencent.liteav.videobase.utils.a aVar = this.f28156a;
        synchronized (aVar.f28322a) {
            aVar.f28322a.add(runnableA);
        }
    }

    @Override // com.tencent.liteav.videobase.c.e
    public final int e() {
        return 6409;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(com.tencent.liteav.videobase.c.a r5) {
        /*
            int r0 = r5.f28162g
            android.opengl.GLES20.glUseProgram(r0)
            int r0 = r5.f28223r
            int[] r1 = com.tencent.liteav.videobase.c.a.AnonymousClass1.f28224a
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r2 = r5.f28227j
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L17
            float[] r1 = com.tencent.liteav.videobase.c.a.f28220o
            goto L19
        L17:
            float[] r1 = com.tencent.liteav.videobase.c.a.f28221p
        L19:
            r3 = 0
            android.opengl.GLES20.glUniform3fv(r0, r2, r1, r3)
            int r0 = r5.f28222q
            com.tencent.liteav.videobase.base.GLConstants$ColorSpace r1 = r5.f28226i
            if (r1 == 0) goto L27
            com.tencent.liteav.videobase.base.GLConstants$ColorSpace r4 = com.tencent.liteav.videobase.base.GLConstants.ColorSpace.UNKNOWN
            if (r1 != r4) goto L29
        L27:
            com.tencent.liteav.videobase.base.GLConstants$ColorSpace r1 = com.tencent.liteav.videobase.base.GLConstants.ColorSpace.BT601
        L29:
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r5 = r5.f28227j
            if (r5 == 0) goto L31
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r4 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.UNKNOWN
            if (r5 != r4) goto L33
        L31:
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r5 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.VIDEO_RANGE
        L33:
            com.tencent.liteav.videobase.base.GLConstants$ColorSpace r4 = com.tencent.liteav.videobase.base.GLConstants.ColorSpace.BT601
            if (r1 != r4) goto L42
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r1 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.VIDEO_RANGE
            if (r5 == r1) goto L54
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r1 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.FULL_RANGE
            if (r5 != r1) goto L54
            float[] r5 = com.tencent.liteav.videobase.c.a.f28217l
            goto L56
        L42:
            com.tencent.liteav.videobase.base.GLConstants$ColorSpace r4 = com.tencent.liteav.videobase.base.GLConstants.ColorSpace.BT709
            if (r1 != r4) goto L54
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r1 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.VIDEO_RANGE
            if (r5 != r1) goto L4d
            float[] r5 = com.tencent.liteav.videobase.c.a.f28218m
            goto L56
        L4d:
            com.tencent.liteav.videobase.base.GLConstants$ColorRange r1 = com.tencent.liteav.videobase.base.GLConstants.ColorRange.FULL_RANGE
            if (r5 != r1) goto L54
            float[] r5 = com.tencent.liteav.videobase.c.a.f28219n
            goto L56
        L54:
            float[] r5 = com.tencent.liteav.videobase.c.a.f28216k
        L56:
            android.opengl.GLES20.glUniformMatrix3fv(r0, r2, r3, r5, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videobase.c.a.a(com.tencent.liteav.videobase.c.a):void");
    }
}
