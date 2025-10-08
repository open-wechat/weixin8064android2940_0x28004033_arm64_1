package xa3;

import android.widget.ImageView;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import da3.i1;
import java.util.LinkedList;
import ph5.n0;

/* loaded from: classes10.dex */
public final class k implements n {

    /* renamed from: a, reason: collision with root package name */
    public final FinderObject f421924a;

    public k(FinderObject finderObj) {
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        this.f421924a = finderObj;
    }

    @Override // xa3.n
    public void b(ImageView thumbView, z10.a aVar) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(thumbView, "thumbView");
        FinderObject finderObject = this.f421924a;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc == null || (media = objectDesc.getMedia()) == null || (finderMedia = (FinderMedia) n0.X(media)) == null) {
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417285f = i1.f209471a.b("thumb_" + finderObject.getId());
        fVar.f417281b = true;
        fVar.f417280a = true;
        vu0.a.b().i(finderMedia.getThumbUrl() + finderMedia.getThumb_url_token(), thumbView, fVar.a(), new j(aVar));
    }
}
