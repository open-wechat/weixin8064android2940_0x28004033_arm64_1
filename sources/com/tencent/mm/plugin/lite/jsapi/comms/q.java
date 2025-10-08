package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes.dex */
public class q implements pp4.b0 {

    /* renamed from: a */
    public final /* synthetic */ Activity f135144a;

    /* renamed from: b */
    public final /* synthetic */ Intent f135145b;

    /* renamed from: c */
    public final /* synthetic */ s f135146c;

    public q(s sVar, Activity activity, Intent intent) {
        this.f135146c = sVar;
        this.f135144a = activity;
        this.f135145b = intent;
    }

    @Override // pp4.b0
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException {
        s sVar = this.f135146c;
        if (i16 != 64) {
            sVar.f134947f.a("wrong request code");
            return;
        }
        if (strArr.length != 1 || !strArr[0].equals("android.permission.ACCESS_FINE_LOCATION")) {
            sVar.f134947f.a("wrong permission");
            return;
        }
        if (iArr.length != 1) {
            sVar.f134947f.a("wrong grant results");
            return;
        }
        int i17 = iArr[0];
        final Activity activity = this.f135144a;
        if (i17 != 0) {
            sVar.f134947f.a("permission not granted");
            tw4.e1.B(activity, activity.getString(R.string.mta), activity.getString(R.string.mt_), activity.getString(R.string.mbp), activity.getString(R.string.mbl), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.lite.jsapi.comms.q$$a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i18) {
                    dialogInterface.dismiss();
                    ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                    pp4.u.g(activity);
                }
            }, new q$$b());
        } else {
            sVar.getClass();
            ue.h.a(activity).f(new r(sVar));
            oq4.l.n(activity, oa.b.LOCATION, ".ui.RedirectUI", this.f135145b, sVar.f135164g);
        }
    }
}
