package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import rd5.t0;

/* loaded from: classes8.dex */
public class w implements j {

    /* renamed from: j */
    public static final SparseArray f82571j = new SparseArray();

    /* renamed from: a */
    public k0 f82572a;

    /* renamed from: b */
    public v f82573b;

    /* renamed from: c */
    public v f82574c;

    /* renamed from: e */
    public final WeakReference f82576e;

    /* renamed from: h */
    public int f82579h;

    /* renamed from: d */
    public boolean f82575d = false;

    /* renamed from: f */
    public ContentObserver f82577f = null;

    /* renamed from: g */
    public nb1.m f82578g = null;

    /* renamed from: i */
    public b0 f82580i = null;

    public w(Activity activity) {
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "AppBrandDeviceOrientationHandler construct", null);
        this.f82579h = activity.getResources().getConfiguration().orientation;
        this.f82576e = new WeakReference(activity);
        boolean zF = f();
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "getCurrentOrientation", null);
        activity.setRequestedOrientation(h(this.f82579h, zF).f309630d);
    }

    public static w c(Activity activity) {
        w wVar;
        SparseArray sparseArray = f82571j;
        synchronized (sparseArray) {
            wVar = (w) sparseArray.get(activity.hashCode());
            if (wVar == null) {
                wVar = new w(activity);
                sparseArray.put(activity.hashCode(), wVar);
            }
        }
        return wVar;
    }

    public static boolean f() {
        int i16 = Settings.System.getInt(a3.f181960a.getContentResolver(), "accelerometer_rotation", 0);
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "hy: systenm orientation %d", Integer.valueOf(i16));
        return i16 != 1;
    }

    @Override // nb1.n
    public nb1.m a() {
        boolean zF = f();
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "getCurrentOrientation", null);
        return h(this.f82579h, zF);
    }

    @Override // nb1.n
    public void b(nb1.m mVar, nb1.l lVar) {
        v vVar;
        Activity activity = (Activity) this.f82576e.get();
        boolean zF = f();
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "getCurrentOrientation", null);
        nb1.m mVarH = h(this.f82579h, zF);
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "requestDeviceOrientation reqOrientation = [%s], listener = [%s] currentOrientation = [%s], latestOrientation = [%s]", mVar, lVar, mVarH, this.f82578g);
        if (activity == null) {
            m2.n("MicroMsg.AppBrandDeviceOrientationHandler", new RuntimeException(), "No Activity found when request device orientation", new Object[0]);
            if (lVar != null) {
                lVar.a(mVarH, false);
            }
            synchronized (this) {
                this.f82578g = mVar;
            }
            return;
        }
        if (mVar == null) {
            m2.s("MicroMsg.AppBrandDeviceOrientationHandler", "requestDeviceOrientation null", null);
            if (lVar != null) {
                lVar.a(mVarH, false);
            }
            synchronized (this) {
                this.f82578g = null;
            }
            return;
        }
        if (activity.isInMultiWindowMode()) {
            m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "requestDeviceOrientation, activity[%s] isInMultiWindowMode, req[%s], callback fail", activity.getLocalClassName(), mVar);
            d();
            activity.setRequestedOrientation(mVar.f309630d);
            if (lVar != null) {
                lVar.a(mVarH, mVarH == mVar);
                return;
            }
            return;
        }
        if (mVar == mVarH && this.f82578g != nb1.m.UNSPECIFIED) {
            m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "requestDeviceOrientation currentOrientation hit. [%s]", mVar);
            synchronized (this) {
                this.f82573b = null;
            }
            if (lVar != null) {
                lVar.a(mVar, true);
            }
            this.f82578g = mVar;
            d();
            activity.setRequestedOrientation(mVar.f309630d);
            return;
        }
        synchronized (this) {
            if (this.f82575d) {
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "requestDeviceOrientation mFinished = true", null);
                this.f82578g = mVar;
                return;
            }
            if (this.f82573b == null) {
                v vVar2 = new v(mVar, lVar, null);
                this.f82573b = vVar2;
                i(vVar2);
                vVar = null;
            } else {
                vVar = this.f82574c;
                if (vVar == null) {
                    vVar = null;
                }
                this.f82574c = new v(mVar, lVar, null);
            }
            this.f82578g = mVar;
            if (vVar != null) {
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "dismissRequest not null", null);
                nb1.l lVar2 = vVar.f82570b;
                if (lVar2 == null) {
                    return;
                }
                lVar2.a(mVarH, false);
            }
        }
    }

    public final void d() {
        b0 b0Var = this.f82580i;
        if (b0Var != null) {
            b0Var.getClass();
            m2.j("MicroMsg.AppBrandDeviceOrientationRetrier", "cancelTickTok", null);
            ((t0) t0.f344539d).B(new z(b0Var));
            this.f82580i = null;
        }
    }

    public final void e(nb1.m mVar, List list) {
        v vVar = this.f82574c;
        if (mVar == vVar.f82569a) {
            nb1.l lVar = vVar.f82570b;
            if (lVar != null) {
                list.add(new u(lVar, mVar, true, "PendingRequest.Listener orientation equal direct", null));
            }
            this.f82574c = null;
            return;
        }
        if (((Activity) this.f82576e.get()) != null) {
            v vVar2 = this.f82574c;
            this.f82573b = vVar2;
            this.f82574c = null;
            i(vVar2);
            return;
        }
        m2.e("MicroMsg.AppBrandDeviceOrientationHandler", "No Activity when handle pending request", null);
        nb1.l lVar2 = this.f82574c.f82570b;
        if (lVar2 != null) {
            list.add(new u(lVar2, mVar, false, "PendingRequest.Listener activity == null", null));
        }
    }

    public final void g(nb1.m mVar) {
        Activity activity = (Activity) this.f82576e.get();
        if (activity == null || mVar == null) {
            RuntimeException runtimeException = new RuntimeException();
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(activity == null);
            objArr[1] = Boolean.valueOf(mVar == null);
            m2.n("MicroMsg.AppBrandDeviceOrientationHandler", runtimeException, "onConfigurationChanged activity[isNull ? %b] newConfig[isNull ? %b]", objArr);
        }
        LinkedList<u> linkedList = new LinkedList();
        synchronized (this) {
            if (this.f82575d) {
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "onConfigurationChanged Finished = true", null);
                return;
            }
            if (this.f82573b == null) {
                return;
            }
            Object[] objArr2 = new Object[1];
            objArr2[0] = mVar == null ? "null" : mVar.name();
            m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "AppBrandDeviceOrientationConfig.onConfigurationChanged [%s]", objArr2);
            v vVar = this.f82573b;
            nb1.l lVar = vVar.f82570b;
            if (lVar != null) {
                linkedList.add(new u(lVar, mVar, mVar != null && mVar.a(vVar.f82569a), "CurrentRequest.listener result received", null));
            }
            this.f82573b = null;
            if (this.f82574c != null) {
                e(mVar, linkedList);
            }
            for (u uVar : linkedList) {
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "Notify Listener[%s]", uVar.f82568d);
                nb1.l lVar2 = uVar.f82565a;
                if (lVar2 == null) {
                    m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "PendingNotify: Listener is null when execute.", null);
                } else {
                    lVar2.a(uVar.f82566b, uVar.f82567c);
                }
            }
        }
    }

    public final nb1.m h(int i16, boolean z16) {
        nb1.m mVar;
        if (i16 != 2) {
            if (i16 == 1) {
                return nb1.m.PORTRAIT;
            }
            m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "parseConfiguration configuration == %d", Integer.valueOf(i16));
            return null;
        }
        if (z16) {
            return nb1.m.LANDSCAPE_LOCKED;
        }
        synchronized (this) {
            mVar = this.f82578g;
        }
        if (mVar != null) {
            int iOrdinal = mVar.ordinal();
            if (iOrdinal == 4) {
                return nb1.m.LANDSCAPE_LEFT;
            }
            if (iOrdinal == 5) {
                return nb1.m.LANDSCAPE_RIGHT;
            }
        }
        return nb1.m.LANDSCAPE_SENSOR;
    }

    public final void i(v vVar) {
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "AppBrandDeviceOrientationConfig.requestDeviceOrientationImpl setRequestOrientation [%s]", vVar);
        Activity activity = (Activity) this.f82576e.get();
        if (activity == null) {
            m2.s("MicroMsg.AppBrandDeviceOrientationHandler", "hy: ui already released!", null);
            nb1.l lVar = vVar.f82570b;
            if (lVar != null) {
                lVar.a(vVar.f82569a, false);
                return;
            }
            return;
        }
        activity.setRequestedOrientation(vVar.f82569a.f309630d);
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "current orientation=" + this.f82579h + "  request orientation=" + vVar.f82569a, null);
        int i16 = this.f82579h;
        nb1.m mVar = vVar.f82569a;
        if ((i16 == 2 && (mVar.a(nb1.m.LANDSCAPE_SENSOR) || mVar.a(nb1.m.LANDSCAPE_LEFT) || mVar.a(nb1.m.LANDSCAPE_RIGHT))) || (this.f82579h == 1 && mVar.a(nb1.m.PORTRAIT)) || this.f82579h == 0 || mVar == nb1.m.UNSPECIFIED) {
            g(vVar.f82569a);
            return;
        }
        if (this.f82580i == null) {
            this.f82580i = new b0();
        }
        b0 b0Var = this.f82580i;
        t tVar = new t(this, vVar, activity);
        b0Var.getClass();
        ((t0) t0.f344539d).B(new y(b0Var, tVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onConfigurationChanged(Configuration configuration) {
        d();
        this.f82579h = configuration.orientation;
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "onConfigurationChanged  " + this.f82579h, null);
        g(h(this.f82579h, f()));
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onPause() {
        if (this.f82577f != null) {
            try {
                a3.f181960a.getContentResolver().unregisterContentObserver(this.f82577f);
            } catch (Throwable th6) {
                m2.n("MicroMsg.AppBrandDeviceOrientationHandler", th6, "unregisterContentObserver", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void onResume() {
        nb1.m mVar;
        synchronized (this) {
            mVar = this.f82578g;
        }
        b(mVar, null);
        ContentResolver contentResolver = a3.f181960a.getApplicationContext().getContentResolver();
        Uri uriFor = Settings.System.getUriFor("accelerometer_rotation");
        s sVar = new s(this, new Handler());
        this.f82577f = sVar;
        try {
            contentResolver.registerContentObserver(uriFor, false, sVar);
        } catch (Throwable th6) {
            m2.n("MicroMsg.AppBrandDeviceOrientationHandler", th6, "registerContentObserver [Settings.System.ACCELEROMETER_ROTATION] ", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.platform.window.activity.j
    public void release() {
        m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "release", null);
        SparseArray sparseArray = f82571j;
        synchronized (sparseArray) {
            int iIndexOfValue = sparseArray.indexOfValue(this);
            if (iIndexOfValue >= 0) {
                sparseArray.removeAt(iIndexOfValue);
            }
        }
        synchronized (this) {
            v vVar = this.f82573b;
            if (vVar == null && this.f82574c == null) {
                m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "Every request is executed well", null);
                return;
            }
            m2.j("MicroMsg.AppBrandDeviceOrientationHandler", "Still has request not executed current[%s] pending[%s]", vVar, this.f82574c);
            this.f82573b = null;
            this.f82574c = null;
            this.f82575d = true;
        }
    }
}
