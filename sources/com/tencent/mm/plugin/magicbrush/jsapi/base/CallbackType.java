package com.tencent.mm.plugin.magicbrush.jsapi.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType;", "Landroid/os/Parcelable;", "Event", "FinalCallback", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType$Event;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType$FinalCallback;", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class CallbackType implements Parcelable {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType$Event;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType;", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class Event extends CallbackType {
        public static final Parcelable.Creator<Event> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public final MBJsEventBase f139303d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(MBJsEventBase event) {
            super(null);
            o.g(event, "event");
            this.f139303d = event;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Event) && o.b(this.f139303d, ((Event) obj).f139303d);
        }

        public int hashCode() {
            return this.f139303d.hashCode();
        }

        public String toString() {
            return "Event(event=" + this.f139303d + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            o.g(out, "out");
            out.writeParcelable(this.f139303d, i16);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType$FinalCallback;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType;", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
    public static final /* data */ class FinalCallback extends CallbackType {
        public static final Parcelable.Creator<FinalCallback> CREATOR = new b();

        /* renamed from: d, reason: collision with root package name */
        public final IPCString f139304d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FinalCallback(IPCString callbackStr) {
            super(null);
            o.g(callbackStr, "callbackStr");
            this.f139304d = callbackStr;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FinalCallback) && o.b(this.f139304d, ((FinalCallback) obj).f139304d);
        }

        public int hashCode() {
            return this.f139304d.hashCode();
        }

        public String toString() {
            return "FinalCallback(callbackStr=" + this.f139304d + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i16) {
            o.g(out, "out");
            out.writeParcelable(this.f139304d, i16);
        }
    }

    public CallbackType(i iVar) {
    }
}
