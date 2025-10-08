package ab3;

import bv4.n0;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONObject;
import st2.n;

/* loaded from: classes10.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d */
    public int f2149d;

    /* renamed from: e */
    public final /* synthetic */ GalleryItem$VideoMediaItem f2150e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f2151f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GalleryItem$VideoMediaItem galleryItem$VideoMediaItem, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f2150e = galleryItem$VideoMediaItem;
        this.f2151f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f2150e, this.f2151f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f2149d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.Mv.MvPreviewDataSource", "load width and height", null);
            GalleryItem$VideoMediaItem galleryItem$VideoMediaItem = this.f2150e;
            String strN = galleryItem$VideoMediaItem.n();
            if (strN == null) {
                strN = "";
            }
            String simpleMp4InfoVFS = ((ISightJNIService) n0.c(ISightJNIService.class)).getSimpleMp4InfoVFS(strN);
            o.f(simpleMp4InfoVFS, "getSimpleMp4InfoVFS(...)");
            m2.j("MicroMsg.Mv.MvPreviewDataSource", "get simple mp4 info %s", simpleMp4InfoVFS);
            JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
            galleryItem$VideoMediaItem.f130059w = jSONObject.getInt("videoDuration");
            galleryItem$VideoMediaItem.f130060x = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            galleryItem$VideoMediaItem.f130061y = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
            galleryItem$VideoMediaItem.f130062z = jSONObject.getInt("videoBitrate");
            galleryItem$VideoMediaItem.B = jSONObject.getInt("videoFPS");
            galleryItem$VideoMediaItem.C = ((ISightJNIService) n0.c(ISightJNIService.class)).getMp4RotateVFS(strN);
            galleryItem$VideoMediaItem.A = 0;
            galleryItem$VideoMediaItem.f130057u = n.a(jSONObject.getString("videoType"));
            galleryItem$VideoMediaItem.f130058v = n.a(jSONObject.getString("audioType"));
            o0 o0Var = p1.f293214a;
            f3 f3Var = b0.f293133a;
            d dVar = new d(this.f2151f, null);
            this.f2149d = 1;
            if (kotlinx.coroutines.l.g(f3Var, dVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
