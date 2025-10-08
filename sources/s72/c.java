package s72;

import android.content.Context;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.al2;
import wq4.an0;
import wq4.jp1;
import wq4.jp3;
import wq4.l36;
import wq4.u12;

/* loaded from: classes2.dex */
public final class c extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f352835e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352835e = "Finder.LiveBrandController";
    }

    @Override // u42.c
    public void C3() {
        FinderItem feedObject;
        an0 styleInfo;
        LinkedList list;
        Object next;
        FinderItem feedObject2;
        jp1 liveInfo;
        String string;
        FinderItem feedObject3;
        jp1 liveInfo2;
        c75.s0 s0Var;
        v42.e eVar = (v42.e) B3(v42.e.class);
        ImageView imageView = (eVar == null || (s0Var = ((v32.l) eVar).f369882d.f369890i) == null) ? null : (ImageView) s0Var.n(R.id.f40165ax2);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        u42.g gVar = this.f369882d;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (styleInfo = feedObject.getStyleInfo()) == null || (list = styleInfo.getList(12)) == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jp3 jp3Var = (jp3) next;
            if (jp3Var.getInteger(0) == 6 && ((l36) jp3Var.getCustom(1)) != null) {
                break;
            }
        }
        if (((jp3) next) != null) {
            BaseFinderFeed baseFinderFeed2 = gVar.f369889h;
            u12 u12Var = (baseFinderFeed2 == null || (feedObject3 = baseFinderFeed2.getFeedObject()) == null || (liveInfo2 = feedObject3.getLiveInfo()) == null) ? null : (u12) liveInfo2.getCustom(56);
            if (u12Var != null && u12Var.getInteger(0) == 1) {
                String string2 = u12Var.getString(1);
                String str = "";
                String str2 = string2 == null ? "" : string2;
                if (imageView != null) {
                    bv4.m mVarC = bv4.n0.c(s00.x0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    s00.x0 x0Var = (s00.x0) mVarC;
                    Context context = imageView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    float fQ = is4.a.q(context);
                    float fS = is4.a.s(context);
                    s00.x0.ee(x0Var, imageView, str2, fQ > fS ? fS : fQ, null, 8, null);
                    imageView.setVisibility(0);
                    v42.e eVar2 = (v42.e) B3(v42.e.class);
                    al2 al2VarQ3 = eVar2 != null ? ((v32.l) eVar2).Q3() : null;
                    com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
                    yc2.r1 r1Var = yc2.r1.f434473x2;
                    oh5.l[] lVarArr = new oh5.l[1];
                    BaseFinderFeed baseFinderFeed3 = gVar.f369889h;
                    if (baseFinderFeed3 != null && (feedObject2 = baseFinderFeed3.getFeedObject()) != null && (liveInfo = feedObject2.getLiveInfo()) != null && (string = Long.valueOf(liveInfo.getLong(0)).toString()) != null) {
                        str = string;
                    }
                    lVarArr[0] = new oh5.l("liveid", str);
                    u3Var.c(al2VarQ3, r1Var, ph5.c1.h(lVarArr));
                    kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
                    g0Var.f292780d = kc.c();
                    s65.a1.h(imageView, new b(this, g0Var));
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f352835e, "brandUrl ".concat(str2), null);
            }
        }
    }
}
