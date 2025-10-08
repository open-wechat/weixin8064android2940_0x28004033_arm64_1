package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import wq4.rf2;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010:\u001a\u000209\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u00a2\u0006\u0004\b=\u0010>B#\b\u0016\u0012\u0006\u0010:\u001a\u000209\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\u0006\u0010?\u001a\u00020\u0005\u00a2\u0006\u0004\b=\u0010@J&\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0004\u0012\u00020\u00060\u0002H\u0002J\u0016\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002J\u001e\u0010\u000f\u001a\u00020\r2\u0016\u0010\u000e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000bR\"\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010*\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b(\u0010\u001b\"\u0004\b)\u0010\u001dR$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107\u00a8\u0006A"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderPostOriginView;", "Landroid/widget/FrameLayout;", "Loh5/o;", "", "Loh5/l;", "", "", "getEncourageData", "", "", "getOriginStatementMap", "Lkotlin/Function1;", "Lwq4/vf2;", "Loh5/f0;", "cb", "setOnSelectTypeItemCb", "p", "I", "getMediaType", "()I", "setMediaType", "(I)V", "mediaType", "", "q", "J", "getFeedId", "()J", "setFeedId", "(J)V", "feedId", "Landroid/content/Intent;", "r", "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "setIntent", "(Landroid/content/Intent;)V", "intent", "s", "getLocalId", "setLocalId", gl.d4.COL_LOCALID, "Ly45/u1;", "t", "Ly45/u1;", "getSwitchListener", "()Ly45/u1;", "setSwitchListener", "(Ly45/u1;)V", "switchListener", "Lq52/u0;", "y", "Loh5/g;", "getOriginSheetHelper", "()Lq52/u0;", "originSheetHelper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPostOriginView extends FrameLayout {
    public static final /* synthetic */ int B = 0;
    public boolean A;

    /* renamed from: d */
    public final View f123559d;

    /* renamed from: e */
    public final MMSwitchBtn f123560e;

    /* renamed from: f */
    public final View f123561f;

    /* renamed from: g */
    public final TextView f123562g;

    /* renamed from: h */
    public final TextView f123563h;

    /* renamed from: i */
    public final TextView f123564i;

    /* renamed from: m */
    public boolean f123565m;

    /* renamed from: n */
    public boolean f123566n;

    /* renamed from: o */
    public boolean f123567o;

    /* renamed from: p, reason: from kotlin metadata */
    public int mediaType;

    /* renamed from: q, reason: from kotlin metadata */
    public long feedId;

    /* renamed from: r, reason: from kotlin metadata */
    public Intent intent;

    /* renamed from: s, reason: from kotlin metadata */
    public long gl.d4.COL_LOCALID java.lang.String;

    /* renamed from: t, reason: from kotlin metadata */
    public y45.u1 switchListener;

    /* renamed from: u */
    public boolean f123573u;

    /* renamed from: v */
    public boolean f123574v;

    /* renamed from: w */
    public long f123575w;

    /* renamed from: x */
    public boolean f123576x;

    /* renamed from: y, reason: from kotlin metadata */
    public final oh5.g originSheetHelper;

    /* renamed from: z */
    public final oh5.o f123578z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPostOriginView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123559d = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b5w, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.fwa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123560e = (MMSwitchBtn) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fwc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123561f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.l11);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123562g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.l10);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123563h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q9w);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123564i = (TextView) viewFindViewById5;
        this.mediaType = -1;
        this.f123575w = Database.DictDefaultMatchValue;
        this.originSheetHelper = oh5.h.a(new rf(this));
        this.f123578z = getEncourageData();
    }

    private final oh5.o getEncourageData() {
        String string;
        String str;
        String str2;
        String str3;
        rf2 rf2Var;
        a20 a20Var = a20.f118939a;
        List listB0 = wk5.n0.b0((CharSequence) ((o32.g) ((oh5.n) a20.S6).getValue()).p(), new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            Integer numG = wk5.h0.g((String) it.next());
            if (numG != null) {
                arrayList.add(numG);
            }
        }
        if (arrayList.size() < 2) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] no config", null);
            return new oh5.o(Boolean.FALSE, new oh5.l(0, ""), "");
        }
        int iIntValue = ((Number) arrayList.get(0)).intValue();
        int iIntValue2 = ((Number) arrayList.get(1)).intValue();
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_LAST_CONFIG_STRING_SYNC, "");
        kotlin.jvm.internal.o.d(strV);
        List listB02 = wk5.n0.b0(strV, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = listB02.iterator();
        while (it5.hasNext()) {
            Integer numG2 = wk5.h0.g((String) it5.next());
            if (numG2 != null) {
                arrayList2.add(numG2);
            }
        }
        boolean z16 = arrayList2.size() == 2 && ((Number) arrayList2.get(0)).intValue() == iIntValue && ((Number) arrayList2.get(1)).intValue() == iIntValue2;
        int iR = z16 ? rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_COUNT_INT_SYNC, 0) : 0;
        String strV2 = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_MULTI_TIMESTAMP_STRING_SYNC, "");
        k12.b bVar = k12.b.f285577e;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.b bVarT = k12.a.T(bVar, np2.c.e(context), false, 2, null);
        if (bVarT == null || (rf2Var = (rf2) bVarT.D0().getCustom(28)) == null || (string = rf2Var.getString(1)) == null) {
            string = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] isSameConfig:" + z16 + " dayLimit:" + iIntValue + " countLimit:" + iIntValue2 + " lastConfigStr:[" + strV + "] showCount:" + iR + " encouragingWord:" + string + " lastShowTimeMsStr:" + strV2, null);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_LAST_CONFIG_STRING_SYNC;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(iIntValue);
        sb6.append(',');
        sb6.append(iIntValue2);
        r2VarD.x(y2Var, sb6.toString());
        if (iIntValue == 0 && iIntValue2 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] has no limit", null);
            return new oh5.o(Boolean.TRUE, new oh5.l(Integer.valueOf(iR), ""), string);
        }
        if (iIntValue != 0 && iIntValue2 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] not show", null);
            return new oh5.o(Boolean.FALSE, new oh5.l(Integer.valueOf(iR), ""), string);
        }
        if (iIntValue == 0 && iIntValue2 != 0) {
            boolean z17 = iR >= iIntValue2;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] with no day limit, reach count limit:" + z17, null);
            return new oh5.o(Boolean.valueOf(!z17), new oh5.l(Integer.valueOf(iR), ""), string);
        }
        long jC = nt0.kc.c();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(jC);
        kotlin.jvm.internal.o.d(strV2);
        List listB03 = wk5.n0.b0(strV2, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = listB03.iterator();
        while (it6.hasNext()) {
            Long lH = wk5.h0.h((String) it6.next());
            if (lH != null) {
                arrayList3.add(lH);
            }
        }
        Iterator it7 = arrayList3.iterator();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (!it7.hasNext()) {
                str = string;
                str2 = strV2;
                break;
            }
            Object next = it7.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            long jLongValue = ((Number) next).longValue();
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
            gregorianCalendar2.setTimeInMillis(jLongValue);
            Iterator it8 = it7;
            int i19 = gregorianCalendar.get(6);
            int i26 = gregorianCalendar2.get(6);
            str = string;
            str2 = strV2;
            int i27 = gregorianCalendar.get(1) == gregorianCalendar2.get(1) ? i19 - i26 : (365 - i26) + i19;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] dayDiff:" + i27 + " dayLimit:" + iIntValue + " nowTimeMs:" + jC + " nowDayOfYear:" + i19 + " lastTimeMs:" + jLongValue + " lastDayOfYear:" + i26, null);
            if (i27 > iIntValue) {
                break;
            }
            i16++;
            i17 = i18;
            it7 = it8;
            strV2 = str2;
            string = str;
        }
        boolean z18 = i16 >= iIntValue2;
        if (z18) {
            str3 = str2;
        } else {
            String strValueOf = String.valueOf(jC);
            Iterator it9 = arrayList3.iterator();
            str3 = strValueOf;
            int i28 = 0;
            while (it9.hasNext()) {
                Object next2 = it9.next();
                int i29 = i28 + 1;
                if (i28 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                long jLongValue2 = ((Number) next2).longValue();
                if (i28 >= i16) {
                    break;
                }
                str3 = str3 + ',' + jLongValue2;
                i28 = i29;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[getEncourageData] with day limit, reach count limit:" + z18, null);
        return new oh5.o(Boolean.valueOf(true ^ z18), new oh5.l(Integer.valueOf(i16), str3), str);
    }

    private final q52.u0 getOriginSheetHelper() {
        return (q52.u0) this.originSheetHelper.getValue();
    }

    public final Map<String, Object> getOriginStatementMap() {
        Map<String, Object> mapK = ph5.c1.k(new oh5.l("original_statement_type", Integer.valueOf(this.f123574v ? 1 : 0)));
        if (b()) {
            mapK.put("get_income_from_friends", this.f123578z.f319917f);
        }
        return mapK;
    }

    public final boolean b() {
        oh5.o oVar = this.f123578z;
        if (((Boolean) oVar.f319915d).booleanValue()) {
            return ((CharSequence) oVar.f319917f).length() > 0;
        }
        return false;
    }

    public final void c() {
        View view = this.f123561f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostOriginView", "hideCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostOriginView", "hideCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void d() {
        if (this.f123565m) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        TextView textView = this.f123563h;
        textView.setVisibility(0);
        boolean z16 = this.f123567o;
        View view = this.f123561f;
        TextView textView2 = this.f123564i;
        TextView textView3 = this.f123562g;
        MMSwitchBtn mMSwitchBtn = this.f123560e;
        if (z16 || f()) {
            mMSwitchBtn.setEnabled(false);
            mMSwitchBtn.setCheck(false);
            mMSwitchBtn.setAlpha(0.8f);
            view.setEnabled(false);
            com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
            Context context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            textView.setText(m5Var.b(context, this.f123567o, this.mediaType, this.f123575w));
            textView3.setTextColor(getContext().getResources().getColor(R.color.FG_2));
            textView3.setText(getContext().getResources().getString(R.string.ew7));
            textView2.setVisibility(8);
            return;
        }
        if (b()) {
            textView2.setVisibility(0);
            oh5.o oVar = this.f123578z;
            textView2.setText((CharSequence) oVar.f319917f);
            if (!this.A) {
                int iIntValue = ((Number) ((oh5.l) oVar.f319916e).f319907d).intValue() + 1;
                String str = (String) ((oh5.l) oVar.f319916e).f319908e;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "[updateEncourageCount] count:" + iIntValue + " timeStampStr:" + str, null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_COUNT_INT_SYNC, Integer.valueOf(iIntValue));
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POST_ORIGIN_GREEN_TIPS_SHOW_MULTI_TIMESTAMP_STRING_SYNC, str);
                this.A = true;
            }
        } else {
            textView2.setVisibility(8);
        }
        textView.setText(getContext().getResources().getString(R.string.lk9));
        mMSwitchBtn.setEnabled(true);
        view.setEnabled(true);
        mMSwitchBtn.setAlpha(1.0f);
        mMSwitchBtn.setOffColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        mMSwitchBtn.setSwitchListener(new pf(this));
        view.setOnClickListener(new qf(this));
        textView3.setTextColor(getContext().getResources().getColor(R.color.FG_0));
        textView3.setText(getContext().getResources().getString(R.string.ewa));
    }

    public final void e() {
        Intent intent;
        Intent intent2;
        b32.g gVar = b32.h.f11556a;
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        long longExtra = 0;
        long j16 = s1VarB != null ? s1VarB.field_additionalFlag : 0L;
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119167p3).getValue()).p()).intValue();
        this.f123565m = (iIntValue == 0 && (j16 & 1) != 1) || iIntValue == 3;
        long j17 = j16 & 1;
        long j18 = j16 & 2;
        this.f123566n = (((j17 > 1L ? 1 : (j17 == 1L ? 0 : -1)) == 0) && ((j18 > 2L ? 1 : (j18 == 2L ? 0 : -1)) != 0)) || iIntValue == 2;
        this.f123567o = (((j17 > 1L ? 1 : (j17 == 1L ? 0 : -1)) == 0) && ((j18 > 2L ? 1 : (j18 == 2L ? 0 : -1)) == 0)) || iIntValue == 1;
        this.f123574v = (j16 & 64) == 64 || ((Number) ((o32.g) ((oh5.n) a20.f119182q3).getValue()).p()).intValue() == 1;
        Context context2 = getContext();
        Activity activity = context2 instanceof Activity ? (Activity) context2 : null;
        int intExtra = -1;
        if (activity != null && (intent2 = activity.getIntent()) != null) {
            intExtra = intent2.getIntExtra("postType", -1);
        }
        this.mediaType = intExtra;
        Context context3 = getContext();
        Activity activity2 = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity2 != null && (intent = activity2.getIntent()) != null) {
            longExtra = intent.getLongExtra("key_ref_feed_id", 0L);
        }
        this.feedId = longExtra;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "noEntrance:" + this.f123565m + " isShowNormal:" + this.f123566n + " isForbidden:" + this.f123567o + " userExtFlag:" + j16 + " hasAdsSharePlan:" + this.f123574v, null);
        View originContainerView = this.f123559d;
        kotlin.jvm.internal.o.f(originContainerView, "originContainerView");
        Map<String, Object> originStatementMap = getOriginStatementMap();
        com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
        j42.o0.a(originContainerView, "original_statement", 32, 0, originStatementMap, null, 20, null);
        d();
    }

    public final boolean f() {
        return this.f123576x && (this.mediaType == 2 || this.f123575w < 5000);
    }

    public final void g(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostOriginView", "onStatusChange isCheck:" + z16, null);
        Intent intent = this.intent;
        if (intent != null) {
            intent.putExtra("ORIGIN_POST_FLAG", z16 ? 1L : 0L);
        }
        if (z16) {
            c();
        } else {
            getOriginSheetHelper().f333291j = -1;
            View view = this.f123561f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderPostOriginView", "showCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderPostOriginView", "showCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y45.u1 u1Var = this.switchListener;
        if (u1Var != null) {
            u1Var.onStatusChange(z16);
        }
        if (z17) {
            Map<String, Object> originStatementMap = getOriginStatementMap();
            com.tencent.mm.plugin.finder.assist.m5 m5Var = com.tencent.mm.plugin.finder.assist.m5.f96902a;
            MMSwitchBtn view2 = this.f123560e;
            kotlin.jvm.internal.o.g(view2, "view");
            j42.o0.b(view2, "original_statement", "view_clk", 0, originStatementMap, null, 20, null);
        }
    }

    public final long getFeedId() {
        return this.feedId;
    }

    public final Intent getIntent() {
        return this.intent;
    }

    /* renamed from: getLocalId, reason: from getter */
    public final long getGl.d4.COL_LOCALID java.lang.String() {
        return this.gl.d4.COL_LOCALID java.lang.String;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final y45.u1 getSwitchListener() {
        return this.switchListener;
    }

    public final void h(boolean z16) {
        getOriginSheetHelper().f333299r = new sf(this);
        getOriginSheetHelper().e(z16);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        e();
    }

    public final void setFeedId(long j16) {
        this.feedId = j16;
    }

    public final void setIntent(Intent intent) {
        this.intent = intent;
    }

    public final void setLocalId(long j16) {
        this.gl.d4.COL_LOCALID java.lang.String = j16;
    }

    public final void setMediaType(int i16) {
        this.mediaType = i16;
    }

    public final void setOnSelectTypeItemCb(di5.l lVar) {
        getOriginSheetHelper().f333293l = lVar;
    }

    public final void setSwitchListener(y45.u1 u1Var) {
        this.switchListener = u1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderPostOriginView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.f123559d = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.b5w, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.fwa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f123560e = (MMSwitchBtn) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.fwc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f123561f = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.l11);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f123562g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.l10);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f123563h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.q9w);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f123564i = (TextView) viewFindViewById5;
        this.mediaType = -1;
        this.f123575w = Database.DictDefaultMatchValue;
        this.originSheetHelper = oh5.h.a(new rf(this));
        this.f123578z = getEncourageData();
    }
}
