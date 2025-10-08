package com.tencent.mm.mmpostprocessing;

import ai5.a;
import android.content.Context;
import android.view.Surface;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.d0;
import wk5.i0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0007\u00a2\u0006\u0004\b$\u0010%J#\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\nJ\"\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\u0011J\u000e\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0011J&\u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011R\u0016\u0010\"\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\"\u0010#\u00a8\u0006("}, d2 = {"Lcom/tencent/mm/mmpostprocessing/MMPostProcessing;", "", "", "Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$ShaderDesc;", "shaderDescs", "", "enableDebug", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "([Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$ShaderDesc;Z)Z", "isInitialized", "Loh5/f0;", "release", "", "strategy", "", "modelPath", "modelCachePath", "", "createStrategyPostProcessor", "strategyPostProcessor", "releaseStrategyPostProcessor", "createInputTexture", "inputTexture", "releaseInputTexture", "getInputTextureId", "Landroid/view/Surface;", "surface", "createSwapChain", "swapChain", "releaseSwapChain", "createPipelineState", "pipelineState", "releasePipelineState", "onFrameAvailable", "nativeHandle", "J", "<init>", "()V", "Companion", "ShaderDesc", "MMPostProcessing_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class MMPostProcessing {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MMPostProcessing";
    private byte _hellAccFlag_;
    private long nativeHandle;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b'\u0010(J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0087 J-\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0087 J\u0019\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0087 J\u0011\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0019\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0087 J\u0019\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0087 J\u0019\u0010\u001a\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0087 J\u0019\u0010\u001c\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0087 J\u0011\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0087 J\u0019\u0010\u001f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0087 J1\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0087 J\u001f\u0010$\u001a\u00020\b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010#\u001a\u00020 H\u0087 R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b%\u0010&\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$Companion;", "", "Landroid/content/Context;", "context", "", "Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$ShaderDesc;", "loadShaderDescs", "(Landroid/content/Context;)[Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$ShaderDesc;", "", "nativeHandle", "Loh5/f0;", "release", "", "strategy", "", "modelPath", "modelCachePath", "createStrategyPostProcessor", "strategyPostProcessor", "releaseStrategyPostProcessor", "createInputTexture", "inputTexture", "releaseInputTexture", "getInputTextureId", "Landroid/view/Surface;", "surface", "createSwapChain", "swapChain", "releaseSwapChain", "createPipelineState", "pipelineState", "releasePipelineState", "", "onFrameAvailable", "shaderDescs", "enableDebug", "create", "TAG", "Ljava/lang/String;", "<init>", "()V", "MMPostProcessing_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final long create(ShaderDesc[] shaderDescArr, boolean z16) {
            return MMPostProcessing.create(shaderDescArr, z16);
        }

        public final long createInputTexture(long nativeHandle) {
            return MMPostProcessing.createInputTexture(nativeHandle);
        }

        public final long createPipelineState(long nativeHandle) {
            return MMPostProcessing.createPipelineState(nativeHandle);
        }

        public final long createStrategyPostProcessor(long nativeHandle, int strategy, String modelPath, String modelCachePath) {
            return MMPostProcessing.createStrategyPostProcessor(nativeHandle, strategy, modelPath, modelCachePath);
        }

        public final long createSwapChain(long nativeHandle, Surface surface) {
            return MMPostProcessing.createSwapChain(nativeHandle, surface);
        }

        public final int getInputTextureId(long nativeHandle, long inputTexture) {
            return MMPostProcessing.getInputTextureId(nativeHandle, inputTexture);
        }

        public final ShaderDesc[] loadShaderDescs(Context context) throws IOException {
            o.g(context, "context");
            String[] list = context.getAssets().list("MMPostProcessing/shaders");
            if (list == null) {
                return new ShaderDesc[0];
            }
            ArrayList<String> arrayList = new ArrayList();
            for (String str : list) {
                o.d(str);
                if (i0.l(str, ".svc", false)) {
                    arrayList.add(str);
                }
            }
            ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
            for (String str2 : arrayList) {
                InputStream inputStreamOpen = context.getAssets().open("MMPostProcessing/shaders/" + str2);
                o.f(inputStreamOpen, "open(...)");
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(inputStreamOpen.available());
                byteBufferAllocateDirect.put(a.c(inputStreamOpen));
                inputStreamOpen.close();
                o.d(str2);
                arrayList2.add(new ShaderDesc(str2, byteBufferAllocateDirect));
            }
            return (ShaderDesc[]) arrayList2.toArray(new ShaderDesc[0]);
        }

        public final boolean onFrameAvailable(long nativeHandle, long pipelineState, long inputTexture, long swapChain, long strategyPostProcessor) {
            return MMPostProcessing.onFrameAvailable(nativeHandle, pipelineState, inputTexture, swapChain, strategyPostProcessor);
        }

        public final void release(long j16) {
            MMPostProcessing.release(j16);
        }

        public final void releaseInputTexture(long j16, long j17) {
            MMPostProcessing.releaseInputTexture(j16, j17);
        }

        public final void releasePipelineState(long j16, long j17) {
            MMPostProcessing.releasePipelineState(j16, j17);
        }

        public final void releaseStrategyPostProcessor(long j16, long j17) {
            MMPostProcessing.releaseStrategyPostProcessor(j16, j17);
        }

        public final void releaseSwapChain(long j16, long j17) {
            MMPostProcessing.releaseSwapChain(j16, j17);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/mmpostprocessing/MMPostProcessing$ShaderDesc;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "shader", "Ljava/nio/ByteBuffer;", "(Ljava/lang/String;Ljava/nio/ByteBuffer;)V", "getName", "()Ljava/lang/String;", "getShader", "()Ljava/nio/ByteBuffer;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MMPostProcessing_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final /* data */ class ShaderDesc {
        private final String name;
        private final ByteBuffer shader;

        public ShaderDesc(String name, ByteBuffer shader) {
            o.g(name, "name");
            o.g(shader, "shader");
            this.name = name;
            this.shader = shader;
        }

        public static /* synthetic */ ShaderDesc copy$default(ShaderDesc shaderDesc, String str, ByteBuffer byteBuffer, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                str = shaderDesc.name;
            }
            if ((i16 & 2) != 0) {
                byteBuffer = shaderDesc.shader;
            }
            return shaderDesc.copy(str, byteBuffer);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final ByteBuffer getShader() {
            return this.shader;
        }

        public final ShaderDesc copy(String name, ByteBuffer shader) {
            o.g(name, "name");
            o.g(shader, "shader");
            return new ShaderDesc(name, shader);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShaderDesc)) {
                return false;
            }
            ShaderDesc shaderDesc = (ShaderDesc) other;
            return o.b(this.name, shaderDesc.name) && o.b(this.shader, shaderDesc.shader);
        }

        public final String getName() {
            return this.name;
        }

        public final ByteBuffer getShader() {
            return this.shader;
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.shader.hashCode();
        }

        public String toString() {
            return "ShaderDesc(name=" + this.name + ", shader=" + this.shader + ")";
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("MMPostProcessingJNI");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/mmpostprocessing/MMPostProcessing", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/mmpostprocessing/MMPostProcessing", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static final native long create(ShaderDesc[] shaderDescArr, boolean z16);

    public static final native long createInputTexture(long j16);

    public static final native long createPipelineState(long j16);

    public static final native long createStrategyPostProcessor(long j16, int i16, String str, String str2);

    public static final native long createSwapChain(long j16, Surface surface);

    public static final native int getInputTextureId(long j16, long j17);

    public static final native boolean onFrameAvailable(long j16, long j17, long j18, long j19, long j26);

    public static final native void release(long j16);

    public static final native void releaseInputTexture(long j16, long j17);

    public static final native void releasePipelineState(long j16, long j17);

    public static final native void releaseStrategyPostProcessor(long j16, long j17);

    public static final native void releaseSwapChain(long j16, long j17);

    public final long createInputTexture() {
        return INSTANCE.createInputTexture(this.nativeHandle);
    }

    public final long createPipelineState() {
        return INSTANCE.createPipelineState(this.nativeHandle);
    }

    public final long createStrategyPostProcessor(int strategy, String modelPath, String modelCachePath) {
        return INSTANCE.createStrategyPostProcessor(this.nativeHandle, strategy, modelPath, modelCachePath);
    }

    public final long createSwapChain(Surface surface) {
        o.g(surface, "surface");
        return INSTANCE.createSwapChain(this.nativeHandle, surface);
    }

    public final int getInputTextureId(long inputTexture) {
        return INSTANCE.getInputTextureId(this.nativeHandle, inputTexture);
    }

    public final boolean init(ShaderDesc[] shaderDescs, boolean enableDebug) {
        o.g(shaderDescs, "shaderDescs");
        long jCreate = INSTANCE.create(shaderDescs, enableDebug);
        this.nativeHandle = jCreate;
        return jCreate != 0;
    }

    public final boolean isInitialized() {
        return this.nativeHandle != 0;
    }

    public final boolean onFrameAvailable(long pipelineState, long inputTexture, long swapChain, long strategyPostProcessor) {
        return INSTANCE.onFrameAvailable(this.nativeHandle, pipelineState, inputTexture, swapChain, strategyPostProcessor);
    }

    public final void release() {
        long j16 = this.nativeHandle;
        if (j16 != 0) {
            INSTANCE.release(j16);
            this.nativeHandle = 0L;
        }
    }

    public final void releaseInputTexture(long j16) {
        INSTANCE.releaseInputTexture(this.nativeHandle, j16);
    }

    public final void releasePipelineState(long j16) {
        INSTANCE.releasePipelineState(this.nativeHandle, j16);
    }

    public final void releaseStrategyPostProcessor(long j16) {
        INSTANCE.releaseStrategyPostProcessor(this.nativeHandle, j16);
    }

    public final void releaseSwapChain(long j16) {
        INSTANCE.releaseSwapChain(this.nativeHandle, j16);
    }
}
