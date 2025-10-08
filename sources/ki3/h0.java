package ki3;

import android.graphics.Bitmap;
import android.os.Parcelable;
import android.os.SystemClock;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f290068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f290069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f290070f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f290071g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f290072h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f290073i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f290074m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(Bitmap bitmap, p0 p0Var, long j16, ArrayList arrayList, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f290069e = bitmap;
        this.f290070f = p0Var;
        this.f290071g = j16;
        this.f290072h = arrayList;
        this.f290073i = z16;
        this.f290074m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f290069e, this.f290070f, this.f290071g, this.f290072h, this.f290073i, this.f290074m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f290068d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            yi3.h hVar = yi3.h.f437076a;
            Bitmap bitmap = this.f290069e;
            hVar.n("KEY_CROP_MEDIA_WIDTH_INT", new Integer(bitmap.getWidth()));
            hVar.n("KEY_CROP_MEDIA_HEIGHT_INT", new Integer(bitmap.getHeight()));
            hVar.h();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", "photo width: " + bitmap.getWidth() + "  height:" + bitmap.getHeight(), null);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            p0 p0Var = this.f290070f;
            RecordConfigProvider recordConfigProvider = p0Var.f290181i;
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, compressFormat, recordConfigProvider != null ? recordConfigProvider.E : null, true);
            StringBuilder sb6 = new StringBuilder("saveBitmapToImage  cost:");
            sb6.append(SystemClock.elapsedRealtime() - this.f290071g);
            sb6.append("  path:");
            RecordConfigProvider recordConfigProvider2 = p0Var.f290181i;
            sb6.append(recordConfigProvider2 != null ? recordConfigProvider2.E : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditPhotoPluginLayout", sb6.toString(), null);
            boolean z16 = false;
            p0Var.f290186q = false;
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            for (IEmojiInfo iEmojiInfo : this.f290072h) {
                if (iEmojiInfo != null && iEmojiInfo.m0() != null) {
                    arrayList.add(iEmojiInfo.m0());
                }
            }
            gi3.e.f247261c.f247263b.putParcelableArrayList("key_edit_safe_strategy_emotion_info_list", arrayList);
            RecordConfigProvider recordConfigProvider3 = p0Var.f290181i;
            String str = recordConfigProvider3 != null ? recordConfigProvider3.E : null;
            if (str == null) {
                str = "";
            }
            vj.e0.b(str, arrayList);
            kk3.c0 c0Var = kk3.c0.f290904a;
            RecordConfigProvider recordConfigProvider4 = p0Var.f290181i;
            fn0.b bVar = p0Var.f290182m;
            if (bVar != null && bVar.f231925c) {
                z16 = true;
            }
            boolean z17 = this.f290073i;
            c0Var.t(recordConfigProvider4, z16, z17);
            SystemClock.elapsedRealtime();
            arrayList.size();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            g0 g0Var = new g0(p0Var, z17, this.f290074m, null);
            this.f290068d = 1;
            if (kotlinx.coroutines.l.g(f3Var, g0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
