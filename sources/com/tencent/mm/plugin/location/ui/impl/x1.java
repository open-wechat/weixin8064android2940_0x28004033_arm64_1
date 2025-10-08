package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import dl.ba;
import dl.ca;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import pp2.n8;
import tw4.m9;

/* loaded from: classes13.dex */
public class x1 extends p2 {

    /* renamed from: r1 */
    public static final String f136276r1 = "https://" + w9.a(R.string.fxu) + "/tencentMapTouch/app/download/apkForWXAndroidConf.json";
    public b13.a1 S;
    public LocationCrossHairView T;
    public View U;
    public b13.h V;
    public View W;
    public Map X;
    public int Y;
    public n8 Z;

    /* renamed from: l1 */
    public final Runnable f136277l1;

    /* renamed from: p0 */
    public boolean f136278p0;

    /* renamed from: p1 */
    public View f136279p1;

    /* renamed from: q1 */
    public boolean f136280q1;

    /* renamed from: x0 */
    public boolean f136281x0;

    /* renamed from: y0 */
    public final q3 f136282y0;

    public x1(Activity activity) {
        super(activity);
        this.f136278p0 = false;
        this.f136281x0 = false;
        this.f136282y0 = new q3();
        this.f136277l1 = new a2(this);
        this.f136280q1 = false;
        new HashMap();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void A() {
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void C() {
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void D() {
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void E(double d16, double d17, int i16, double d18) {
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void F(String str) {
        if (this.Z == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("view_id", str);
        this.Z.S3("view_clk", map);
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void G() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) this.f136058d, 1, false);
        i1Var.f198461i = new y1(this, null);
        i1Var.f198469q = new z1(this);
        i1Var.u();
    }

    public final int I() {
        int intExtra = n().getIntExtra("type_tag", 0);
        if (intExtra != 0) {
            return s.a(intExtra);
        }
        int i16 = this.f136060f;
        if (i16 == 10) {
            return 4;
        }
        if (i16 == 12) {
            return 5;
        }
        int i17 = 7;
        if (i16 == 7) {
            return 6;
        }
        if (i16 != 2) {
            i17 = 11;
            if (i16 == 11) {
                return 8;
            }
            if (i16 == 13) {
                return 9;
            }
            if (i16 != 14) {
                return 0;
            }
        }
        return i17;
    }

    @Override // c13.e
    public boolean a(KeyEvent keyEvent) {
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0 && (n8Var = this.Z) != null && n8Var.K3()) {
            return true;
        }
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        j();
        this.f136058d.finish();
        return true;
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    public void c(int i16, int i17, Intent intent) {
        super.c(i16, i17, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04b3  */
    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 1918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.location.ui.impl.x1.e(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, c13.e
    public void f() {
        super.f();
        b13.a1 a1Var = this.S;
        if (a1Var != null) {
            synchronized (b13.a1.f10956x) {
                List list = a1Var.f10958b;
                if (list != null) {
                    ((ArrayList) list).clear();
                }
                a1Var.f10968l.clean();
            }
        }
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.appdownload.t.CTRL_INDEX, this);
        n8 n8Var = this.Z;
        if (n8Var != null) {
            n8Var.onDestroy();
        }
    }

    @Override // c13.e
    public void h() {
        m9.a(false, new Intent().putExtra("classname", x1.class.getName()));
        boolean zEquals = qy1.d.g().j("clicfg_track_map_up_is_need_delay_stop_locate_and", "1", false, false).equals("1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "onPause: hasClickTakeCarBtn:%s isNeedDelayStopLocate:%s", Boolean.valueOf(this.f136281x0), Boolean.valueOf(zEquals));
        boolean z16 = this.f136281x0;
        if (z16 && zEquals) {
            this.f136282y0.postDelayed(this.f136277l1, 10000L);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "doPause: hasClickTakeCarBtn:%s", Boolean.valueOf(z16));
        ru0.e eVar = this.f136074w;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f136199J);
        }
        b13.a1 a1Var = this.S;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    @Override // c13.e
    public void i() {
        m9.a(true, new Intent().putExtra("classname", x1.class.getName()));
        this.f136281x0 = false;
        this.f136282y0.removeCallbacks(this.f136277l1);
        ru0.e eVar = this.f136074w;
        if (eVar != null) {
            ((ru0.p) eVar).h(this.f136199J, true);
        }
        b13.a1 a1Var = this.S;
        if (a1Var != null) {
            a1Var.c();
        }
        int i16 = this.f136060f;
        if (i16 == 2 || i16 == 12 || i16 == 13) {
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            long longExtra = n().getLongExtra("kFavInfoLocalId", -1L);
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212394e = longExtra;
            baVar.f212390a = 4;
            favoriteOperationEvent.e();
            ca caVar = favoriteOperationEvent.f51592h;
            if (caVar.f212473b != null) {
                ArrayList arrayList = this.f136068q;
                if (arrayList == null) {
                    this.f136068q = new ArrayList();
                } else {
                    arrayList.clear();
                }
                this.f136068q.addAll(caVar.f212473b);
                r();
            }
        }
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.a
    public int o() {
        return R.layout.bie;
    }

    @Override // yt4.k0
    public void onBusinessPermissionDenied(String str) {
    }

    @Override // yt4.k0
    public void onBusinessPermissionGranted(String str) {
        this.f136058d.recreate();
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "onSceneEnd, errType: %s, errCode: %s, errMsg: %s.", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void w() {
        n8 n8Var = this.Z;
        if (n8Var != null) {
            n8Var.V4();
        }
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.p2
    public void y() {
        super.y();
        TextView textView = (TextView) m(R.id.jl4);
        textView.setText(R.string.ggj);
        oj.p0(textView.getPaint());
        View viewM = m(R.id.od5);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewM, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/TrackMapUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewM.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewM, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI", "initCustomView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ViewStub viewStub = (ViewStub) m(R.id.inb);
        viewStub.setOnInflateListener(new d2(this));
        this.W = viewStub.inflate();
        Activity activity = this.f136058d;
        activity.getWindow().getDecorView().post(new e2(this));
        b13.a1 a1Var = new b13.a1(activity, this.f136063i.f136134f, false);
        this.S = a1Var;
        a1Var.f10970n = false;
        boolean z16 = true;
        a1Var.f10966j = true;
        TrackPoint trackPoint = a1Var.f10960d;
        if (trackPoint != null) {
            trackPoint.setOnAvatarOnClickListener(null);
            a1Var.f10960d.setOnLocationOnClickListener(null);
            a1Var.f10960d.a();
        }
        this.S.f10963g = false;
        activity.getResources();
        this.f136063i.f136130b.setOnClickListener(new f2(this));
        LocationCrossHairView locationCrossHairView = (LocationCrossHairView) m(R.id.in2);
        this.T = locationCrossHairView;
        if (locationCrossHairView != null) {
            this.U = m(R.id.tf5);
        }
        b13.a1 a1Var2 = this.S;
        g2 g2Var = new g2(this);
        c13.h hVar = a1Var2.f10968l;
        if (hVar != null) {
            hVar.setMapViewOnTouchListener(g2Var);
        }
        this.T.setOnClickListener(new i2(this));
        String stringExtra = n().getStringExtra("kPoi_url");
        TextView textView2 = (TextView) m(R.id.jr8);
        if (x8.K0(stringExtra)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setOnClickListener(new j2(this, stringExtra));
        }
        this.B.f10993i.setImageResource(js4.d.b() ? R.drawable.c8k : R.drawable.c8j);
        this.V = new b13.h(this.f136063i.f136134f, activity);
        LocationInfo locationInfo = this.f136061g;
        if (x8.K0(locationInfo.f135918h) && x8.K0(locationInfo.f135920m)) {
            z16 = false;
        }
        if (z16) {
            String str = this.f136067p;
            if (str != null && !str.equals("")) {
                this.V.f11006e = this.f136067p;
            }
            String str2 = TextUtils.isEmpty(locationInfo.f135918h) ? "" : locationInfo.f135918h;
            b13.h hVar2 = this.V;
            StringBuilder sb6 = new StringBuilder("");
            this.B.getClass();
            sb6.append(str2);
            hVar2.setText(sb6.toString());
        }
        b13.h hVar3 = this.V;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tencent.mm.plugin.location.ui.impl.x1$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x1 x1Var = this.f136283d;
                x1Var.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/location/ui/impl/TrackMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", x1Var, array);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "newpoi old go back onclick", null);
                x1Var.z();
                ie0.a.h(x1Var, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        };
        ImageButton imageButton = hVar3.f11009h;
        imageButton.setOnClickListener(onClickListener);
        imageButton.setVisibility(0);
        ViewGroup viewGroup = hVar3.f11010i;
        viewGroup.setVisibility(0);
        viewGroup.setOnClickListener(onClickListener);
        this.f136279p1 = m(R.id.d3i);
    }
}
