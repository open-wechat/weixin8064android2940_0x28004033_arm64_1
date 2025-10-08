package rq0;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.model.MJLocation;
import com.tencent.mm.R;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;

/* loaded from: classes.dex */
public final class o1 extends ao0.p {

    /* renamed from: w, reason: collision with root package name */
    public boolean f348203w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f348204x;

    /* renamed from: y, reason: collision with root package name */
    public di5.l f348205y;

    /* renamed from: z, reason: collision with root package name */
    public final di5.l f348206z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f348206z = new w0(this);
    }

    public final void O3(MJLocation mJLocation, di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f348205y = callback;
        if (mJLocation != null) {
            com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "requestClipPoi: clipMjLocation latitude " + mJLocation.getLatitude() + " longitude " + mJLocation.getLongitude(), null);
            P3(mJLocation.getLatitude(), mJLocation.getLongitude(), new j1(this));
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Activity context = getContext();
        ((g70.f) jVar).getClass();
        if (pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", true)) {
            com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "requestClipPoi: has Permission", null);
            kotlinx.coroutines.l.d(getMainScope(), null, null, new b1(this, null), 3, null);
            return;
        }
        this.f348203w = true;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        Object objL = r2VarD.l(274436, null);
        kotlin.jvm.internal.o.e(objL, "null cannot be cast to non-null type kotlin.String");
        if (cv0.c.f((String) objL)) {
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC;
            Boolean bool = Boolean.FALSE;
            if (kotlin.jvm.internal.o.b(r2VarD.m(y2Var, bool), bool)) {
                com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " checkPermissionWithoutRequest gDPRLocationConfirm", null);
                Activity context2 = getContext();
                Intent intent = new Intent();
                intent.putExtra("rawUrl", context2.getResources().getString(R.string.f48233gh2));
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                intent.putExtra("neverGetA8Key", false);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                oq4.l.n(context2, "webview", ".ui.tools.WebViewUI", intent, 206);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " requestPremiss requestPermission", null);
        h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
        Activity context3 = getContext();
        ((g70.f) jVar2).getClass();
        pp4.u.i(context3, "android.permission.ACCESS_FINE_LOCATION", 64);
    }

    public final void P3(float f16, float f17, di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "requestLocation: lat " + f16 + " lng " + f17, null);
        kotlinx.coroutines.l.d(getMainScope(), null, null, new i1(new k1(com.tencent.mm.ui.widget.dialog.r3.g(getContext(), js4.m.b(getContext(), R.string.lli), true, 0, null), lVar), f16, f17, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " onActivityResult requestCode " + i16 + " resultCode " + i17, null);
        this.f348204x = false;
        if (i16 != 206) {
            return;
        }
        di5.l lVar = this.f348206z;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " onActivityResult data == null ", null);
            ((w0) lVar).invoke(null);
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("result_data");
        if (bundleExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " onActivityResult bundle == null ", null);
            ((w0) lVar).invoke(null);
        } else {
            if (!kotlin.jvm.internal.o.b(bundleExtra.getString("go_next", ""), "gdpr_auth_location")) {
                com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " onActivityResult KNext not NEXT_GDPR_AUTH_LOCATION", null);
                ((w0) lVar).invoke(null);
                return;
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Activity context = getContext();
            ((g70.f) jVar).getClass();
            pp4.u.i(context, "android.permission.ACCESS_FINE_LOCATION", 64);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", " onRequestPermissionsResult requestCode requestCode " + i16 + " permissions " + ph5.z.Y(permissions, null, null, null, 0, null, c1.f347821d, 31, null) + " grantResults " + ph5.z.X(grantResults, null, null, null, 0, null, d1.f347864d, 31, null) + " requestClipPoiResult " + this.f348205y, null);
        if (i16 != 64) {
            return;
        }
        Integer numP = ph5.z.P(grantResults, 0);
        if (numP != null && numP.intValue() == 0) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new b1(this, null), 3, null);
            return;
        }
        e1 e1Var = new e1(this);
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "showDeniedAlert: ", null);
        tw4.e1.B(getContext(), getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.f46319sg), false, new m1(this, e1Var), new n1(e1Var));
    }
}
