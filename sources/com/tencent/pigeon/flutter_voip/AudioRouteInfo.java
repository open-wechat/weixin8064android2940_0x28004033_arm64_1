package com.tencent.pigeon.flutter_voip;

import com.tencent.pigeon.flutter_voip.AudioDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AudioRouteInfo;", "", "deviceType", "Lcom/tencent/pigeon/flutter_voip/AudioDevice;", "deviceName", "", "(Lcom/tencent/pigeon/flutter_voip/AudioDevice;Ljava/lang/String;)V", "getDeviceName", "()Ljava/lang/String;", "getDeviceType", "()Lcom/tencent/pigeon/flutter_voip/AudioDevice;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class AudioRouteInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String deviceName;
    private final AudioDevice deviceType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AudioRouteInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/AudioRouteInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final AudioRouteInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            AudioDevice.Companion companion = AudioDevice.INSTANCE;
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            AudioDevice audioDeviceOfRaw = companion.ofRaw(((Integer) obj).intValue());
            o.d(audioDeviceOfRaw);
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            return new AudioRouteInfo(audioDeviceOfRaw, (String) obj2);
        }
    }

    public AudioRouteInfo(AudioDevice deviceType, String deviceName) {
        o.g(deviceType, "deviceType");
        o.g(deviceName, "deviceName");
        this.deviceType = deviceType;
        this.deviceName = deviceName;
    }

    public static /* synthetic */ AudioRouteInfo copy$default(AudioRouteInfo audioRouteInfo, AudioDevice audioDevice, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            audioDevice = audioRouteInfo.deviceType;
        }
        if ((i16 & 2) != 0) {
            str = audioRouteInfo.deviceName;
        }
        return audioRouteInfo.copy(audioDevice, str);
    }

    /* renamed from: component1, reason: from getter */
    public final AudioDevice getDeviceType() {
        return this.deviceType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final AudioRouteInfo copy(AudioDevice deviceType, String deviceName) {
        o.g(deviceType, "deviceType");
        o.g(deviceName, "deviceName");
        return new AudioRouteInfo(deviceType, deviceName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioRouteInfo)) {
            return false;
        }
        AudioRouteInfo audioRouteInfo = (AudioRouteInfo) other;
        return this.deviceType == audioRouteInfo.deviceType && o.b(this.deviceName, audioRouteInfo.deviceName);
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final AudioDevice getDeviceType() {
        return this.deviceType;
    }

    public int hashCode() {
        return (this.deviceType.hashCode() * 31) + this.deviceName.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Integer.valueOf(this.deviceType.getRaw()), this.deviceName);
    }

    public String toString() {
        return "AudioRouteInfo(deviceType=" + this.deviceType + ", deviceName=" + this.deviceName + ')';
    }
}
