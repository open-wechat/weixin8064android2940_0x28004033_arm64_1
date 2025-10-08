package ch;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventDumpItem;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class m extends s {

    /* renamed from: f */
    public final TextView f23734f;

    /* renamed from: g */
    public final TextView f23735g;

    /* renamed from: h */
    public final TextView f23736h;

    /* renamed from: i */
    public final TextView f23737i;

    /* renamed from: m */
    public final TextView f23738m;

    /* renamed from: n */
    public final ImageView f23739n;

    /* renamed from: o */
    public final View f23740o;

    /* renamed from: p */
    public final View f23741p;

    /* renamed from: q */
    public final TextView f23742q;

    /* renamed from: r */
    public final TextView f23743r;

    /* renamed from: s */
    public final TextView f23744s;

    /* renamed from: t */
    public final View f23745t;

    /* renamed from: u */
    public final View f23746u;

    /* renamed from: v */
    public final View f23747v;

    /* renamed from: w */
    public final View f23748w;

    /* renamed from: x */
    public final View f23749x;

    public m(View view) {
        super(view);
        this.f23734f = (TextView) view.findViewById(R.id.oqb);
        this.f23735g = (TextView) view.findViewById(R.id.oqh);
        this.f23736h = (TextView) view.findViewById(R.id.oqi);
        this.f23737i = (TextView) view.findViewById(R.id.oqj);
        this.f23738m = (TextView) view.findViewById(R.id.oo7);
        this.f23739n = (ImageView) view.findViewById(R.id.hlt);
        this.f23740o = view.findViewById(R.id.hwr);
        View viewFindViewById = view.findViewById(R.id.hww);
        this.f23741p = viewFindViewById;
        this.f23742q = (TextView) viewFindViewById.findViewById(R.id.onb);
        this.f23743r = (TextView) viewFindViewById.findViewById(R.id.onc);
        this.f23744s = (TextView) viewFindViewById.findViewById(R.id.om7);
        View viewFindViewById2 = view.findViewById(R.id.hwx);
        this.f23745t = viewFindViewById2;
        this.f23746u = view.findViewById(R.id.hws);
        this.f23747v = view.findViewById(R.id.hwt);
        this.f23748w = view.findViewById(R.id.hwu);
        this.f23749x = view.findViewById(R.id.hwv);
        k kVar = new k(this);
        view.findViewById(R.id.hyj).setOnClickListener(kVar);
        view.findViewById(R.id.hxw).setOnClickListener(kVar);
        viewFindViewById2.setOnClickListener(new l(this));
    }

    @Override // ch.s
    public void h(h hVar) {
        BatteryStatsAdapter$Item$EventDumpItem batteryStatsAdapter$Item$EventDumpItem = (BatteryStatsAdapter$Item$EventDumpItem) hVar;
        this.f23759d = batteryStatsAdapter$Item$EventDumpItem;
        View view = this.f23740o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f23741p;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f23745t;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f23746u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f23747v;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.f23748w;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.f23749x;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/matrix/batterycanary/stats/ui/BatteryStatsAdapter$ViewHolder$EventDumpHolder", "resetView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        i(batteryStatsAdapter$Item$EventDumpItem);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x038e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventDumpItem r43) {
        /*
            Method dump skipped, instructions count: 1406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ch.m.i(com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventDumpItem):void");
    }
}
