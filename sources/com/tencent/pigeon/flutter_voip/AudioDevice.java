package com.tencent.pigeon.flutter_voip;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AudioDevice;", "", ShareConstants.DEXMODE_RAW, "", "(Ljava/lang/String;II)V", "getRaw", "()I", "SPEAKER", "EARPIECE", "HEADSET", "BLUETOOTH", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AudioDevice {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AudioDevice[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int raw;
    public static final AudioDevice SPEAKER = new AudioDevice("SPEAKER", 0, 0);
    public static final AudioDevice EARPIECE = new AudioDevice("EARPIECE", 1, 1);
    public static final AudioDevice HEADSET = new AudioDevice("HEADSET", 2, 2);
    public static final AudioDevice BLUETOOTH = new AudioDevice("BLUETOOTH", 3, 3);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/AudioDevice$Companion;", "", "()V", "ofRaw", "Lcom/tencent/pigeon/flutter_voip/AudioDevice;", ShareConstants.DEXMODE_RAW, "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final AudioDevice ofRaw(int raw) {
            for (AudioDevice audioDevice : AudioDevice.values()) {
                if (audioDevice.getRaw() == raw) {
                    return audioDevice;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ AudioDevice[] $values() {
        return new AudioDevice[]{SPEAKER, EARPIECE, HEADSET, BLUETOOTH};
    }

    static {
        AudioDevice[] audioDeviceArr$values = $values();
        $VALUES = audioDeviceArr$values;
        $ENTRIES = b.a(audioDeviceArr$values);
        INSTANCE = new Companion(null);
    }

    private AudioDevice(String str, int i16, int i17) {
        this.raw = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static AudioDevice valueOf(String str) {
        return (AudioDevice) Enum.valueOf(AudioDevice.class, str);
    }

    public static AudioDevice[] values() {
        return (AudioDevice[]) $VALUES.clone();
    }

    public final int getRaw() {
        return this.raw;
    }
}
