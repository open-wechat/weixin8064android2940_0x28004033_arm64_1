package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.event.IEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "Landroid/os/Parcelable;", "UpdateResult", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class NotifyWxaCommLibUpdatedEvent extends IEvent implements Parcelable {
    public static final Parcelable.Creator<NotifyWxaCommLibUpdatedEvent> CREATOR = new q4();

    /* renamed from: g, reason: collision with root package name */
    public final UpdateResult f71013g;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult;", "Landroid/os/Parcelable;", "Failed", "Succeed", "Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult$Failed;", "Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult$Succeed;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    public static abstract class UpdateResult implements Parcelable {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult$Failed;", "Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
        public static final class Failed extends UpdateResult {
            public static final Parcelable.Creator<Failed> CREATOR = new r4();

            public Failed() {
                super(null);
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel out, int i16) {
                kotlin.jvm.internal.o.g(out, "out");
                out.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult$Succeed;", "Lcom/tencent/mm/plugin/appbrand/appcache/NotifyWxaCommLibUpdatedEvent$UpdateResult;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
        public static final class Succeed extends UpdateResult {
            public static final Parcelable.Creator<Succeed> CREATOR = new s4();

            /* renamed from: d, reason: collision with root package name */
            public final ICommLibReader f71014d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Succeed(ICommLibReader reader) {
                super(null);
                kotlin.jvm.internal.o.g(reader, "reader");
                this.f71014d = reader;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel out, int i16) {
                kotlin.jvm.internal.o.g(out, "out");
                out.writeParcelable(this.f71014d, i16);
            }
        }

        public UpdateResult(kotlin.jvm.internal.i iVar) {
        }
    }

    public NotifyWxaCommLibUpdatedEvent(UpdateResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f71013g = result;
    }

    public static final void f(NotifyWxaCommLibUpdatedEvent notifyWxaCommLibUpdatedEvent) {
        notifyWxaCommLibUpdatedEvent.e();
        String[] strArr = rg0.j1.f345510l;
        for (int i16 = 0; i16 < 5; i16++) {
            String str = com.tencent.mm.sdk.platformtools.a3.f181961b + strArr[i16];
            if (com.tencent.mm.sdk.platformtools.a3.r(str)) {
                com.tencent.mm.ipcinvoker.f.a(str, notifyWxaCommLibUpdatedEvent, t4.f71563d, null);
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeParcelable(this.f71013g, i16);
    }
}
