package xa3;

import com.tencent.mm.plugin.mv.ui.view.t3;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import da3.h1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.n0;
import wq4.k72;

/* loaded from: classes10.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final void a(t3 data, q item) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(item, "item");
        item.f421952g = 2;
        FinderObject finderObject = data.f143134b;
        kotlin.jvm.internal.o.d(finderObject);
        item.f421955m = new k(finderObject);
        kotlin.jvm.internal.o.d(finderObject);
        item.f421956n = new l(finderObject);
    }

    public final q b(k72 k72Var, h1 h1Var, List list) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        q qVar = new q();
        if (h1Var != null && h1Var.e() > 1) {
            qVar.f421949d = h1Var;
        }
        qVar.f421950e = (int) k72Var.getLong(0);
        qVar.f421951f = (int) (k72Var.getLong(0) + k72Var.getInteger(1));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            if (kotlin.jvm.internal.o.b(finderObject.getObjectNonceId(), k72Var.getString(3)) && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) n0.Y(media, 0)) != null) {
                if (k72Var.getLong(2) != 0) {
                    qVar.f421955m = new k(finderObject);
                    qVar.f421956n = new l(finderObject);
                    qVar.f421952g = 2;
                } else {
                    String url = finderMedia.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    qVar.f421955m = new g("", url);
                    String objectNonceId = finderObject.getObjectNonceId();
                    kotlin.jvm.internal.o.d(objectNonceId);
                    String url2 = finderMedia.getUrl();
                    qVar.f421956n = new p(objectNonceId, url2 == null ? "" : url2, finderMedia.getVideoDuration() * 1000, (int) finderMedia.getWidth(), (int) finderMedia.getHeight());
                    qVar.f421952g = 1;
                }
                o oVar = qVar.f421956n;
                if (oVar != null) {
                    oVar.a(k72Var.getLong(4));
                }
            }
        }
        return qVar;
    }

    public final void c(q item, q newItem) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(newItem, "newItem");
        newItem.f421949d = item.f421949d;
        newItem.f421950e = item.f421950e;
        newItem.f421951f = item.f421951f;
        newItem.f421953h = item.f421953h;
        newItem.f421954i = item.f421954i;
    }
}
