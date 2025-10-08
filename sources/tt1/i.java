package tt1;

import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;
import wk5.i0;

/* loaded from: classes7.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public final /* synthetic */ n f366945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f366945d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f366945d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        String string;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f366945d;
        nVar.getClass();
        String str2 = "mime";
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        fo.c cVar = new fo.c();
        try {
            try {
                cVar.k(nVar.f366964a);
                int iD = cVar.d();
                int i17 = 0;
                MediaFormat mediaFormat = null;
                MediaFormat mediaFormat2 = null;
                while (true) {
                    if (i17 >= iD) {
                        i16 = 0;
                        break;
                    }
                    MediaFormat mediaFormatE = cVar.e(i17);
                    o.f(mediaFormatE, "getTrackFormat(...)");
                    if (mediaFormatE.containsKey(str2) && (string = mediaFormatE.getString(str2)) != null) {
                        str = str2;
                        i16 = 0;
                        if (i0.w(string, "video/", false)) {
                            if (mediaFormat == null) {
                                mediaFormat = mediaFormatE;
                            }
                        } else if (i0.w(string, "audio/", false) && mediaFormat2 == null) {
                            mediaFormat2 = mediaFormatE;
                        }
                        if (mediaFormat2 != null && mediaFormat != null) {
                            break;
                        }
                    } else {
                        str = str2;
                    }
                    i17++;
                    str2 = str;
                }
                if (mediaFormat != null) {
                    if (mediaFormat.containsKey("durationUs")) {
                        int i18 = (int) (mediaFormat.getLong("durationUs") / 1000);
                        nVar.f366966c = i18;
                        if (i18 < 500) {
                            throw new IllegalStateException("Invalid video duration, duration: " + nVar.f366966c);
                        }
                    }
                    int integer = mediaFormat.containsKey("width") ? mediaFormat.getInteger("width") : i16;
                    int integer2 = mediaFormat.containsKey("height") ? mediaFormat.getInteger("height") : i16;
                    if (mediaFormat.containsKey("frame-rate")) {
                        mediaFormat.getInteger("frame-rate");
                    }
                    if (integer == 0 || integer2 == 0) {
                        throw new IllegalArgumentException("Invalid video resolution: " + integer + " x " + integer2);
                    }
                    ((g3) nVar.f366967d).i(new Size(integer, integer2));
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.EmoticonCustomCreatePreprocessLogic", "failed to parse video metadata. " + e16, null);
            }
            cVar.g();
            m2.j("MicroMsg.EmoticonCustomCreatePreprocessLogic", "loadItemFromExtractor used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return f0.f319900a;
        } catch (Throwable th6) {
            cVar.g();
            throw th6;
        }
    }
}
