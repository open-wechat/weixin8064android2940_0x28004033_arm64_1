package y62;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONObject;
import wq4.rv1;

/* loaded from: classes.dex */
public final class pr extends hb implements c8 {

    /* renamed from: p, reason: collision with root package name */
    public long f431494p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.lifecycle.j0 f431495q;

    /* renamed from: r, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431496r;

    /* renamed from: s, reason: collision with root package name */
    public kotlinx.coroutines.q2 f431497s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f431498t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431495q = new androidx.lifecycle.j0();
    }

    public static final void Y3(pr prVar, rv1 rv1Var, int i16) {
        String str = ((zd2.v0) prVar.business(zd2.v0.class)).f444185n;
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String string = rv1Var.getString(4);
        if (string == null) {
            string = "";
        }
        ma5.g gVarJ = ((f12.a1) qaVar).sa(str, string, i16, null, 104).j();
        Object objB3 = prVar.B3();
        c65.b bVar = objB3 instanceof c65.b ? (c65.b) objB3 : null;
        if (bVar != null) {
            gVarJ.m(bVar);
        }
        gVarJ.s(new kr(i16, rv1Var, str, prVar));
    }

    @Override // y62.c8
    public void R2() {
        a4("autoDismiss", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a4(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "dismissBubble: source="
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r1 = ", onViewUnMount="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "LiveReserveNoticeGuideController"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            androidx.lifecycle.j0 r0 = r4.f431495q
            r1 = 1
            if (r6 == 0) goto L3a
            android.view.View r6 = r4.S3(r4)
            r3 = 0
            if (r6 == 0) goto L2f
            int r6 = r6.getVisibility()
            if (r6 != 0) goto L2f
            r3 = r1
        L2f:
            if (r3 != 0) goto L32
            goto L3a
        L32:
            java.lang.Object r6 = r0.getValue()
            r0.setValue(r6)
            goto L3d
        L3a:
            r0.setValue(r2)
        L3d:
            r4.O3(r5, r4)
            kotlinx.coroutines.q2 r5 = r4.f431496r
            if (r5 == 0) goto L47
            kotlinx.coroutines.o2.a(r5, r2, r1, r2)
        L47:
            kotlinx.coroutines.q2 r5 = r4.f431497s
            if (r5 == 0) goto L4e
            kotlinx.coroutines.o2.a(r5, r2, r1, r2)
        L4e:
            r4.f431496r = r2
            r4.f431497s = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.pr.a4(java.lang.String, boolean):void");
    }

    public final void b4(int i16, String noticeId) {
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434352f2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", i16);
        jSONObject.put("notice_id", noticeId);
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void c4(boolean z16) {
        if (!z16) {
            TextView textViewQ3 = Q3();
            if (textViewQ3 != null) {
                textViewQ3.setText(R.string.mn6);
            }
            WeImageView weImageViewP3 = P3();
            if (weImageViewP3 == null) {
                return;
            }
            weImageViewP3.setVisibility(8);
            return;
        }
        TextView textViewQ32 = Q3();
        if (textViewQ32 != null) {
            textViewQ32.setText(R.string.mn7);
        }
        WeImageView weImageViewP32 = P3();
        if (weImageViewP32 != null) {
            weImageViewP32.setVisibility(0);
        }
        WeImageView weImageViewP33 = P3();
        if (weImageViewP33 != null) {
            weImageViewP33.setImageResource(R.raw.check_mark_regular);
        }
    }

    @Override // y62.c8
    public String getTag() {
        return "LiveReserveNoticeGuideController";
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        this.f431498t = false;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f431495q.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new lr(this));
    }

    @Override // y62.hb, d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        a4("onViewUnmount", true);
        super.onViewUnmount(pluginLayout);
    }
}
