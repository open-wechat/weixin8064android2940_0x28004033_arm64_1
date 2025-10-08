package com.tencent.mm.plugin.appbrand.report;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import wq4.q07;

@com.tencent.mm.plugin.appbrand.ipc.s0
/* loaded from: classes8.dex */
final class AppBrandIDKeyBatchReport$IDKeyBatchReportTask extends MainProcessTask {
    public static final Parcelable.Creator<AppBrandIDKeyBatchReport$IDKeyBatchReportTask> CREATOR = new o();

    /* renamed from: f, reason: collision with root package name */
    public int f82691f;

    /* renamed from: g, reason: collision with root package name */
    public int f82692g;

    /* renamed from: h, reason: collision with root package name */
    public String f82693h;

    /* renamed from: i, reason: collision with root package name */
    public int f82694i;

    /* renamed from: m, reason: collision with root package name */
    public q07 f82695m;

    public AppBrandIDKeyBatchReport$IDKeyBatchReportTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f82691f = parcel.readInt();
        this.f82692g = parcel.readInt();
        this.f82693h = parcel.readString();
        this.f82694i = parcel.readInt();
        if (3 == this.f82691f) {
            try {
                q07 q07Var = new q07();
                this.f82695m = q07Var;
                q07Var.parseFrom(parcel.createByteArray());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandIDKeyBatchReport", "parse WxaAppRecord from parcel, e = %s", e16);
                this.f82695m = null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        int i16 = this.f82691f;
        if (1 == i16) {
            if (!x8.K0(this.f82693h) && rg0.j1.b().f345558p) {
                Pair pairX0 = ((q11.b) h9.Ma(q11.b.class)).x0("appId", this.f82693h, 5, this.f82694i);
                if (((Boolean) pairX0.first).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandIDKeyBatchReport", "report blocked by appid(%s) scene(%d) ", this.f82693h, Integer.valueOf(this.f82694i));
                    o11.f.INSTANCE.b(((Integer) pairX0.second).intValue(), TPPixelFormat.TP_PIX_FMT_MEDIACODEC);
                    return;
                }
            }
            t.a(0);
            t.b();
            return;
        }
        if (2 == i16) {
            t.e();
            return;
        }
        if (3 == i16) {
            q07 q07Var = this.f82695m;
            ReentrantReadWriteLock reentrantReadWriteLock = t.f83306a;
            if (q07Var == null) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).h(new s(q07Var), "MicroMsg.AppBrandIDKeyBatchReport");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f82691f);
        parcel.writeInt(this.f82692g);
        parcel.writeString(this.f82693h);
        parcel.writeInt(this.f82694i);
        if (3 == this.f82691f) {
            try {
                parcel.writeByteArray(this.f82695m.toByteArray());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandIDKeyBatchReport", "write WxaAppRecord to parcel, e = %s", e16);
            }
        }
    }

    public AppBrandIDKeyBatchReport$IDKeyBatchReportTask(Parcel parcel) {
        q(parcel);
    }
}
