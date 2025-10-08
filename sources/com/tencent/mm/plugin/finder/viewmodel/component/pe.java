package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMFragmentActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.cr4;
import wq4.il2;

/* loaded from: classes2.dex */
public abstract class pe extends ha0 {

    /* renamed from: i */
    public static boolean f127384i;

    /* renamed from: e */
    public boolean f127385e;

    /* renamed from: f */
    public String f127386f;

    /* renamed from: g */
    public int f127387g;

    /* renamed from: h */
    public final oh5.g f127388h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127386f = "";
        this.f127388h = oh5.h.a(oe.f127295d);
    }

    public static final boolean P3() {
        com.tencent.mm.plugin.finder.assist.a6 a6Var = com.tencent.mm.plugin.finder.assist.a6.f96519a;
        k12.b bVar = k12.b.f285577e;
        il2 il2Var = (il2) bVar.u1().d().getCustom(18);
        int integer = il2Var != null ? il2Var.getInteger(4) : 3;
        il2 il2Var2 = (il2) bVar.u1().d().getCustom(18);
        int integer2 = il2Var2 != null ? il2Var2.getInteger(5) : 1;
        boolean z16 = !a6Var.c() ? a6Var.a() >= integer2 : a6Var.a() >= integer;
        StringBuilder sb6 = new StringBuilder("isCanFreqCtrl limit:");
        sb6.append(integer);
        sb6.append(" isSetIn90:");
        sb6.append(a6Var.c());
        sb6.append(" limit90:");
        sb6.append(integer2);
        sb6.append(" today:");
        sb6.append(a6Var.a());
        sb6.append(" ctrl:");
        sb6.append(z16);
        sb6.append(" RING_TONE_LIMIT:");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        oh5.g gVar = com.tencent.mm.plugin.finder.storage.a20.J7;
        sb6.append(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRingToneManager", sb6.toString(), null);
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1) {
            return true;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        if (viewB3 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBaseUIC", "hide", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB3.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBaseUIC", "hide", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        viewB3.animate().alpha(0.0f).setDuration(250L).setListener(new ne(viewB3)).start();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean zP3 = false;
        if (B3(holder) == null) {
            return false;
        }
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.J7).getValue()).p()).intValue() == 1) {
            return true;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed != null) {
            int iL = jm2.m1.f281151h.l(baseFinderFeed.getFeedObject().getFeedObject());
            int ringtone_count = baseFinderFeed.getFeedObject().field_finderObject.getRingtone_count();
            FinderObjectDesc objectDesc = baseFinderFeed.getFeedObject().getFeedObject().getObjectDesc();
            cr4 originalsound_info = objectDesc != null ? objectDesc.getOriginalsound_info() : null;
            k12.b bVar = k12.b.f285577e;
            il2 il2Var = (il2) bVar.u1().d().getCustom(18);
            boolean z17 = il2Var != null ? il2Var.getBoolean(6) : false;
            if (z16 && z17 && ringtone_count > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "isShowRingtoneInfo self show ringtoneCount:" + ringtone_count + '.', null);
            } else {
                il2 il2Var2 = (il2) bVar.u1().d().getCustom(18);
                int integer = il2Var2 != null ? il2Var2.getInteger(0) : 30;
                il2 il2Var3 = (il2) bVar.u1().d().getCustom(18);
                int integer2 = il2Var3 != null ? il2Var3.getInteger(1) : 10;
                if (!TextUtils.isEmpty(originalsound_info != null ? originalsound_info.getString(1) : null)) {
                    integer = integer2;
                }
                boolean z18 = iL >= 10000 ? ((float) ringtone_count) > ((((float) iL) * 1.0f) / ((float) 10000)) * ((float) integer) : ringtone_count > integer;
                if (!j42.w.a(baseFinderFeed)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "isShowRingtoneInfo return for canShareRingTone", null);
                } else if (baseFinderFeed.getFeedObject().isDisableShowSetRingtoneBtn()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "isShowRingtoneInfo return for isDisableShowSetRingtoneBtn", null);
                } else if (baseFinderFeed.getFeedObject().isShowSetRingtoneBtn()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "isShowRingtoneInfo return for isShowSetRingtoneBtn", null);
                } else if (baseFinderFeed.getFeedObject().isEnableShowSetRingtoneBtn()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "isShowRingtoneInfo return for isEnableShowSetRingtoneBtn", null);
                    zP3 = P3();
                } else if (P3() && z18) {
                }
            }
            zP3 = true;
        }
        return zP3;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "showRingtoneInfo", null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_REMIND_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
        int iA = com.tencent.mm.plugin.finder.assist.a6.f96519a.a() + 1;
        String str = new SimpleDateFormat("yyyyMMdd").format((Object) new Date());
        kotlin.jvm.internal.o.d(str);
        long j16 = (Long.parseLong(str) * 1000) + iA;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "increaseTodayRemindCount todayCount:" + iA + " formatCount:" + j16, null);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TODAY_REMIND_COUNT_LONG_SYNC, Long.valueOf(j16));
        View viewB3 = B3(holder);
        if (viewB3 != null && (holder.f20435i instanceof BaseFinderFeed)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewB3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBaseUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedRingtoneBaseUIC", "show", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            M3(true, holder);
            E3(holder);
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void N3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.N3(holder);
        E3(holder);
    }

    public final int O3(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        int width = view.getWidth();
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (width > 0 || view2 == null) {
            return width;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(view2.getWidth(), 0), View.MeasureSpec.makeMeasureSpec(view2.getHeight(), 0));
        return new Point(view.getMeasuredWidth(), view.getMeasuredHeight()).x;
    }

    public void Q3(c75.s0 holder) {
        Intent intent;
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        boolean booleanExtra = false;
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("key_enable_ringtone_bubble", false);
        }
        f127384i = booleanExtra;
    }

    public final void R3(BaseFinderFeed feed, String str) throws JSONException {
        kotlin.jvm.internal.o.g(feed, "feed");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
            boolean z16 = true;
            if (f127384i) {
                jSONObject.put("feed_source", 1);
            } else {
                jSONObject.put("feed_source", 0);
            }
            if (str == null) {
                str = "";
            }
            jSONObject.put("songid", str);
            if (this.f127386f.length() <= 0) {
                z16 = false;
            }
            if (z16) {
                jSONObject.put("bell_info", this.f127386f);
            }
            if (f127384i) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("intab", this.f127387g);
                jSONObject.put("video_pos_info", jSONObject2.toString());
            }
        } catch (JSONException unused) {
        }
        fk2.p5 p5Var = fk2.p5.f230556a;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "set_song_tips", 1, jSONObject, false, 16, null);
    }

    public final void S3(BaseFinderFeed feed, String str) throws JSONException {
        kotlin.jvm.internal.o.g(feed, "feed");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("feedid", ah0.v.t(feed.getItemId()));
            boolean z16 = true;
            if (f127384i) {
                jSONObject.put("feed_source", 1);
            } else {
                jSONObject.put("feed_source", 0);
            }
            if (str == null) {
                str = "";
            }
            jSONObject.put("songid", str);
            if (this.f127386f.length() <= 0) {
                z16 = false;
            }
            if (z16) {
                jSONObject.put("bell_info", this.f127386f);
            }
            if (f127384i) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("intab", this.f127387g);
                jSONObject.put("video_pos_info", jSONObject2.toString());
            }
        } catch (JSONException unused) {
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        fk2.p5.e(fk2.p5.f230556a, al2VarJ3, "set_song_tips", 0, jSONObject, false, 16, null);
        if (al2VarJ3 != null) {
            fk2.i0.f230361a.b(al2VarJ3, feed, 43);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        il2 il2Var = (il2) k12.b.f285577e.u1().d().getCustom(18);
        int integer = il2Var != null ? il2Var.getInteger(2) : 14;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((p80.q0) ((q80.w0) bv4.n0.c(q80.w0.class))).getClass();
        cm3.i iVarI = tl3.i0.i("");
        long j16 = iVarI != null ? iVarI.f25294s : 0L;
        if (j16 == 0) {
            this.f127385e = true;
            return;
        }
        long j17 = jCurrentTimeMillis - j16;
        if (integer == 0 || j17 >= integer * 86400000) {
            this.f127385e = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedRingtoneUIC", "setRingtoneFrequencyLimit = " + integer + " diffMs = " + j17 + " isSetRingtoneMeetCondition = " + this.f127385e, null);
    }
}
