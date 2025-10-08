package rg2;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.c3;
import sf2.j5;
import wq4.w74;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a */
    public static final i f345709a = new i();

    /* renamed from: b */
    public static boolean f345710b;

    public static /* synthetic */ void e(i iVar, Context context, c75.j jVar, JSONObject jSONObject, Integer num, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            jSONObject = null;
        }
        if ((i16 & 8) != 0) {
            num = null;
        }
        iVar.d(context, jVar, jSONObject, num);
    }

    public final void a(w74 w74Var, j5 j5Var) {
        if (j5Var instanceof vg2.b) {
            w74Var.set(14, Long.valueOf(((vg2.b) j5Var).f381531o.f406996d));
            return;
        }
        if (j5Var instanceof ug2.e) {
            w74Var.set(14, Long.valueOf(((ug2.e) j5Var).f372839d.f406996d));
            return;
        }
        if (j5Var instanceof ug2.l) {
            w74Var.set(14, Long.valueOf(((ug2.l) j5Var).f372860e.f406996d));
            return;
        }
        if (j5Var instanceof ug2.n) {
            w74Var.set(14, Long.valueOf(((ug2.n) j5Var).f372864d.f406996d));
        } else if (j5Var instanceof ug2.c) {
            w74Var.set(14, Long.valueOf(((ug2.c) j5Var).f372833e.f406996d));
        } else if (j5Var instanceof ug2.p) {
            w74Var.set(14, Long.valueOf(((ug2.p) j5Var).f372869d.f406996d));
        }
    }

    public final int b(Context context) {
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.MMFinderUI");
        return ((MMFinderUI) context).getA();
    }

    public final void c(Context context, Set recordsSet, Integer num) throws JSONException {
        int iIntValue;
        String string;
        Object tag;
        Object tag2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recordsSet, "recordsSet");
        if (f345710b) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = recordsSet.iterator();
        while (it.hasNext()) {
            c75.j jVar = (c75.j) it.next();
            if (jVar.f20381a instanceof BaseFinderFeed) {
                w74 w74Var = new w74();
                c75.c cVar = jVar.f20381a;
                kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) cVar;
                i iVar = f345709a;
                iVar.a(w74Var, baseFinderFeed);
                boolean zBooleanValue = false;
                w74Var.set(0, Long.valueOf(baseFinderFeed.getItemId()));
                c3.f355288d.f(w74Var, num != null ? num.intValue() : iVar.b(context), -1);
                w74Var.set(5, Integer.valueOf((int) jVar.f20384d));
                w74Var.set(6, Integer.valueOf(jVar.f20385e));
                w74Var.set(4, baseFinderFeed.c0());
                View view = jVar.f20386f;
                if (view == null || (tag2 = view.getTag(R.id.k62)) == null) {
                    Integer num2 = 0;
                    iIntValue = num2.intValue();
                } else {
                    long jLongValue = tag2 instanceof Long ? ((Number) tag2).longValue() : 0L;
                    iIntValue = Integer.valueOf(jLongValue != 0 ? (int) (SystemClock.elapsedRealtime() - jLongValue) : 0).intValue();
                }
                w74Var.set(7, Integer.valueOf(iIntValue));
                View view2 = jVar.f20386f;
                if (view2 != null) {
                    view2.setTag(R.id.k62, 0L);
                }
                View view3 = jVar.f20386f;
                if (view3 != null && (tag = view3.getTag(R.id.k67)) != null) {
                    zBooleanValue = Boolean.valueOf(((Boolean) tag).booleanValue()).booleanValue();
                }
                w74Var.set(8, Boolean.valueOf(zBooleanValue));
                linkedList.add(w74Var);
                w74Var.set(9, Long.valueOf(jVar.f20382b));
                w74Var.set(13, Long.valueOf(jVar.f20382b));
                w74Var.set(12, Integer.valueOf(w74Var.getInteger(5)));
                JSONObject jSONObject = cVar instanceof sf2.f1 ? ((sf2.f1) cVar).f355337e : cVar instanceof ug2.n ? ((ug2.n) cVar).f372865e : cVar instanceof ug2.l ? ((ug2.l) cVar).f372862g : null;
                String commentScene = (num == null || (string = num.toString()) == null) ? String.valueOf(iVar.b(context)) : string;
                kotlin.jvm.internal.o.g(commentScene, "commentScene");
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                h hVar = h.f345705a;
                long j16 = jVar.f20385e;
                yc2.u1 u1Var = yc2.u1.f434602y;
                jSONObject.put("exp_time", (int) jVar.f20384d);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                hVar.a(baseFinderFeed, j16, u1Var, commentScene, string2);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMarkReadUtils", "onExposeTimeRecorded pos:" + jVar.f20385e + "  start_expose_time_ms: " + jVar.f20382b + " feedId: " + baseFinderFeed.getFeedObject().getFeedObject().getId() + " auto_play_time_ms:" + w74Var.getInteger(7) + " auto_play_with_sound:" + w74Var.getBoolean(8) + "  areaId:" + w74Var.getLong(14) + " exposeTime:" + jVar.f20384d + " nick:" + baseFinderFeed.getFeedObject().getFeedObject().getNickname(), null);
            }
        }
        qh2.v.f337103a.g(num != null ? num.intValue() : b(context), linkedList);
        c3.f355288d.d(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0034 A[PHI: r5
  0x0034: PHI (r5v10 java.lang.String) = (r5v6 java.lang.String), (r5v11 java.lang.String) binds: [B:63:0x0057, B:55:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Context r12, c75.j r13, org.json.JSONObject r14, java.lang.Integer r15) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.i.d(android.content.Context, c75.j, org.json.JSONObject, java.lang.Integer):void");
    }
}
