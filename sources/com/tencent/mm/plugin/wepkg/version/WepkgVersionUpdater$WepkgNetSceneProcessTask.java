package com.tencent.mm.plugin.wepkg.version;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask;
import com.tencent.mm.plugin.wepkg.utils.k;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.f00;
import wq4.g00;
import wq4.m10;

/* loaded from: classes6.dex */
final class WepkgVersionUpdater$WepkgNetSceneProcessTask extends BaseWepkgProcessTask {
    public static final Parcelable.Creator<WepkgVersionUpdater$WepkgNetSceneProcessTask> CREATOR = new d();

    /* renamed from: h, reason: collision with root package name */
    public List f178288h;

    /* renamed from: i, reason: collision with root package name */
    public int f178289i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f178290m;

    public static class WepkgCheckReq implements Parcelable {
        public static final Parcelable.Creator<WepkgCheckReq> CREATOR = new e();

        /* renamed from: d, reason: collision with root package name */
        public String f178291d;

        /* renamed from: e, reason: collision with root package name */
        public String f178292e;

        /* renamed from: f, reason: collision with root package name */
        public int f178293f;

        public WepkgCheckReq(a aVar) {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f178291d);
            parcel.writeString(this.f178292e);
            parcel.writeInt(this.f178293f);
        }

        public WepkgCheckReq(Parcel parcel, a aVar) {
            this.f178291d = parcel.readString();
            this.f178292e = parcel.readString();
            this.f178293f = parcel.readInt();
        }
    }

    public /* synthetic */ WepkgVersionUpdater$WepkgNetSceneProcessTask(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (x8.L0(this.f178288h)) {
            return;
        }
        l lVar = new l();
        lVar.f66577d = 1313;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmgame-bin/checkwepkgversion";
        f00 f00Var = new f00();
        Iterator it = ((ArrayList) this.f178288h).iterator();
        while (it.hasNext()) {
            WepkgCheckReq wepkgCheckReq = (WepkgCheckReq) it.next();
            m10 m10Var = new m10();
            m10Var.f404582d = wepkgCheckReq.f178291d;
            m10Var.f404583e = wepkgCheckReq.f178292e;
            m10Var.f404584f = wepkgCheckReq.f178293f;
            f00Var.f398682d.add(m10Var);
        }
        lVar.f66574a = f00Var;
        lVar.f66575b = new g00();
        g0.INSTANCE.idkeyStat(859L, 15L, 1L, false);
        k.c(lVar.a(), new c(this));
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void x(Parcel parcel) {
        if (this.f178288h == null) {
            this.f178288h = new ArrayList();
        }
        parcel.readList(this.f178288h, WepkgCheckReq.class.getClassLoader());
        this.f178289i = parcel.readInt();
        this.f178290m = parcel.readByte() != 0;
    }

    @Override // com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask
    public void y(Parcel parcel, int i16) {
        parcel.writeList(this.f178288h);
        parcel.writeInt(this.f178289i);
        parcel.writeByte(this.f178290m ? (byte) 1 : (byte) 0);
    }

    public WepkgVersionUpdater$WepkgNetSceneProcessTask() {
        this.f178288h = new ArrayList();
    }

    private WepkgVersionUpdater$WepkgNetSceneProcessTask(Parcel parcel) {
        q(parcel);
    }
}
