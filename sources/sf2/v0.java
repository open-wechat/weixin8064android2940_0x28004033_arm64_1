package sf2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderClickStruct;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import dl.ka;
import pp2.k9;
import wq4.al2;
import wq4.bm0;
import wq4.om2;
import wq4.ss0;
import wq4.tl0;

/* loaded from: classes9.dex */
public final class v0 {

    /* renamed from: a */
    public static final v0 f355628a = new v0();

    public static void a(v0 v0Var, ss0 ss0Var, om2 finderShareCollection, Activity context, String str, di5.l lVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            str = null;
        }
        if ((i16 & 16) != 0) {
            lVar = null;
        }
        v0Var.getClass();
        kotlin.jvm.internal.o.g(finderShareCollection, "finderShareCollection");
        kotlin.jvm.internal.o.g(context, "context");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        if (ss0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("doCollectionFav", "but collectionInfo is null", null);
            return;
        }
        if (ss0Var.getLong(0) == 0 || finderShareCollection.getLong(0) == 0 || finderShareCollection.getLong(0) != ss0Var.getLong(0)) {
            com.tencent.mm.sdk.platformtools.m2.j("doCollectionFav", "but collectionInfo=" + ss0Var.toJSON() + " \t finderShareCollection=" + finderShareCollection.toJSON(), null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(nt0.w1.s());
        bm0Var.d("" + ss0Var.getLong(0));
        bm0Var.c((long) ss0Var.getInteger(7));
        bm0Var.i(ah0.v.t(ss0Var.getLong(0)));
        bm0Var.g(38);
        tl0Var.o(bm0Var);
        tl0Var.Q = finderShareCollection;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = "";
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 34;
        if (lVar != null) {
            lVar.invoke(doFavoriteEvent);
        }
        com.tencent.mm.sdk.platformtools.m2.j("doCollectionFav", "finderShareCollection=" + finderShareCollection.toJSON(), null);
        d4Var.f212574r = str;
        d4Var.f212565i = context;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavLogic", "publish fav collection event, id:".concat(ah0.v.t(ss0Var.getLong(0))), null);
        doFavoriteEvent.e();
    }

    public static void b(v0 v0Var, BaseFinderFeed feed, Activity context, String str, di5.l lVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str = null;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        v0Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(context, "context");
        if (xp2.d.f425846a.a(oa.a.SHARE)) {
            return;
        }
        r7 r7Var = r7.f97042a;
        FinderItem feed2 = feed.getFeedObject();
        kotlin.jvm.internal.o.g(feed2, "feed");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(nt0.w1.s());
        bm0Var.d("" + feed2.getId());
        bm0Var.c(feed2.m130getCreateTime());
        bm0Var.i("FavSourceId" + feed2.getId());
        bm0Var.g(31);
        tl0Var.o(bm0Var);
        tl0Var.g(r7.k(r7Var, feed2, false, null, 6, null));
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = "";
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 20;
        if (lVar != null) {
            lVar.invoke(doFavoriteEvent);
        }
        d4Var.f212574r = str;
        d4Var.f212565i = context;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavLogic", "publish fav event, id:" + feed.getItemId(), null);
        doFavoriteEvent.e();
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        fk2.i0.f230361a.c(al2VarJ3, feed.getFeedObject(), 42, "", al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0);
    }

    public static /* synthetic */ void d(v0 v0Var, AppCompatActivity appCompatActivity, FinderItem finderItem, boolean z16, int i16, int i17, String str, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            i17 = 0;
        }
        int i19 = i17;
        if ((i18 & 32) != 0) {
            str = null;
        }
        v0Var.c(appCompatActivity, finderItem, z16, i16, i19, str);
    }

    public final void c(AppCompatActivity context, FinderItem finderObject, boolean z16, int i16, int i17, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavLogic", "favFeed, id:" + finderObject.getId() + ", pf:" + finderObject.getFeedObject().getPermissionFlag(), null);
        d05.z zVar = d05.z.f207384a;
        al2 al2VarJ3 = ((jz) zVar.a(context).a(jz.class)).J3();
        if (z16) {
            Object objA = zVar.a(context).a(jz.class);
            kotlin.jvm.internal.o.f(objA, "get(...)");
            g42.d dVarR = k9.R((k9) objA, 0, 1, null);
            if (dVarR != null) {
                dVarR.a(new g42.a(10, finderObject.getId()));
            }
        } else {
            Object objA2 = zVar.a(context).a(jz.class);
            kotlin.jvm.internal.o.f(objA2, "get(...)");
            g42.d dVarR2 = k9.R((k9) objA2, 0, 1, null);
            if (dVarR2 != null) {
                dVarR2.a(new g42.a(11, finderObject.getId()));
            }
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long id6 = finderObject.getId();
        int i18 = z16 ? 2 : 1;
        f3Var.getClass();
        FinderItem finderItemLd = f3Var.Ld(id6);
        if (finderItemLd != null) {
            FinderClickStruct finderClickStruct = new FinderClickStruct();
            finderClickStruct.f53803d = finderClickStruct.b("SessionId", al2VarJ3.getString(0), true);
            finderClickStruct.f53804e = finderClickStruct.b("ClickUI", "", true);
            finderClickStruct.f53805f = finderClickStruct.b("FeedId", f3Var.sa(id6), true);
            finderClickStruct.f53806g = finderClickStruct.b("FeedUsr", finderItemLd.getUserName(), true);
            finderClickStruct.f53807h = 5L;
            finderClickStruct.f53808i = i18;
            finderClickStruct.f53809j = 0L;
            finderClickStruct.f53810k = finderClickStruct.b("ReplyUsr", "", true);
            finderClickStruct.f53811l = 2L;
            finderClickStruct.f53812m = finderItemLd.getLikeCount();
            finderClickStruct.f53813n = finderItemLd.getCommentCount();
            finderClickStruct.f53814o = finderItemLd.getFriendLikeCount();
            finderClickStruct.f53815p = finderItemLd.getMediaType();
            finderClickStruct.f53816q = finderClickStruct.b("Tag", wk5.i0.r(fk2.f3.f230312r.a(finderItemLd), ",", ";", false), true);
            finderClickStruct.f53817r = finderClickStruct.b("TagId", "", true);
            finderClickStruct.f53818s = al2VarJ3.getInteger(5);
            finderClickStruct.f53819t = kotlin.jvm.internal.o.b(finderItemLd.getUserName(), np2.c.f(al2VarJ3)) ? 1L : 0L;
            String string = al2VarJ3.getString(1);
            if (string == null) {
                string = "";
            }
            finderClickStruct.f53821v = finderClickStruct.b("ContextId", string, true);
            String string2 = al2VarJ3.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            finderClickStruct.f53822w = finderClickStruct.b("ClickTabContextId", string2, true);
            finderClickStruct.f53823x = finderClickStruct.b("SessionBuffer", f3Var.Md(id6, al2VarJ3.getInteger(5)), true);
            String string3 = al2VarJ3.getString(11);
            finderClickStruct.f53825z = finderClickStruct.b("ExtraInfo", string3 != null ? wk5.i0.r(string3, ",", ";", false) : "", true);
            String string4 = al2VarJ3.getString(12);
            finderClickStruct.A = finderClickStruct.b("enterSourceInfo", string4 != null ? wk5.i0.r(string4, ",", ";", false) : "", true);
            finderClickStruct.k();
            f3Var.Dg(finderClickStruct);
        }
        if (((Boolean) a20.f118939a.I0().p()).booleanValue()) {
            jm2.d1.a(jm2.d1.f281081b, finderObject, z16, i16, al2VarJ3, i17, str, null, 64, null);
            return;
        }
        jm2.o.a(jm2.o.f281160e, finderObject, z16, i16, null, al2VarJ3, i17, str, null, 136, null);
        FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
        long id7 = finderObject.getId();
        ka kaVar = feedUpdateEvent.f51600g;
        kaVar.f213389a = id7;
        kaVar.f213391c = z16 ? 1 : 2;
        kaVar.f213390b = 5;
        feedUpdateEvent.e();
    }
}
