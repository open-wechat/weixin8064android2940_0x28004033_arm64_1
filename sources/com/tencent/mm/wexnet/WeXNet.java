package com.tencent.mm.wexnet;

import com.eclipsesource.mmv8.InSandboxByteBuffer;
import com.eclipsesource.mmv8.V8;
import com.tencent.mm.plugin.appbrand.jsruntime.f1;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import fk.y3;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/wexnet/WeXNet;", "", "()V", "Companion", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WeXNet {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/wexnet/WeXNet$Companion;", "", "", "cachePath", "Loh5/f0;", "activateCacheFiles", "com/tencent/mm/wexnet/w", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        public Companion(kotlin.jvm.internal.i iVar) {
        }

        /* JADX WARN: Removed duplicated region for block: B:220:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:222:0x01a1 A[Catch: all -> 0x0316, TRY_LEAVE, TryCatch #1 {, blocks: (B:154:0x0009, B:159:0x0013, B:161:0x0029, B:163:0x0037, B:165:0x0043, B:166:0x0056, B:176:0x0076, B:177:0x007d, B:179:0x0089, B:181:0x0095, B:182:0x00ac, B:187:0x00c2, B:188:0x00c9, B:191:0x0115, B:193:0x0122, B:195:0x013e, B:197:0x014a, B:198:0x0159, B:208:0x0179, B:209:0x017c, B:211:0x0182, B:212:0x0185, B:214:0x0194, B:222:0x01a1, B:225:0x01bb, B:227:0x01c2, B:229:0x01ca, B:231:0x01d0, B:233:0x01d4, B:235:0x01dc, B:239:0x01f6, B:241:0x0205, B:245:0x0210, B:253:0x0221, B:255:0x0237, B:258:0x0253, B:262:0x0275, B:265:0x0291, B:272:0x02c8, B:276:0x02ec, B:201:0x0166, B:203:0x0170, B:192:0x011c, B:185:0x00b8, B:169:0x0063, B:171:0x006d, B:189:0x010c, B:254:0x0230), top: B:291:0x0009, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:225:0x01bb A[Catch: all -> 0x0316, TRY_ENTER, TryCatch #1 {, blocks: (B:154:0x0009, B:159:0x0013, B:161:0x0029, B:163:0x0037, B:165:0x0043, B:166:0x0056, B:176:0x0076, B:177:0x007d, B:179:0x0089, B:181:0x0095, B:182:0x00ac, B:187:0x00c2, B:188:0x00c9, B:191:0x0115, B:193:0x0122, B:195:0x013e, B:197:0x014a, B:198:0x0159, B:208:0x0179, B:209:0x017c, B:211:0x0182, B:212:0x0185, B:214:0x0194, B:222:0x01a1, B:225:0x01bb, B:227:0x01c2, B:229:0x01ca, B:231:0x01d0, B:233:0x01d4, B:235:0x01dc, B:239:0x01f6, B:241:0x0205, B:245:0x0210, B:253:0x0221, B:255:0x0237, B:258:0x0253, B:262:0x0275, B:265:0x0291, B:272:0x02c8, B:276:0x02ec, B:201:0x0166, B:203:0x0170, B:192:0x011c, B:185:0x00b8, B:169:0x0063, B:171:0x006d, B:189:0x010c, B:254:0x0230), top: B:291:0x0009, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:248:0x0218  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void a() throws com.tencent.mm.wexnet.w {
            /*
                Method dump skipped, instructions count: 793
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wexnet.WeXNet.Companion.a():void");
        }

        public final void activateCacheFiles(String cachePath) {
            r6[] r6VarArrE;
            kotlin.jvm.internal.o.g(cachePath, "cachePath");
            r6 r6Var = new r6(z7.a(cachePath));
            if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
                return;
            }
            for (r6 r6Var2 : r6VarArrE) {
                if (r6Var2.w()) {
                    Companion companion = WeXNet.INSTANCE;
                    String strO = r6Var2.o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    companion.activateCacheFiles(strO);
                } else {
                    r6Var2.L(System.currentTimeMillis());
                }
            }
        }

        public final Result b(SessionKeeper sessionKeeper, HashMap inputTensors, HashMap outputSharedTensors, f1 dataHolderFactory) throws w {
            kotlin.jvm.internal.o.g(sessionKeeper, "sessionKeeper");
            kotlin.jvm.internal.o.g(inputTensors, "inputTensors");
            kotlin.jvm.internal.o.g(outputSharedTensors, "outputSharedTensors");
            kotlin.jvm.internal.o.g(dataHolderFactory, "dataHolderFactory");
            a();
            HashMap map = new HashMap();
            Result resultRun = WeXNet.run(sessionKeeper, inputTensors, map);
            for (Map.Entry entry : map.entrySet()) {
                ByteBuffer data = ((TensorCpuB) entry.getValue()).getData();
                int iCapacity = data.capacity();
                y3 y3Var = null;
                if (V8.isLoaded()) {
                    InSandboxByteBuffer inSandboxByteBufferAllocate = InSandboxByteBuffer.allocate(iCapacity);
                    if (inSandboxByteBufferAllocate.asByteBuffer() != null) {
                        y3Var = new y3(inSandboxByteBufferAllocate, null);
                    }
                }
                kotlin.jvm.internal.o.d(y3Var);
                ByteBuffer byteBufferAsByteBuffer = y3Var.f230178d.asByteBuffer();
                kotlin.jvm.internal.o.d(byteBufferAsByteBuffer);
                byteBufferAsByteBuffer.put(data);
                outputSharedTensors.put(entry.getKey(), new r(((TensorCpuB) entry.getValue()).getDateType(), ((TensorCpuB) entry.getValue()).getDataShape(), y3Var));
            }
            map.clear();
            return resultRun;
        }
    }

    public static final void activateCacheFiles(String str) {
        INSTANCE.activateCacheFiles(str);
    }

    public static final native SessionCreateResult createSession(String str, Options options);

    public static final native String getXNetRuntimeVer();

    public static final native Result releaseSession(long j16);

    public static final native Result run(SessionKeeper sessionKeeper, Map<String, TensorCpuB> map, Map<String, TensorCpuB> map2);

    public static final SessionCreateResult tryCreateSession(String modelFilePath, Options options) throws w {
        Companion companion = INSTANCE;
        companion.getClass();
        kotlin.jvm.internal.o.g(modelFilePath, "modelFilePath");
        kotlin.jvm.internal.o.g(options, "options");
        companion.a();
        return createSession(modelFilePath, options);
    }

    public static final String tryGetXNetRuntimeVer() throws w {
        INSTANCE.a();
        return getXNetRuntimeVer();
    }

    public static final void tryLoadLib() throws w {
        INSTANCE.a();
    }

    public static final Result tryReleaseSession(long j16) throws w {
        INSTANCE.a();
        return releaseSession(j16);
    }

    public static final Result tryRun(SessionKeeper sessionKeeper, HashMap<String, TensorCpuB> map, HashMap<String, r> map2, f1 f1Var) {
        return INSTANCE.b(sessionKeeper, map, map2, f1Var);
    }
}
