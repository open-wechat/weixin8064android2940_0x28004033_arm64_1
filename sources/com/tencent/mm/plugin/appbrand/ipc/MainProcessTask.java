package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.a3;

@Deprecated
/* loaded from: classes13.dex */
public abstract class MainProcessTask implements Parcelable {

    /* renamed from: d */
    public final q0 f73975d = new q0(null);

    /* renamed from: e */
    public final n0 f73976e = new n0(this, null);

    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        public /* synthetic */ a(k0 k0Var) {
            this();
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            MainProcessTask mainProcessTask = (MainProcessTask) obj;
            MainProcessTask.b(mainProcessTask, new o0(this, rVar, mainProcessTask));
            ((rd5.t0) rd5.t0.f344539d).h(new p0(this, mainProcessTask), "MicroMsg.AppBrand.MainProcessTask");
        }
    }

    @ve0.a
    public static class b extends a implements com.tencent.mm.ipcinvoker.i<MainProcessTask, Parcelable> {
        private b() {
            super();
        }
    }

    public static class c implements com.tencent.mm.ipcinvoker.k0 {
        private c() {
        }

        @Override // com.tencent.mm.ipcinvoker.k0
        public Object invoke(Object obj) {
            MainProcessTask mainProcessTask = (MainProcessTask) obj;
            mainProcessTask.w();
            return mainProcessTask;
        }
    }

    public static void a(Parcelable parcelable, MainProcessTask mainProcessTask) {
        if (parcelable == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        mainProcessTask.q(parcelObtain);
        parcelObtain.recycle();
    }

    public static void b(MainProcessTask mainProcessTask, Runnable runnable) {
        mainProcessTask.f73975d.f74020a = runnable;
    }

    public final boolean c() {
        Runnable runnable = this.f73975d.f74020a;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    public final void d() {
        if (g()) {
            com.tencent.mm.ipcinvoker.d0.e(a3.f181961b, this, b.class, null, "MicroMsg.AppBrand.MainProcessTask");
        } else {
            com.tencent.mm.ipcinvoker.d0.e(a3.f181961b, this, a.class, this.f73976e.f74010a, "MicroMsg.AppBrand.MainProcessTask");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean e() {
        Parcelable parcelableF;
        if (!com.tencent.mm.ipcinvoker.d0.g(a3.f181961b) || (parcelableF = com.tencent.mm.ipcinvoker.d0.f(a3.f181961b, this, c.class)) == null) {
            return false;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelableF.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        q(parcelObtain);
        parcelObtain.recycle();
        v();
        return true;
    }

    public final boolean g() {
        return af0.a.a(getClass(), s0.class);
    }

    @Deprecated
    public final void p() {
    }

    public void q(Parcel parcel) {
    }

    @Deprecated
    public final void r() {
        this.f73976e.f74010a.f74021d = null;
    }

    public void v() {
    }

    public abstract void w();

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
    }
}
