package xs0;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.recordvideo.util.MultiMediaVideoChecker;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f427470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f427470d = arrayList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s2(this.f427470d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException, IOException {
        s2 s2Var = (s2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        JSONArray jSONArray = new JSONArray();
        for (GalleryItem$MediaItem galleryItem$MediaItem : this.f427470d) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("md5", rj.k.e(galleryItem$MediaItem.f130043d));
            jSONObject.put(oa.b.SOURCE, 2);
            boolean z16 = galleryItem$MediaItem instanceof GalleryItem$VideoMediaItem;
            jSONObject.put("dur", z16 ? ((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130059w : 0);
            if (z16) {
                MultiMediaVideoChecker multiMediaVideoChecker = MultiMediaVideoChecker.f147146a;
                String str = ((GalleryItem$VideoMediaItem) galleryItem$MediaItem).f130043d;
                kotlin.jvm.internal.o.f(str, "getOriginalPath(...)");
                e80.x0 x0VarB = multiMediaVideoChecker.b(str);
                jSONObject.put("height", x0VarB != null ? x0VarB.f219711b : 0);
                jSONObject.put("width", x0VarB != null ? x0VarB.f219710a : 0);
            } else {
                BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(galleryItem$MediaItem.f130043d);
                jSONObject.put("height", optionsJ0 != null ? optionsJ0.outHeight : 0);
                jSONObject.put("width", optionsJ0 != null ? optionsJ0.outWidth : 0);
            }
            jSONArray.put(jSONObject);
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        lp1.f.o(lp1.g.f299044a, "SnsTemplate", "mediadetail", "data", string, null, false, null, null, 208, null);
        return oh5.f0.f319900a;
    }
}
