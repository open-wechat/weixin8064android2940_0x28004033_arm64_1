package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.tencent.mm.ui.v9;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public abstract class AppBrandProxyTransparentUIProcessTask implements Parcelable {

    /* renamed from: g, reason: collision with root package name */
    public static final Map f73949g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public static final Set f73950h = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public Context f73951d;

    /* renamed from: e, reason: collision with root package name */
    public final v9 f73952e = new p(this);

    /* renamed from: f, reason: collision with root package name */
    public final String f73953f = "" + Process.myPid() + "" + hashCode();

    public AppBrandProxyTransparentUIProcessTask() {
    }

    public final void a() {
        if (this.f73951d == null) {
            return;
        }
        Map map = f73949g;
        WeakReference weakReference = new WeakReference(this);
        String str = this.f73953f;
        ((ConcurrentHashMap) map).put(str, weakReference);
        Intent intent = new Intent();
        intent.setClass(this.f73951d, AppBrandProxyTransparentUI.class);
        intent.putExtra("task_object", this);
        intent.putExtra("task_class_name", getClass().getName());
        intent.putExtra("task_id", str);
        intent.putExtra("orientation", -1);
        ue.h.a(this.f73951d).j(intent, new q(this));
    }

    public void b(Parcel parcel) {
    }

    public void c() {
    }

    public abstract void d(Context context, r rVar);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }

    public AppBrandProxyTransparentUIProcessTask(Context context) {
        this.f73951d = context;
    }
}
