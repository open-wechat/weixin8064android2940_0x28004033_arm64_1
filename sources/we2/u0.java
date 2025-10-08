package we2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.megavideo.topstory.flow.MegaVideoFlowLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import dz0.w6;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import nt0.kc;
import pp2.k9;
import s65.q1;
import sf2.j5;
import wq4.al2;
import wq4.im2;
import wq4.q04;
import wq4.v24;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: a */
    public static final u0 f391426a = new u0();

    /* renamed from: b */
    public static boolean f391427b = false;

    /* renamed from: c */
    public static int f391428c = 1;

    /* renamed from: d */
    public static boolean f391429d;

    /* renamed from: e */
    public static boolean f391430e;

    /* renamed from: f */
    public static oh5.l f391431f;

    /* renamed from: g */
    public static oh5.l f391432g;

    static {
        a20 a20Var = a20.f118939a;
        f391429d = ((Number) ((o32.g) ((oh5.n) a20.S5).getValue()).p()).intValue() == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(String str, String source, Activity activity, BaseFinderFeed feed, boolean z16, boolean z17, float f16) {
        boolean z18;
        al2 al2Var;
        String str2;
        String str3;
        jz jzVar;
        im2 im2Var;
        String tag = str;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(feed, "feed");
        float f17 = f16 * 100;
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        zd2 object_extend = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend == null) {
            object_extend = new zd2();
        }
        feedObject.setObject_extend(object_extend);
        zd2 object_extend2 = feed.getFeedObject().getFeedObject().getObject_extend();
        if (object_extend2 != null) {
            zd2 object_extend3 = feed.getFeedObject().getFeedObject().getObject_extend();
            if (object_extend3 == null || (im2Var = (im2) object_extend3.getCustom(35)) == null) {
                im2Var = new im2();
            }
            object_extend2.set(35, im2Var);
        }
        zd2 object_extend4 = feed.getFeedObject().getFeedObject().getObject_extend();
        im2 im2Var2 = object_extend4 != null ? (im2) object_extend4.getCustom(35) : null;
        if (im2Var2 != null) {
            Number numberValueOf = Integer.valueOf(kc.e());
            if (!(numberValueOf.intValue() > 0)) {
                numberValueOf = null;
            }
            if (numberValueOf == null) {
                numberValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            }
            im2Var2.set(1, Integer.valueOf(numberValueOf.intValue()));
        }
        boolean z19 = f391427b;
        d05.u uVar = d05.u.f207372a;
        if (z19) {
            try {
                try {
                    if (activity instanceof MMFragmentActivity) {
                        str3 = ",isTopStoryShow:";
                        jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class);
                    } else {
                        str3 = ",isTopStoryShow:";
                        jzVar = null;
                    }
                    al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                    ((to2.w0) uVar.e(w6.class).a(to2.w0.class)).C3(feed);
                    Object objA = uVar.b(activity).a(jz.class);
                    kotlin.jvm.internal.o.f(objA, "get(...)");
                    str2 = "_addSeeLater";
                    try {
                        g42.d dVarR = k9.R((k9) objA, 0, 1, null);
                        if (dVarR != null) {
                            dVarR.a(new com.tencent.mm.plugin.finder.megavideo.topstory.flow.d1(feed, com.tencent.mm.plugin.finder.megavideo.topstory.flow.c1.f113983d));
                        }
                        androidx.lifecycle.c1 c1VarA = uVar.b(activity).a(mb3.b.class);
                        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                        d05.e.launch$default((d05.e) c1VarA, null, null, new t(al2VarJ3, feed, tag, null), 3, null);
                        boolean zMa = ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).ma();
                        z18 = true;
                        String str4 = str3;
                        try {
                            activity.getWindow().getDecorView().postDelayed(new w(activity, z17, zMa, feed, al2VarJ3), 100L);
                            if (z16) {
                                n(al2VarJ3, feed, f17);
                            }
                            tag = str;
                            m2.j(tag, source + " addSeeLaterToNative " + feed.getItemId() + ' ' + feed.getFeedObject().getNickName() + ' ' + j42.i0.k(feed.getFeedObject().getFeedObject()) + str4 + zMa + ", playPercent:" + f17 + ", needClickAction:" + z17 + ",reportMenuClick:" + z16, null);
                        } catch (Exception e16) {
                            e = e16;
                            tag = str;
                            j42.c.a(e, tag.concat(str2));
                            return false;
                        }
                    } catch (Exception e17) {
                        e = e17;
                    }
                } catch (Throwable unused) {
                    return false;
                }
            } catch (Exception e18) {
                e = e18;
                str2 = "_addSeeLater";
            }
        } else {
            z18 = true;
            boolean zMa2 = ((wa0.h0) ((xa0.g0) bv4.n0.c(xa0.g0.class))).ma();
            v24 v24Var = (v24) ((to2.w0) uVar.e(w6.class).a(to2.w0.class)).f366396g.getCustom(0);
            String string = v24Var != null ? v24Var.getString(0) : null;
            m2.j(tag, source + " addSeeLaterToLiteApp appId:" + string + ',' + feed.getItemId() + ' ' + feed.getFeedObject().getNickName() + ' ' + j42.i0.k(feed.getFeedObject().getFeedObject()) + ",isTopStoryShow:" + zMa2 + ",playPercent:" + f17 + ", needClickAction:" + z17, null);
            if (string == null || string.length() == 0) {
                return false;
            }
            ((to2.w0) uVar.e(w6.class).a(to2.w0.class)).C3(feed);
            HashMap map = new HashMap();
            map.put("feed_id", ah0.v.t(feed.getItemId()));
            map.put("session_buffer", feed.c0());
            map.put("comment_scene", String.valueOf(((jz) uVar.b(activity).a(jz.class)).f126830m));
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.j("MegaVideoManager", "dispatchStore appId:" + string + ",actionName:finderAddFeedSeeLater,params:" + map + '!', null);
            if (string == null || string.length() == 0) {
                al2Var = null;
                m2.e("MegaVideoManager", "dispatchStore fail,appId:" + string + '!', null);
            } else {
                if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).we(string)) {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).lb(string, "finderAddFeedSeeLater", map);
                } else {
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).hb(string, 60, false, 10L, new i0(string, "finderAddFeedSeeLater", map));
                }
                al2Var = null;
            }
            jz jzVar2 = activity instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) activity).a(jz.class) : al2Var;
            al2 al2VarJ32 = jzVar2 != 0 ? jzVar2.J3() : al2Var;
            activity.getWindow().getDecorView().postDelayed(new w(activity, z17, zMa2, feed, al2VarJ32), 100L);
            if (z16) {
                n(al2VarJ32, feed, f17);
            }
        }
        return z18;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(af2.c r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 1
            if (r13 == 0) goto L25
            com.tencent.mm.plugin.finder.storage.FinderItem r13 = r13.getFeedObject()
            if (r13 == 0) goto L25
            com.tencent.mm.protocal.protobuf.FinderObject r13 = r13.getFeedObject()
            if (r13 == 0) goto L25
            wq4.zd2 r13 = r13.getObject_extend()
            if (r13 == 0) goto L25
            r2 = 35
            com.tencent.mm.protobuf.f r13 = r13.getCustom(r2)
            wq4.im2 r13 = (wq4.im2) r13
            if (r13 == 0) goto L25
            int r13 = r13.getInteger(r1)
            goto L26
        L25:
            r13 = r0
        L26:
            long r2 = (long) r13
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            r4 = 0
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 > 0) goto L31
            goto L59
        L31:
            java.util.GregorianCalendar r13 = new java.util.GregorianCalendar
            r13.<init>()
            java.util.GregorianCalendar r6 = new java.util.GregorianCalendar
            int r7 = r13.get(r1)
            r8 = 2
            int r8 = r13.get(r8)
            r9 = 5
            int r13 = r13.get(r9)
            r6.<init>(r7, r8, r13)
            long r6 = r6.getTimeInMillis()
            r13 = 6
            long r8 = (long) r13
            r10 = 86400000(0x5265c00, double:4.2687272E-316)
            long r8 = r8 * r10
            long r6 = r6 - r8
            long r2 = r2 - r6
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 >= 0) goto L5a
        L59:
            r0 = r1
        L5a:
            r13 = r0 ^ 1
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.u0.b(af2.c):boolean");
    }

    public final void c(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        activity.getWindow().getDecorView().postDelayed(new h0(activity), 100L);
    }

    public final void d(String tag, Context context, al2 al2Var, q1 q1Var, MegaVideoFlowLoader loader, int i16, BaseFinderFeed feed, boolean z16, boolean z17) {
        String string;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(loader, "loader");
        kotlin.jvm.internal.o.g(feed, "feed");
        List<E> listOfType = loader.getListOfType(j5.class);
        int iIndexOf = listOfType.indexOf(feed);
        if (iIndexOf >= 0) {
            e(context, feed.getItemId(), feed.c0(), z16, al2Var, new m0(feed, loader, al2Var, z17, context, q1Var, null), new o0(context, tag, null));
        } else {
            m2.j(tag, "deleteSeeLater pos error=" + iIndexOf + ", feed=" + feed + ", dataList=" + listOfType, null);
        }
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("view_id", "remove_watch_later_card");
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(feed.getItemId()));
        ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, true);
    }

    public final void e(Context context, long j16, String str, boolean z16, al2 al2Var, di5.p pVar, di5.p pVar2) {
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d05.e.launch$default((d05.e) c1VarA, null, null, new p0(context, j16, str, z16, al2Var, pVar, pVar2, null), 3, null);
    }

    public final boolean g() {
        int i16 = f391428c;
        return i16 == 1 || i16 == 2;
    }

    public final boolean h() {
        return f391428c == 1;
    }

    public final String i(int i16) throws Resources.NotFoundException {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        Number numberValueOf = Integer.valueOf(kc.e());
        if (!(numberValueOf.intValue() > 0)) {
            numberValueOf = null;
        }
        if (numberValueOf == null) {
            numberValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        }
        int iIntValue = (numberValueOf.intValue() - i16) * 1000;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (iIntValue < 0) {
            return "";
        }
        if (iIntValue < 14400000) {
            String string = a3.f181960a.getResources().getString(R.string.lt1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        long j16 = i16 * 1000;
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
        long timeInMillis = j16 - gregorianCalendar2.getTimeInMillis();
        if (timeInMillis >= 0 && timeInMillis < 86400000) {
            String string2 = a3.f181960a.getResources().getString(R.string.lt2);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (j16 - (gregorianCalendar2.getTimeInMillis() - 86400000) >= 0) {
            String string3 = a3.f181960a.getResources().getString(R.string.lt3);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            return string3;
        }
        if (j16 - (gregorianCalendar2.getTimeInMillis() - 172800000) >= 0) {
            String string4 = a3.f181960a.getResources().getString(R.string.lt4);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            return string4;
        }
        if (j16 - (gregorianCalendar2.getTimeInMillis() - 518400000) < 0) {
            return "";
        }
        String string5 = a3.f181960a.getResources().getString(R.string.lt6);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        return string5;
    }

    public final long j(FinderItem feedObject) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        q04 q04Var = (q04) ph5.n0.X(FeedData.Companion.b(feedObject).getMediaList());
        if (q04Var == null) {
            return 0L;
        }
        return (long) (dl2.w.c(dl2.w.f214876a, ej2.h.f221756a.c(feedObject.getId(), q04Var, false).m(), false, false, false, 14, null).field_playProgress * q04Var.getLong(24));
    }

    public final boolean k() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.N5).getValue()).p()).intValue() == 2;
    }

    public final void l(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }

    public final void m(String tag, String msg) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j(tag, "MegaVideoPath\t".concat(msg), null);
    }

    public final void n(al2 al2Var, BaseFinderFeed baseFinderFeed, float f16) {
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[7];
        lVarArr[0] = new oh5.l("view_id", "watch_later_in_forward_menu");
        lVarArr[1] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[2] = new oh5.l("finder_context_id", al2Var != null ? al2Var.getString(1) : null);
        lVarArr[3] = new oh5.l("finder_tab_context_id", al2Var != null ? al2Var.getString(2) : null);
        lVarArr[4] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : null);
        String sessionBuffer = baseFinderFeed.getFeedObject().getFeedObject().getSessionBuffer();
        if (sessionBuffer == null) {
            sessionBuffer = "";
        }
        lVarArr[5] = new oh5.l("session_buffer", sessionBuffer);
        lVarArr[6] = new oh5.l("click_playpercent", Float.valueOf(f16));
        ((kq1.a) vVar).Qb("view_clk", null, ph5.c1.j(lVarArr), 1, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(android.content.Context r17, long r18, java.lang.String r20, boolean r21, wq4.al2 r22, di5.p r23, di5.p r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.u0.o(android.content.Context, long, java.lang.String, boolean, wq4.al2, di5.p, di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
