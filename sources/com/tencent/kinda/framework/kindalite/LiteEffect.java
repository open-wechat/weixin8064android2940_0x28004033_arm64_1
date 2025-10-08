package com.tencent.kinda.framework.kindalite;

import com.tencent.kinda.gen.ITransmitKvData;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.j;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0006\u0005\u0006\u0007\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\u0006\u000b\f\r\u000e\u000f\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "", "()V", "toString", "", "InvokeOnLiteAppPaySucceed", "InvokeOnLiteAppPaying", "InvokeOnLiteAppRunning", "InvokeOnLiteAppStopped", "PublishStop", "StartLiteApp", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppPaySucceed;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppPaying;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppRunning;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppStopped;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$PublishStop;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect$StartLiteApp;", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class LiteEffect {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppPaySucceed;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvokeOnLiteAppPaySucceed extends LiteEffect {
        public static final InvokeOnLiteAppPaySucceed INSTANCE = new InvokeOnLiteAppPaySucceed();

        private InvokeOnLiteAppPaySucceed() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppPaying;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvokeOnLiteAppPaying extends LiteEffect {
        public static final InvokeOnLiteAppPaying INSTANCE = new InvokeOnLiteAppPaying();

        private InvokeOnLiteAppPaying() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppRunning;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvokeOnLiteAppRunning extends LiteEffect {
        public static final InvokeOnLiteAppRunning INSTANCE = new InvokeOnLiteAppRunning();

        private InvokeOnLiteAppRunning() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$InvokeOnLiteAppStopped;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class InvokeOnLiteAppStopped extends LiteEffect {
        public static final InvokeOnLiteAppStopped INSTANCE = new InvokeOnLiteAppStopped();

        private InvokeOnLiteAppStopped() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$PublishStop;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "()V", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PublishStop extends LiteEffect {
        public static final PublishStop INSTANCE = new PublishStop();

        private PublishStop() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/kinda/framework/kindalite/LiteEffect$StartLiteApp;", "Lcom/tencent/kinda/framework/kindalite/LiteEffect;", "url", "", "data", "Lcom/tencent/kinda/gen/ITransmitKvData;", "(Ljava/lang/String;Lcom/tencent/kinda/gen/ITransmitKvData;)V", "getData", "()Lcom/tencent/kinda/gen/ITransmitKvData;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class StartLiteApp extends LiteEffect {
        private final ITransmitKvData data;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartLiteApp(String url, ITransmitKvData iTransmitKvData) {
            super(null);
            o.g(url, "url");
            this.url = url;
            this.data = iTransmitKvData;
        }

        public static /* synthetic */ StartLiteApp copy$default(StartLiteApp startLiteApp, String str, ITransmitKvData iTransmitKvData, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                str = startLiteApp.url;
            }
            if ((i16 & 2) != 0) {
                iTransmitKvData = startLiteApp.data;
            }
            return startLiteApp.copy(str, iTransmitKvData);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final ITransmitKvData getData() {
            return this.data;
        }

        public final StartLiteApp copy(String url, ITransmitKvData data) {
            o.g(url, "url");
            return new StartLiteApp(url, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StartLiteApp)) {
                return false;
            }
            StartLiteApp startLiteApp = (StartLiteApp) other;
            return o.b(this.url, startLiteApp.url) && o.b(this.data, startLiteApp.data);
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

        @Override // com.tencent.kinda.framework.kindalite.LiteEffect
        public String toString() {
            return "StartLiteApp(url=" + this.url + ", data=" + this.data + ')';
        }
    }

    private LiteEffect() {
    }

    public /* synthetic */ LiteEffect(i iVar) {
        this();
    }

    public String toString() {
        if (this instanceof StartLiteApp) {
            return "StartLiteApp(url=" + ((StartLiteApp) this).getUrl() + ')';
        }
        if (o.b(this, PublishStop.INSTANCE)) {
            return "PublishStop";
        }
        if (o.b(this, InvokeOnLiteAppStopped.INSTANCE)) {
            return "InvokeOnLiteAppStopped";
        }
        if (o.b(this, InvokeOnLiteAppRunning.INSTANCE)) {
            return "InvokeOnLiteAppRunning";
        }
        if (o.b(this, InvokeOnLiteAppPaying.INSTANCE)) {
            return "InvokeOnLiteAppPaying";
        }
        if (o.b(this, InvokeOnLiteAppPaySucceed.INSTANCE)) {
            return "InvokeOnLiteAppPaySucceed";
        }
        throw new j();
    }
}
