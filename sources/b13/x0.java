package b13;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location.ui.impl.TrackPoint;
import com.tencent.mm.plugin.location.ui.impl.TrackPointAnimAvatar;
import com.tencent.mm.plugin.location_soso.ViewManager;
import nt0.w1;
import wq4.lj6;
import wq4.py4;

/* loaded from: classes13.dex */
public class x0 implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ a1 f11071d;

    public x0(a1 a1Var) {
        this.f11071d = a1Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        Object obj;
        if (!z16) {
            return false;
        }
        double d19 = f17;
        double d26 = f16;
        a1 a1Var = this.f11071d;
        a1Var.getClass();
        String.format("latitude = %f, longtitude = %f", Double.valueOf(d19), Double.valueOf(d26));
        if (a1Var.f10959c == null) {
            a1Var.f10959c = new lj6();
            a1Var.f10959c.f404112e = new py4();
            String strS = w1.s();
            lj6 lj6Var = a1Var.f10959c;
            lj6Var.f404111d = strS;
            py4 py4Var = lj6Var.f404112e;
            py4Var.f407788d = d19;
            py4Var.f407789e = d26;
            if (a1Var.f10969m && a1Var.f10961e) {
                a1Var.f();
            }
        }
        lj6 lj6Var2 = a1Var.f10959c;
        py4 py4Var2 = lj6Var2.f404112e;
        py4Var2.f407788d = d19;
        py4Var2.f407789e = d26;
        String str = lj6Var2.f404111d;
        c13.h hVar = a1Var.f10968l;
        Object viewByItag = hVar.getViewByItag(str);
        if (viewByItag != null) {
            viewByItag.hashCode();
            obj = viewByItag;
        } else {
            ViewManager viewManager = (ViewManager) hVar.getViewManager();
            Context context = a1Var.f10957a;
            TrackPoint trackPoint = new TrackPoint(context, viewManager, R.drawable.cj_);
            a1Var.f10968l.addView(trackPoint, 0.0d, 0.0d, a1Var.f10959c.f404111d);
            ViewManager viewManager2 = trackPoint.f136051p;
            if (viewManager2 != null) {
                viewManager2.addView(trackPoint.f136043e, d19, d26);
                trackPoint.f136051p.addView(trackPoint.f136044f, d19, d26);
            }
            if (a1Var.f10966j) {
                trackPoint.setOnAvatarOnClickListener(null);
                trackPoint.setOnLocationOnClickListener(null);
                trackPoint.a();
            } else {
                trackPoint.setOnAvatarOnClickListener(a1Var.f10977u);
                trackPoint.setOnLocationOnClickListener(a1Var.f10976t);
            }
            trackPoint.setAvatar(a1Var.f10959c.f404111d);
            new TrackPointAnimAvatar(context);
            obj = trackPoint;
        }
        if (obj instanceof TrackPoint) {
            TrackPoint trackPoint2 = (TrackPoint) obj;
            a1Var.f10960d = trackPoint2;
            ViewManager viewManager3 = trackPoint2.f136051p;
            if (viewManager3 != null) {
                viewManager3.updateViewLayout(trackPoint2.f136043e, d19, d26, false);
                trackPoint2.f136051p.updateLocationPinLayout(trackPoint2.f136044f, d19, d26, false);
            }
            if (a1Var.f10963g) {
                a1Var.f10960d.getClass();
            } else {
                a1Var.f10960d.getClass();
            }
        }
        if (!a1Var.f10970n) {
            return true;
        }
        c13.f iController = hVar.getIController();
        py4 py4Var3 = a1Var.f10959c.f404112e;
        iController.setCenter(py4Var3.f407788d, py4Var3.f407789e);
        return true;
    }
}
