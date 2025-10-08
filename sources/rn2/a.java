package rn2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.sj;
import dl2.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.l;
import oh5.n;
import qn2.e;
import wq4.rd2;
import wq4.sd2;
import wq4.xd2;
import wq4.xp3;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f347566a = new LinkedHashSet();

    @Override // rn2.b
    public List a(e event, BaseFinderFeed data) {
        xp3 xp3Var;
        o.g(event, "event");
        o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        if (!(event instanceof qn2.d)) {
            return arrayList;
        }
        if (data.getFeedObject().getLikeCount() > 0) {
            Set set = f347566a;
            if (!set.contains(Long.valueOf(data.getItemId())) && FinderItem.Companion.e(data.getFeedObject().getFeedObject()) && !data.s0()) {
                set.add(Long.valueOf(data.getItemId()));
                arrayList.add(new qn2.a(500L, 5000L, qn2.b.f338176e));
                return arrayList;
            }
        }
        zd2 object_extend = data.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend != null && (xp3Var = (xp3) object_extend.getCustom(41)) != null) {
            xp3Var.getString(4);
        }
        return arrayList;
    }

    @Override // rn2.b
    public void b(List views, BaseFinderFeed data) {
        rd2 rd2Var;
        sd2 sd2Var;
        xp3 xp3Var;
        o.g(views, "views");
        o.g(data, "data");
        ArrayList arrayList = new ArrayList();
        Iterator it = views.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            l lVar = (l) it.next();
            TextView textView = lVar.f319907d == qn2.b.f338176e ? (TextView) lVar.f319908e : null;
            if (textView != null) {
                arrayList.add(textView);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            TextView textView2 = (TextView) it5.next();
            FinderObject feedObject = data.getFeedObject().getFeedObject();
            a20 a20Var = a20.f118939a;
            boolean z16 = true;
            if (((Number) ((g) ((n) a20.f119011eb).getValue()).p()).intValue() == 1) {
                feedObject.setObject_extend(null);
            }
            zd2 object_extend = feedObject.getObject_extend();
            String string = (object_extend == null || (xp3Var = (xp3) object_extend.getCustom(41)) == null) ? null : xp3Var.getString(4);
            zd2 object_extend2 = feedObject.getObject_extend();
            String string2 = (object_extend2 == null || (rd2Var = (rd2) object_extend2.getCustom(27)) == null || (sd2Var = (sd2) rd2Var.getCustom(1)) == null) ? null : sd2Var.getString(4);
            if (string == null || string.length() == 0) {
                if (string2 == null || string2.length() == 0) {
                    xd2 xd2VarE = c0.f214813a.e(feedObject.getObjectType());
                    string = xd2VarE != null ? xd2VarE.getString(11) : null;
                    if (string != null && string.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        string = textView2.getContext().getString(R.string.d1d);
                    }
                } else {
                    string = string2;
                }
            }
            sj.c(textView2);
            textView2.setText(string);
        }
    }
}
