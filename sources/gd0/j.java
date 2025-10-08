package gd0;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.f5;
import wq4.a72;
import wq4.bb2;
import wq4.bd2;

/* loaded from: classes9.dex */
public abstract class j {
    public static final com.tencent.mm.flutter.plugin.proto.b a(FinderObject finderObject) throws Resources.NotFoundException {
        bd2 feedBgmInfo;
        bb2 bb2Var;
        o.g(finderObject, "<this>");
        com.tencent.mm.flutter.plugin.proto.b bVar = new com.tencent.mm.flutter.plugin.proto.b();
        bVar.f63945d = finderObject.getCreatetime() * 1000;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        String string = null;
        bVar.f63949h = objectDesc != null ? objectDesc.getDescription() : null;
        bVar.f63946e = finderObject.getId();
        bVar.f63947f = finderObject.getObjectNonceId();
        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
        bVar.f63948g = objectDesc2 != null ? b(objectDesc2.getMediaType()) : 0;
        FinderObjectDesc objectDesc3 = finderObject.getObjectDesc();
        LinkedList<FinderMedia> media = objectDesc3 != null ? objectDesc3.getMedia() : null;
        if (media != null) {
            for (FinderMedia finderMedia : media) {
                com.tencent.mm.flutter.plugin.proto.c cVar = new com.tencent.mm.flutter.plugin.proto.c();
                cVar.f63959e = finderMedia.getUrl();
                cVar.f63960f = finderMedia.getUrl_token();
                cVar.f63961g = finderMedia.getThumbUrl();
                cVar.f63962h = finderMedia.getThumb_url_token();
                cVar.f63963i = finderMedia.getDecodeKey();
                cVar.f63958d = b(finderMedia.getMediaType());
                bVar.f63950i.add(cVar);
            }
        }
        FinderObjectDesc objectDesc4 = finderObject.getObjectDesc();
        a72 location = objectDesc4 != null ? objectDesc4.getLocation() : null;
        if (location != null) {
            f5 f5Var = (f5) n0.c(f5.class);
            String string2 = location.getString(2);
            String string3 = location.getString(3);
            ((w6) f5Var).getClass();
            if (!x8.N0(string2, string3)) {
                string2 = a3.f181964e.getString(R.string.el5, string2, string3);
            } else if (x8.K0(string2)) {
                string2 = !x8.K0(string3) ? string3 : "";
            }
            bVar.f63951m = string2;
        }
        FinderObjectDesc objectDesc5 = finderObject.getObjectDesc();
        if (objectDesc5 != null && (feedBgmInfo = objectDesc5.getFeedBgmInfo()) != null && (bb2Var = (bb2) feedBgmInfo.getCustom(0)) != null) {
            string = bb2Var.getString(5);
        }
        bVar.f63952n = string;
        return bVar;
    }

    public static final int b(int i16) {
        if (i16 == 2) {
            a[] aVarArr = a.f237499d;
            return 0;
        }
        if (i16 == 4) {
            a[] aVarArr2 = a.f237499d;
            return 1;
        }
        if (i16 == 9) {
            a[] aVarArr3 = a.f237499d;
            return 2;
        }
        throw new IllegalArgumentException("Unsupported type: " + i16);
    }
}
