package ai3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import wq4.lj0;
import wq4.te0;
import xh3.f0;
import xh3.n;

/* loaded from: classes13.dex */
public final class i implements f {
    @Override // ai3.f
    public g a(xh3.g editorData, lj0 extraConfig) {
        AudioCacheInfo audioCacheInfo;
        o.g(editorData, "editorData");
        o.g(extraConfig, "extraConfig");
        te0 te0Var = new te0();
        byte[] bArr = editorData.field_baseItemData;
        if (bArr == null) {
            te0Var = null;
        } else {
            try {
                te0Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (te0Var == null) {
            return null;
        }
        n nVar = n.f423880a;
        ei3.f fVar = new ei3.f();
        int i16 = te0Var.f410702h;
        if (i16 == 0 || i16 == 1) {
            audioCacheInfo = null;
        } else {
            audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146497f = te0Var.f410706o;
            audioCacheInfo.f146496e = te0Var.f410705n;
            audioCacheInfo.f146501m = te0Var.f410707p;
            audioCacheInfo.f146502n = te0Var.f410708q;
            audioCacheInfo.f146500i = te0Var.f410704m;
            audioCacheInfo.f146511w = te0Var.B;
            audioCacheInfo.f146512x = te0Var.C;
        }
        fVar.f221630m = audioCacheInfo;
        fVar.f221629i = te0Var.f410702h;
        fVar.f221626f = te0Var.f410699e;
        fVar.f221627g = te0Var.f410700f;
        String videoPath = te0Var.f410698d;
        o.f(videoPath, "videoPath");
        fVar.f221624d = videoPath;
        String thumbPath = te0Var.f410703i;
        o.f(thumbPath, "thumbPath");
        fVar.f221625e = thumbPath;
        fVar.f221628h = te0Var.f410716y;
        fVar.f221632o.addAll(te0Var.D);
        fVar.f221632o.isEmpty();
        LinkedList baseItemData = te0Var.f410713v;
        o.f(baseItemData, "baseItemData");
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        ArrayList arrayListC = nVar.c(baseItemData, context);
        float[] fArrF = nVar.f(te0Var);
        float[] fArrG = nVar.g(te0Var);
        String outputVideoPath = extraConfig.f404102o;
        o.f(outputVideoPath, "outputVideoPath");
        String outputThumbPath = extraConfig.f404103p;
        o.f(outputThumbPath, "outputThumbPath");
        boolean z16 = extraConfig.f404104q;
        String field_blurBgPath = editorData.field_blurBgPath;
        o.f(field_blurBgPath, "field_blurBgPath");
        f0 f0Var = new f0(new yh3.a(fVar, arrayListC, fArrF, fArrG, outputVideoPath, outputThumbPath, 0, z16, false, 0, field_blurBgPath, 832, null));
        f0Var.k(editorData.field_targetWidth, editorData.field_targetHeight, editorData.field_videoBitrate, editorData.field_audioBitrate, editorData.field_audioSampleRate, editorData.field_audioChannelCount, editorData.field_frameRate, editorData.field_videoRotate, (768 & 256) != 0 ? 0 : 0, (768 & 512) != 0 ? 0 : 0);
        m2.j("MicroMsg.VideoMixerManager", "remux video config: " + f0Var.h(), null);
        return f0Var;
    }
}
