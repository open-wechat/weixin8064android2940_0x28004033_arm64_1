package nr2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.datatransport.resourceloader.AbsTPAssetResourceLoader;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class o extends AbsTPAssetResourceLoader {

    /* renamed from: d, reason: collision with root package name */
    public final String f313476d;

    /* renamed from: e, reason: collision with root package name */
    public long f313477e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f313478f;

    public o(v vVar, String mediaId, String path) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(path, "path");
        this.f313478f = vVar;
        this.f313476d = mediaId;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getContentType(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        return MimeTypes.VIDEO_MP4;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public String getDataFilePath(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        y yVarA = y.f313530d.a();
        String str2 = yVarA.f313533b.a(this.f313476d).f313443e;
        kotlin.jvm.internal.o.d(str2);
        v vVar = this.f313478f;
        String str3 = vVar.f313509a;
        Objects.toString(vVar.f313511c);
        return str2;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public long getDataTotalSize(int i16, String fileName, String str) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        y yVarA = y.f313530d.a();
        Long lValueOf = Long.valueOf(yVarA.f313533b.a(this.f313476d).f313441c);
        kotlin.jvm.internal.o.d(lValueOf);
        return lValueOf.longValue();
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onReadData(int i16, String fileName, String str, long j16, long j17) throws NoSuchAlgorithmException {
        boolean z16;
        kotlin.jvm.internal.o.g(fileName, "fileName");
        v vVar = this.f313478f;
        String str2 = vVar.f313509a;
        Objects.toString(vVar.f313511c);
        int i17 = this.f313478f.f313518j;
        if (j17 <= 0) {
            return 0;
        }
        w wVar = y.f313530d;
        f fVarA = wVar.a().f313533b.a(this.f313476d);
        long j18 = this.f313477e;
        long j19 = fVarA.f313439a;
        if (j18 != j19) {
            this.f313477e = j19;
            ((rd5.t0) rd5.t0.f344539d).B(new n(this.f313478f));
        }
        if (fVarA.f313442d) {
            String str3 = this.f313478f.f313509a;
        } else {
            if (this.f313478f.f313518j != 6) {
                boolean zTaskExist = CdnLogic.taskExist(this.f313476d);
                if (zTaskExist && CdnLogic.isVideoDataAvailable(this.f313476d, j16, j17)) {
                    String str4 = this.f313478f.f313509a;
                } else {
                    z16 = zTaskExist;
                }
            } else {
                z16 = false;
            }
            v vVar2 = this.f313478f;
            int i18 = vVar2.f313518j;
            if (i18 != 3 && i18 != 5) {
                return 0;
            }
            if (i18 != 3) {
                if (i18 != 5 || (vVar2.f313520l == j16 && vVar2.f313521m == j17)) {
                    return 0;
                }
                h hVar = wVar.a().f313534c;
                String mediaId = this.f313476d;
                hVar.getClass();
                kotlin.jvm.internal.o.g(mediaId, "mediaId");
                if (CdnLogic.requestVideoData(mediaId, j16, j17, 0) != 0) {
                    String str5 = this.f313478f.f313509a;
                    wVar.a().f313533b.c(false, this.f313478f.f313512d, this.f313476d, Long.valueOf(j16 + j17));
                    this.f313478f.f313521m = 0L;
                } else {
                    v vVar3 = this.f313478f;
                    vVar3.f313520l = j16;
                    vVar3.f313521m = j17;
                }
                return 0;
            }
            Long lValueOf = Long.valueOf(fVarA.f313440b);
            kotlin.jvm.internal.o.d(lValueOf);
            long j26 = j16 + j17;
            if (lValueOf.longValue() < j26) {
                if (z16 && fVarA.f313445g) {
                    v vVar4 = this.f313478f;
                    if (vVar4.f313520l == j16 && vVar4.f313521m == j17) {
                        return 0;
                    }
                    h hVar2 = wVar.a().f313534c;
                    String mediaId2 = this.f313476d;
                    hVar2.getClass();
                    kotlin.jvm.internal.o.g(mediaId2, "mediaId");
                    boolean z17 = z16;
                    int iRequestVideoData = CdnLogic.requestVideoData(mediaId2, j16, j17, 0);
                    if (iRequestVideoData != 0) {
                        m2.e(this.f313478f.f313509a, "[key] request video data error " + this.f313476d + ", ret:" + iRequestVideoData + " state:" + this.f313478f.f313518j + " exists:" + z17 + ", offset:" + j16 + ", length:" + j17 + ", cache:" + Long.valueOf(fVarA.f313439a), null);
                        wVar.a().f313533b.c(false, this.f313478f.f313512d, this.f313476d, Long.valueOf(j26));
                        this.f313478f.f313521m = 0L;
                    } else {
                        v vVar5 = this.f313478f;
                        vVar5.f313520l = j16;
                        vVar5.f313521m = j17;
                    }
                } else if (!fVarA.f313444f) {
                    wVar.a().f313533b.c(false, this.f313478f.f313512d, this.f313476d, Long.valueOf(j26));
                }
                String str6 = this.f313478f.f313509a;
                return 0;
            }
            String str7 = this.f313478f.f313509a;
        }
        return (int) j17;
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStartReadData(int i16, String fileName, String str, long j16, long j17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        v vVar = this.f313478f;
        String str2 = vVar.f313509a;
        Objects.toString(vVar.f313511c);
        return this.f313476d.hashCode();
    }

    @Override // com.tencent.thumbplayer.datatransport.resourceloader.ITPAssetResourceLoader
    public int onStopReadData(int i16, String fileName, String str, int i17) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        v vVar = this.f313478f;
        String str2 = vVar.f313509a;
        Objects.toString(vVar.f313511c);
        return 0;
    }
}
