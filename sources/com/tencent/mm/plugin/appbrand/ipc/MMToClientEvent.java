package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class MMToClientEvent extends MainProcessTask {

    /* renamed from: f */
    public int f73967f;

    /* renamed from: g */
    public String f73968g;

    /* renamed from: h */
    public int f73969h;

    /* renamed from: i */
    public String f73970i;

    /* renamed from: m */
    public com.tencent.mm.plugin.appbrand.jsapi.l f73971m;

    /* renamed from: n */
    public int f73972n;

    /* renamed from: o */
    public String f73973o;

    /* renamed from: p */
    public Object f73974p;

    /* renamed from: q */
    public static final HashMap f73965q = new HashMap();

    /* renamed from: r */
    public static final zc1.a0 f73966r = new zc1.a0();
    public static final Parcelable.Creator<MMToClientEvent> CREATOR = new f0();

    public /* synthetic */ MMToClientEvent(Parcel parcel, e0 e0Var) {
        this(parcel);
    }

    public static void A(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        MMToClientEvent mMToClientEvent = new MMToClientEvent();
        f73965q.put(str, mMToClientEvent);
        mMToClientEvent.f73967f = 1;
        mMToClientEvent.f73968g = str;
        mMToClientEvent.d();
    }

    public static void B(String str, i0 i0Var) {
        if (i0Var != null) {
            f73966r.e(str, i0Var);
        }
    }

    public static void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (lVar == null) {
            return;
        }
        D(lVar.getAppId());
    }

    public static void D(String str) {
        MMToClientEvent mMToClientEvent;
        if (TextUtils.isEmpty(str) || (mMToClientEvent = (MMToClientEvent) f73965q.remove(str)) == null) {
            return;
        }
        f73966r.f(str);
        mMToClientEvent.f73967f = 2;
        mMToClientEvent.f73968g = str;
        mMToClientEvent.f73971m = null;
        if (a3.p()) {
            try {
                mMToClientEvent.e();
            } catch (SecurityException e16) {
                m2.e("MicroMsg.MMToClientEvent", "unregisterToMM(%s) get exception:%s", str, e16);
            }
        }
    }

    public static void x(String str, i0 i0Var) {
        if (i0Var != null) {
            f73966r.d(str, i0Var);
        }
    }

    public static boolean y(String str) {
        return (TextUtils.isEmpty(str) || f73965q.get(str) == null) ? false : true;
    }

    public static void z(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (lVar == null) {
            return;
        }
        MMToClientEvent mMToClientEvent = new MMToClientEvent();
        f73965q.put(lVar.getAppId(), mMToClientEvent);
        mMToClientEvent.f73967f = 1;
        mMToClientEvent.f73968g = lVar.getAppId();
        mMToClientEvent.f73971m = lVar;
        mMToClientEvent.d();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        String string;
        this.f73967f = parcel.readInt();
        this.f73968g = parcel.readString();
        this.f73969h = parcel.readInt();
        this.f73970i = parcel.readString();
        this.f73972n = parcel.readInt();
        try {
            string = parcel.readString();
            this.f73973o = string;
        } catch (ClassNotFoundException unused) {
        }
        Class<?> cls = !x8.K0(string) ? Class.forName(this.f73973o) : null;
        if (cls == null) {
            parcel.readParcelable(null);
        } else {
            this.f73974p = parcel.readParcelable(cls.getClassLoader());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        String str;
        Object obj;
        int i16 = this.f73967f;
        if (i16 == 3) {
            if (this.f73971m == null) {
                return;
            }
            g0 g0Var = new g0();
            HashMap map = new HashMap();
            map.put("type", Integer.valueOf(this.f73969h));
            map.put("data", this.f73970i);
            g0Var.u(this.f73971m);
            g0Var.t(map);
            g0Var.m();
            return;
        }
        if (i16 != 4) {
            if (i16 != 5 || (str = this.f73968g) == null || (obj = this.f73974p) == null) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new e0(this, str, obj), "MicroMsg.MMToClientEvent");
            return;
        }
        h0 h0Var = new h0();
        HashMap map2 = new HashMap();
        map2.put("count", Integer.valueOf(this.f73972n));
        map2.put("data", this.f73970i);
        h0Var.u(this.f73971m);
        h0Var.t(map2);
        h0Var.m();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16 = this.f73967f;
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            HashMap map = j0.f74000a;
            m2.j("MicroMsg.MMToClientEventCenter", "unregister MMToClientEvent.appId:%s", this.f73968g);
            HashMap map2 = j0.f74000a;
            synchronized (map2) {
                map2.remove(this.f73968g);
            }
            return;
        }
        HashMap map3 = j0.f74000a;
        m2.j("MicroMsg.MMToClientEventCenter", "register MMToClientEvent.appId:%s, MMToClientEvent.hash:%d", this.f73968g, Integer.valueOf(hashCode()));
        if (this.f73968g == null) {
            m2.e("MicroMsg.MMToClientEventCenter", "register MMToClientEvent.appId is null!!!", null);
            return;
        }
        HashMap map4 = j0.f74000a;
        synchronized (map4) {
            if (map4.get(this.f73968g) == null) {
                map4.put(this.f73968g, this);
            } else {
                map4.remove(this.f73968g);
                map4.put(this.f73968g, this);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f73967f);
        parcel.writeString(this.f73968g);
        parcel.writeInt(this.f73969h);
        parcel.writeString(this.f73970i);
        parcel.writeInt(this.f73972n);
        parcel.writeString(this.f73973o);
        parcel.writeParcelable((Parcelable) this.f73974p, i16);
    }

    private MMToClientEvent() {
    }

    private MMToClientEvent(Parcel parcel) {
        q(parcel);
    }
}
