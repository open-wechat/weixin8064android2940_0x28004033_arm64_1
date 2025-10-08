package no0;

import android.content.Context;
import android.content.res.Resources;
import bg.m;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.handlebox.model.MJHandleBoxItem;
import com.tencent.maas.handlebox.model.MJHandleBoxTitle;
import com.tencent.maas.model.MJColor;
import com.tencent.maas.model.MJEdgeInsets;
import com.tencent.maas.model.MJLayerStyle;
import com.tencent.maas.model.MJSpatialInfo;
import com.tencent.maas.model.MJTextStyle;
import com.tencent.maas.moviecomposing.TextOverlayDesc;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.b0;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final i f312950a = new i();

    public static final k a(Segment segment, MJHandleBoxItem.MJRectCorner corner) {
        Object next;
        k kVar;
        o.g(segment, "<this>");
        o.g(corner, "corner");
        m mVarC = segment.C();
        o.f(mVarC, "getSegmentType(...)");
        i iVar = f312950a;
        iVar.getClass();
        List list = (List) ((LinkedHashMap) iVar.f312953a).get(mVarC);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((h) next).f312951a == corner) {
                    break;
                }
            }
            h hVar = (h) next;
            if (hVar != null && (kVar = hVar.f312952b) != null) {
                return kVar;
            }
        }
        return k.f312957e;
    }

    public static final MJEdgeInsets b(Segment segment, Context context) throws Resources.NotFoundException {
        o.g(segment, "<this>");
        o.g(context, "context");
        if (!segment.y() || !segment.x()) {
            return new MJEdgeInsets(0.0f, 0.0f, 0.0f, 0.0f);
        }
        float dimension = js4.m.a(context).getDimension(R.dimen.afz);
        float f16 = -js4.m.a(context).getDimension(R.dimen.afx);
        float f17 = -dimension;
        return new MJEdgeInsets(f16, f17, f16, f17);
    }

    public static final String c(Context context, int i16) throws Resources.NotFoundException {
        String string = js4.m.a(context).getString(i16);
        o.f(string, "getString(...)");
        return string;
    }

    public static final List d(String str, MJSpatialInfo mJSpatialInfo, float f16) {
        MJHandleBoxItem.MJRectCorner mJRectCorner = MJHandleBoxItem.MJRectCorner.MJRectCornerTopMidpoint;
        MJColor mJColor = MJColor.f29701e;
        return b0.c(new MJHandleBoxTitle(mJRectCorner, new TextOverlayDesc(mJSpatialInfo, str, 0.8f, new MJTextStyle(mJColor, mJColor, 0.0f, mJColor, new Vec2(0.0f, 0.0f), 0.0f, "publisher_text_9", f16), new MJLayerStyle(4.0f, new MJColor(1.0f, 1.0f, 1.0f, 0.8f), 0.0f, new MJColor(0.0f, 0.0f, 0.0f, 0.1f), new MJEdgeInsets(2.0f, 4.0f, 2.0f, 4.0f)))));
    }
}
