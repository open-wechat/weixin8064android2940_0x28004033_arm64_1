package com.tencent.liteav.videobase.frame;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.a;
import com.tencent.liteav.videobase.utils.ConsumerChainTimestamp;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.ProducerChainTimestamp;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes13.dex */
public final class e extends com.tencent.liteav.videobase.frame.a<d> {

    /* renamed from: a */
    private static final AtomicInteger f28294a = new AtomicInteger();

    public static class a extends d {

        /* renamed from: a */
        int f28295a;

        /* renamed from: b */
        final int f28296b;

        /* renamed from: c */
        final int f28297c;

        /* renamed from: d */
        private FrameMetaData f28298d;

        /* renamed from: e */
        private ProducerChainTimestamp f28299e;

        /* renamed from: f */
        private ConsumerChainTimestamp f28300f;

        public /* synthetic */ a(g gVar, int i16, int i17, byte b16) {
            this(gVar, i16, i17);
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final int a() {
            return this.f28295a;
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final int b() {
            return this.f28296b;
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final int c() {
            return this.f28297c;
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final FrameMetaData d() {
            return this.f28298d;
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final void e() {
            this.f28298d = null;
            this.f28299e = null;
            this.f28300f = null;
        }

        @Override // com.tencent.liteav.videobase.frame.i
        public final void release() {
            super.release();
        }

        private a(g<d> gVar, int i16, int i17) {
            super(gVar);
            this.f28295a = -1;
            this.f28296b = i16;
            this.f28297c = i17;
        }

        @Override // com.tencent.liteav.videobase.frame.d
        public final PixelFrame a(Object obj) {
            b bVar = new b(this, obj, (byte) 0);
            bVar.retain();
            return bVar;
        }
    }

    public static class b extends PixelFrame {

        /* renamed from: b */
        private static final g<b> f28301b = f.a();

        /* renamed from: a */
        private final d f28302a;

        public /* synthetic */ b(d dVar, Object obj, byte b16) {
            this(dVar, obj);
        }

        @Override // com.tencent.liteav.videobase.frame.PixelFrame
        public final void setTextureId(int i16) {
            throw new UnsupportedOperationException("Object is allocated by pool, can't change its Buffer");
        }

        private b(d dVar, Object obj) {
            super(f28301b);
            dVar.retain();
            this.mWidth = dVar.b();
            this.mHeight = dVar.c();
            this.f28302a = dVar;
            this.mTextureId = dVar.a();
            this.mGLContext = obj;
            this.mPixelBufferType = GLConstants.a.TEXTURE_2D;
            this.mPixelFormatType = GLConstants.PixelFormatType.RGBA;
            this.mMetaData = dVar.d();
        }
    }

    public static class c implements a.InterfaceC0013a {

        /* renamed from: a */
        final int f28303a;

        /* renamed from: b */
        final int f28304b;

        public c(int i16, int i17) {
            this.f28303a = i16;
            this.f28304b = i17;
        }

        public final boolean equals(Object obj) {
            if (obj.getClass() != c.class) {
                return false;
            }
            c cVar = (c) obj;
            return this.f28303a == cVar.f28303a && this.f28304b == cVar.f28304b;
        }

        public final int hashCode() {
            return (this.f28303a * 37213) + this.f28304b;
        }
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ void a(i iVar) {
        a aVar = (a) ((d) iVar);
        OpenGlUtils.deleteTexture(aVar.f28295a);
        aVar.f28295a = -1;
        f28294a.getAndDecrement();
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ a.InterfaceC0013a b(i iVar) {
        d dVar = (d) iVar;
        return new c(dVar.b(), dVar.c());
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final void b() {
        super.b();
    }

    public final d a(int i16, int i17) {
        d dVar = (d) super.a(new c(i16, i17));
        dVar.e();
        return dVar;
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final void a() {
        super.a();
    }

    @Override // com.tencent.liteav.videobase.frame.a
    public final /* synthetic */ i a(g gVar, a.InterfaceC0013a interfaceC0013a) {
        c cVar = (c) interfaceC0013a;
        a aVar = new a(gVar, cVar.f28303a, cVar.f28304b, (byte) 0);
        aVar.f28295a = OpenGlUtils.createTexture(aVar.f28296b, aVar.f28297c, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLFormat.GL_RGBA);
        f28294a.incrementAndGet();
        return aVar;
    }
}
