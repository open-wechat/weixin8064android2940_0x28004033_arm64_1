package q65;

import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Process;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.Size;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.tav.coremedia.CGRect;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tavkit.ciimage.CIContext;
import com.tencent.tavkit.ciimage.CIImage;
import com.tencent.tavkit.composition.TAVClip;
import com.tencent.tavkit.composition.model.TAVVideoCompositionTrack;
import com.tencent.tavkit.composition.model.TAVVideoConfiguration;
import com.tencent.tavkit.composition.resource.TAVEmptyResource;
import com.tencent.tavkit.composition.video.ImageCollection;
import com.tencent.tavkit.composition.video.RenderInfo;
import com.tencent.tavkit.composition.video.TAVVideoMixEffect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import l65.j;
import l65.n;
import l65.p;
import oh5.l;
import ph5.h0;

/* loaded from: classes13.dex */
public abstract class a implements TAVVideoMixEffect.Filter {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayMap f333500a = new ArrayMap();

    /* renamed from: b, reason: collision with root package name */
    public Size f333501b;

    /* renamed from: c, reason: collision with root package name */
    public TAVVideoConfiguration.TAVVideoConfigurationContentMode f333502c;

    public a() {
        EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
        o.f(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
        this.f333501b = new Size(0, 0);
        this.f333502c = TAVVideoConfiguration.TAVVideoConfigurationContentMode.aspectFill;
        r65.b.c("BaseMultiVideoCompositionEffect", "init: " + this, new Object[0]);
    }

    public final void a(TAVVideoConfiguration.TAVVideoConfigurationContentMode newMode) {
        o.g(newMode, "newMode");
        r65.b.c("BaseMultiVideoCompositionEffect", "setVideoConfigurationContentMode newMode:" + newMode, new Object[0]);
        this.f333502c = newMode;
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect.Filter
    public CIImage apply(TAVVideoMixEffect tAVVideoMixEffect, ImageCollection imageCollection, RenderInfo renderInfo) {
        CIContext ciContext;
        TextureInfo textureInfo;
        VLogDirector vLogDirector;
        if (renderInfo == null || (ciContext = renderInfo.getCiContext()) == null) {
            return null;
        }
        if (this.f333501b.getWidth() == 0 || this.f333501b.getHeight() == 0) {
            b(renderInfo.getRenderWidth(), renderInfo.getRenderHeight());
            r65.b.b("BaseMultiVideoCompositionEffect", "assetsSize error %s, update as renderSize", this.f333501b);
        }
        o.f(ciContext.getRenderContext().eglContext(), "eglContext(...)");
        long j16 = 1000;
        long timeUs = renderInfo.getTime().getTimeUs() / j16;
        if (imageCollection == null) {
            return null;
        }
        LinkedList<l> linkedList = new LinkedList();
        Iterator<ImageCollection.TrackImagePair> it = imageCollection.getVideoChannelImages().iterator();
        while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            ImageCollection.TrackImagePair next = it.next();
            TAVVideoCompositionTrack track = next.getTrack();
            o.e(track, "null cannot be cast to non-null type com.tencent.tavkit.composition.TAVClip");
            TAVClip tAVClip = (TAVClip) track;
            if (!(tAVClip.getResource() instanceof TAVEmptyResource)) {
                long timeUs2 = tAVClip.getStartTime().getTimeUs() / j16;
                long timeUs3 = (tAVClip.getDuration().getTimeUs() / j16) + timeUs2 + 1;
                if (timeUs2 <= timeUs && timeUs < timeUs3) {
                    z16 = true;
                }
                if (z16) {
                    Object extraTrackInfo = tAVClip.getExtraTrackInfo("key_extra_track");
                    j jVar = extraTrackInfo instanceof j ? (j) extraTrackInfo : null;
                    if (jVar != null) {
                        linkedList.add(new l(jVar, next.getImage()));
                    }
                }
            }
        }
        LinkedList<n> linkedList2 = new LinkedList();
        for (l lVar : linkedList) {
            CIImage cIImage = (CIImage) lVar.f319908e;
            int i16 = (int) cIImage.getSize().width;
            int i17 = (int) cIImage.getSize().height;
            if (i16 > 0 && i17 > 0) {
                Integer numValueOf = Integer.valueOf(i16);
                Integer numValueOf2 = Integer.valueOf(i17);
                LinkedList linkedList3 = (LinkedList) this.f333500a.get(new l(numValueOf, numValueOf2));
                TextureInfo textureInfoNewTextureInfo = !(linkedList3 == null || linkedList3.isEmpty()) ? (TextureInfo) linkedList3.removeFirst() : CIContext.newTextureInfo(numValueOf.intValue(), numValueOf2.intValue());
                CIImage cIImage2 = (CIImage) lVar.f319908e;
                cIImage2.applyFlip(false, true);
                ciContext.convertImageToTexture(cIImage2, textureInfoNewTextureInfo);
                cIImage2.reset();
                j jVar2 = (j) lVar.f319907d;
                o.d(textureInfoNewTextureInfo);
                linkedList2.add(new n(jVar2, textureInfoNewTextureInfo));
            }
        }
        h hVar = (h) this;
        r65.b.a(hVar.f333513d, "[hash:%d][thread:%d]renderTracks ", Integer.valueOf(hVar.hashCode()), Integer.valueOf(Process.myTid()));
        if (hVar.f333520k == 0 || hVar.f333521l == 0) {
            hVar.f333520k = ciContext.getRenderContext().width();
            hVar.f333521l = ciContext.getRenderContext().height();
            r65.b.c(hVar.f333513d, "renderTracks renderSize " + hVar.f333520k + ", " + hVar.f333521l + ", assetSize: " + hVar.f333501b + ", crop: " + hVar.f333519j, new Object[0]);
        }
        if (hVar.f333514e == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            VLogDirector vLogDirector2 = new VLogDirector();
            hVar.f333514e = vLogDirector2;
            vLogDirector2.c();
            VLogDirector vLogDirector3 = hVar.f333514e;
            if (vLogDirector3 != null) {
                vLogDirector3.g(0, 0, hVar.f333501b.getWidth(), hVar.f333501b.getHeight());
            }
            if (!hVar.f333519j.isEmpty() && (vLogDirector = hVar.f333514e) != null) {
                Rect rect = hVar.f333519j;
                vLogDirector.f(rect.left, rect.top, rect.right, rect.bottom);
            }
            VLogDirector vLogDirector4 = hVar.f333514e;
            if (vLogDirector4 != null) {
                int i18 = hVar.f333520k;
                int i19 = hVar.f333521l;
                vLogDirector4.f201421c = i18;
                vLogDirector4.f201422d = i19;
            }
            r65.b.c(hVar.f333513d, "init vLogDirector:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), new Object[0]);
        }
        if (hVar.f333517h) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            VLogDirector vLogDirector5 = hVar.f333514e;
            if (vLogDirector5 != null) {
                vLogDirector5.e(hVar.f333515f);
            }
            hVar.f333517h = false;
            r65.b.c(hVar.f333513d, "setVLogEffectMgr:" + (SystemClock.elapsedRealtime() - jElapsedRealtime2), new Object[0]);
        }
        if (hVar.f333522m == null) {
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            TextureInfo textureInfoNewTextureInfo2 = CIContext.newTextureInfo(hVar.f333520k, hVar.f333521l);
            GLES20.glBindTexture(3553, textureInfoNewTextureInfo2.textureID);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, textureInfoNewTextureInfo2.width, textureInfoNewTextureInfo2.height, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glBindTexture(3553, 0);
            hVar.f333522m = textureInfoNewTextureInfo2;
            String str = hVar.f333513d;
            StringBuilder sb6 = new StringBuilder("checkCreateOutputTexture texture.id:");
            TextureInfo textureInfo2 = hVar.f333522m;
            sb6.append(textureInfo2 != null ? Integer.valueOf(textureInfo2.textureID) : null);
            sb6.append(", cost:");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime3);
            r65.b.c(str, sb6.toString(), new Object[0]);
            hVar.f333518i = false;
        } else if (hVar.f333518i) {
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            TextureInfo textureInfoNewTextureInfo3 = CIContext.newTextureInfo(hVar.f333520k, hVar.f333521l);
            GLES20.glBindTexture(3553, textureInfoNewTextureInfo3.textureID);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, textureInfoNewTextureInfo3.width, textureInfoNewTextureInfo3.height, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glBindTexture(3553, 0);
            hVar.f333522m = textureInfoNewTextureInfo3;
            String str2 = hVar.f333513d;
            StringBuilder sb7 = new StringBuilder("ReCreateOutputTexture texture.id:");
            TextureInfo textureInfo3 = hVar.f333522m;
            sb7.append(textureInfo3 != null ? Integer.valueOf(textureInfo3.textureID) : null);
            sb7.append(", cost:");
            sb7.append(SystemClock.elapsedRealtime() - jElapsedRealtime4);
            r65.b.c(str2, sb7.toString(), new Object[0]);
            hVar.f333518i = false;
        }
        LinkedList linkedList4 = new LinkedList();
        for (n nVar : linkedList2) {
            TextureInfo textureInfo4 = nVar.f296215b;
            qa5.f fVar = new qa5.f(textureInfo4.textureID, textureInfo4.width, textureInfo4.height, false, nVar.f296214a.f296198m);
            if (!nVar.f296214a.f296200o.isEmpty()) {
                fVar.f334107g.set(nVar.f296214a.f296200o);
            }
            j jVar3 = nVar.f296214a;
            if (jVar3.f296201p) {
                if (jVar3.f296199n.isEmpty()) {
                    Rect rect2 = fVar.f334108h;
                    j jVar4 = nVar.f296214a;
                    rect2.set(0, 0, jVar4.f296196k, jVar4.f296197l);
                    p.a(fVar.f334108h, new Rect(0, 0, hVar.f333501b.getWidth(), hVar.f333501b.getHeight()));
                } else {
                    fVar.f334108h.set(nVar.f296214a.f296199n);
                }
            }
            linkedList4.add(fVar);
        }
        e eVar = hVar.f333523n;
        eVar.getClass();
        eVar.f333511e = SystemClock.elapsedRealtime();
        if (linkedList4.size() > 0 && (textureInfo = hVar.f333522m) != null) {
            if (!(textureInfo.textureID > 0)) {
                textureInfo = null;
            }
            if (textureInfo != null) {
                if (hVar.f333526q == null) {
                    hVar.f333526q = new c();
                }
                c cVar = hVar.f333526q;
                if (cVar != null) {
                    synchronized (cVar) {
                        int i26 = 0;
                        while (true) {
                            int[] iArr = cVar.f333504a;
                            if (i26 >= iArr.length) {
                                break;
                            }
                            GLES20.glGetIntegerv(iArr[i26], cVar.f333505b, i26);
                            i26++;
                        }
                    }
                }
                f fVar2 = hVar.f333516g;
                if (fVar2 != null) {
                    fVar2.a(timeUs);
                }
                VLogDirector vLogDirector6 = hVar.f333514e;
                if (vLogDirector6 != null) {
                    vLogDirector6.d(linkedList4, textureInfo.textureID, timeUs);
                }
                c cVar2 = hVar.f333526q;
                if (cVar2 != null) {
                    synchronized (cVar2) {
                        Logger.v("GLBlendStateCache", "restore: params = " + Arrays.toString(cVar2.f333505b));
                        GLES20.glEnable(3042);
                        GLES20.glBlendEquation(cVar2.f333505b[0]);
                        int[] iArr2 = cVar2.f333505b;
                        GLES20.glBlendEquationSeparate(iArr2[1], iArr2[2]);
                        int[] iArr3 = cVar2.f333505b;
                        GLES20.glBlendFuncSeparate(iArr3[3], iArr3[4], iArr3[5], iArr3[6]);
                    }
                }
            }
        }
        if (hVar.f333524o) {
            GLES20.glFinish();
        }
        e eVar2 = hVar.f333523n;
        long j17 = eVar2.f333511e;
        if (j17 > 0) {
            eVar2.f333508b += SystemClock.elapsedRealtime() - j17;
            eVar2.f333509c++;
        }
        eVar2.f333511e = 0L;
        TextureInfo textureInfo5 = hVar.f333522m;
        for (n nVar2 : linkedList2) {
            l lVar2 = new l(Integer.valueOf(nVar2.f296215b.width), Integer.valueOf(nVar2.f296215b.height));
            ArrayMap arrayMap = this.f333500a;
            Object linkedList5 = arrayMap.get(lVar2);
            if (linkedList5 == null) {
                linkedList5 = new LinkedList();
                arrayMap.put(lVar2, linkedList5);
            }
            ((LinkedList) linkedList5).add(nVar2.f296215b);
        }
        CIImage cIImage3 = new CIImage(textureInfo5);
        cIImage3.applyFlip(false, true);
        cIImage3.applyFillInFrame(new CGRect(0.0f, 0.0f, renderInfo.getRenderWidth(), renderInfo.getRenderHeight()), this.f333502c);
        return cIImage3;
    }

    public abstract void b(int i16, int i17);

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect.Filter
    public void release() {
        r65.b.c("BaseMultiVideoCompositionEffect", "release: " + this, new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayMap arrayMap = this.f333500a;
        Iterator it = arrayMap.entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            o.f(value, "<get-value>(...)");
            h0.u(arrayList, (LinkedList) value);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((TextureInfo) it5.next()).release();
        }
        arrayMap.clear();
    }
}
