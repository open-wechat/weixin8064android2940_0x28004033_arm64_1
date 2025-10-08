package y42;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.view.s4;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;
import pp2.f5;
import wq4.be2;
import wq4.t51;

/* loaded from: classes2.dex */
public final class i1 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.lite.s f429575a;

    /* renamed from: b */
    public final /* synthetic */ Context f429576b;

    /* renamed from: c */
    public final /* synthetic */ BaseFinderFeed f429577c;

    /* renamed from: d */
    public final /* synthetic */ boolean f429578d;

    public i1(com.tencent.mm.plugin.lite.s sVar, Context context, BaseFinderFeed baseFinderFeed, boolean z16) {
        this.f429575a = sVar;
        this.f429576b = context;
        this.f429577c = baseFinderFeed;
        this.f429578d = z16;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        FinderCommentDrawer finderCommentDrawer;
        boolean z16;
        FinderCommentEditText editText;
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "actionName: " + str, null);
        if (str != null) {
            int iHashCode = str.hashCode();
            BaseFinderFeed baseFinderFeed = this.f429577c;
            if (iHashCode != -920358756) {
                Context context = this.f429576b;
                com.tencent.mm.plugin.lite.s sVar = this.f429575a;
                if (iHashCode != -673610291) {
                    if (iHashCode == 724925971 && str.equals("finderFeedFansHeatupShowKeyboard")) {
                        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                        long j17 = sVar.f135535c;
                        Intent intent = new Intent();
                        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
                        LiteAppCenter.closeWindow(j17, intent);
                        kotlin.jvm.internal.o.g(context, "context");
                        d05.z zVar = d05.z.f207384a;
                        if (!(context instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        s4 s4VarC3 = ((y7) zVar.a((AppCompatActivity) context).a(y7.class)).C3();
                        if (s4VarC3 != null && (finderCommentDrawer = s4VarC3.f124980a) != null) {
                            if (finderCommentDrawer.q()) {
                                FinderCommentFooter footer = finderCommentDrawer.getFooter();
                                if (footer != null && (editText = footer.getEditText()) != null) {
                                    editText.requestFocus();
                                }
                                finderCommentDrawer.postDelayed(new e1(finderCommentDrawer), 800L);
                            } else {
                                if (this.f429578d || j42.w.i(baseFinderFeed) || !j42.r.f(baseFinderFeed.getContact())) {
                                    z16 = false;
                                } else {
                                    a20.f118939a.t1(2);
                                    z16 = true;
                                }
                                FinderCommentDrawer.v(finderCommentDrawer, baseFinderFeed.getFeedObject(), false, 0L, false, false, null, false, z16, 0, false, 0L, 0, 0, null, 0, 32638, null);
                                finderCommentDrawer.h(new g1(finderCommentDrawer));
                            }
                        }
                    }
                } else if (str.equals("finderFeedFansHeatupGuide")) {
                    i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
                    long j18 = sVar.f135535c;
                    Intent intent2 = new Intent();
                    ((com.tencent.mm.feature.lite.i) g0Var2).getClass();
                    LiteAppCenter.closeWindow(j18, intent2);
                    ah0.v.T(800L, new h1(context, baseFinderFeed));
                    return false;
                }
            } else if (str.equals("finderFeedFansHeatupCompleted") && (obj instanceof JSONObject)) {
                JSONObject jSONObject = (JSONObject) obj;
                try {
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
                }
                int i17 = jSONObject.has("result") ? jSONObject.getInt("result") : 0;
                if (i17 == 1) {
                    androidx.lifecycle.j0 j0VarM3 = ((i0) d05.u.f207372a.e(f5.class).a(i0.class)).M3(baseFinderFeed.getItemId());
                    be2 be2Var = (be2) j0VarM3.getValue();
                    if (be2Var != null) {
                        String strM = nt0.w1.m();
                        LinkedList list = be2Var.getList(0);
                        kotlin.jvm.internal.o.f(list, "getHelp_promotion_infos(...)");
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((t51) next).getBoolean(3)) {
                                obj2 = next;
                                break;
                            }
                        }
                        if (obj2 == null) {
                            LinkedList list2 = be2Var.getList(0);
                            t51 t51Var = new t51();
                            t51Var.set(1, strM);
                            list2.addFirst(t51Var);
                            j0VarM3.postValue(be2Var);
                        }
                        be2Var.set(3, 1);
                    }
                }
            }
        }
        return false;
    }
}
