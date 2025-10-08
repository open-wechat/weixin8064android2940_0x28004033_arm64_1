package com.tencent.kinda.framework.kindalite;

import com.tencent.kinda.gen.ITransmitKvData;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.j;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\b\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "", "()V", "toString", "", "JsPaySucceeded", "JsPaying", "JsRunning", "LiteAppDestroyed", "StartCancelled", "StartFailed", "StartRequested", "StopRequested", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsPaySucceeded;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsPaying;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsRunning;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$LiteAppDestroyed;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartCancelled;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartFailed;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartRequested;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent$StopRequested;", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class LiteEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsPaySucceeded;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsPaySucceeded extends LiteEvent {
        public static final JsPaySucceeded INSTANCE = new JsPaySucceeded();

        private JsPaySucceeded() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsPaying;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsPaying extends LiteEvent {
        public static final JsPaying INSTANCE = new JsPaying();

        private JsPaying() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$JsRunning;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class JsRunning extends LiteEvent {
        public static final JsRunning INSTANCE = new JsRunning();

        private JsRunning() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$LiteAppDestroyed;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LiteAppDestroyed extends LiteEvent {
        public static final LiteAppDestroyed INSTANCE = new LiteAppDestroyed();

        private LiteAppDestroyed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartCancelled;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StartCancelled extends LiteEvent {
        public static final StartCancelled INSTANCE = new StartCancelled();

        private StartCancelled() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartFailed;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StartFailed extends LiteEvent {
        public static final StartFailed INSTANCE = new StartFailed();

        private StartFailed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$StartRequested;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "url", "", "data", "Lcom/tencent/kinda/gen/ITransmitKvData;", "(Ljava/lang/String;Lcom/tencent/kinda/gen/ITransmitKvData;)V", "getData", "()Lcom/tencent/kinda/gen/ITransmitKvData;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class StartRequested extends LiteEvent {
        private final ITransmitKvData data;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartRequested(String url, ITransmitKvData iTransmitKvData) {
            super(null);
            o.g(url, "url");
            this.url = url;
            this.data = iTransmitKvData;
        }

        public static /* synthetic */ StartRequested copy$default(StartRequested startRequested, String str, ITransmitKvData iTransmitKvData, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                str = startRequested.url;
            }
            if ((i16 & 2) != 0) {
                iTransmitKvData = startRequested.data;
            }
            return startRequested.copy(str, iTransmitKvData);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final ITransmitKvData getData() {
            return this.data;
        }

        public final StartRequested copy(String url, ITransmitKvData data) {
            o.g(url, "url");
            return new StartRequested(url, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartRequested)) {
                return false;
            }
            StartRequested startRequested = (StartRequested) other;
            return o.b(this.url, startRequested.url) && o.b(this.data, startRequested.data);
        }

        public final ITransmitKvData getData() {
            return this.data;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            ITransmitKvData iTransmitKvData = this.data;
            return iHashCode + (iTransmitKvData == null ? 0 : iTransmitKvData.hashCode());
        }

        @Override // com.tencent.kinda.framework.kindalite.LiteEvent
        public String toString() {
            return "StartRequested(url=" + this.url + ", data=" + this.data + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEvent$StopRequested;", "Lcom/tencent/kinda/framework/kindalite/LiteEvent;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class StopRequested extends LiteEvent {
        public static final StopRequested INSTANCE = new StopRequested();

        private StopRequested() {
            super(null);
        }
    }

    private LiteEvent() {
    }

    public /* synthetic */ LiteEvent(i iVar) {
        this();
    }

    public String toString() {
        if (this instanceof StartRequested) {
            return "StartRequested(url=" + ((StartRequested) this).getUrl() + ')';
        }
        if (o.b(this, StopRequested.INSTANCE)) {
            return "StopRequested";
        }
        if (o.b(this, LiteAppDestroyed.INSTANCE)) {
            return "LiteAppDestroyed";
        }
        if (o.b(this, JsRunning.INSTANCE)) {
            return "JsRunning";
        }
        if (o.b(this, JsPaying.INSTANCE)) {
            return "JsPaying";
        }
        if (o.b(this, JsPaySucceeded.INSTANCE)) {
            return "JsPaySucceeded";
        }
        if (o.b(this, StartFailed.INSTANCE)) {
            return "StartFailed";
        }
        if (o.b(this, StartCancelled.INSTANCE)) {
            return "StartCancelled";
        }
        throw new j();
    }
}
