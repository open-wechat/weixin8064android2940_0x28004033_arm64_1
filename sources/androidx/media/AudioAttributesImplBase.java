package androidx.media;

import java.util.Arrays;
import x51.f;

/* loaded from: classes11.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    public int f7372a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f7373b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f7374c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f7375d = -1;

    @Override // androidx.media.AudioAttributesImpl
    public int a() {
        int i16 = this.f7375d;
        return i16 != -1 ? i16 : AudioAttributesCompat.c(false, this.f7374c, this.f7372a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.f7373b != audioAttributesImplBase.f7373b) {
            return false;
        }
        int i16 = this.f7374c;
        int i17 = audioAttributesImplBase.f7374c;
        int iA = audioAttributesImplBase.a();
        if (iA == 6) {
            i17 |= 4;
        } else if (iA == 7) {
            i17 |= 1;
        }
        return i16 == (i17 & f.CTRL_INDEX) && this.f7372a == audioAttributesImplBase.f7372a && this.f7375d == audioAttributesImplBase.f7375d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7373b), Integer.valueOf(this.f7374c), Integer.valueOf(this.f7372a), Integer.valueOf(this.f7375d)});
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("AudioAttributesCompat:");
        if (this.f7375d != -1) {
            sb6.append(" stream=");
            sb6.append(this.f7375d);
            sb6.append(" derived");
        }
        sb6.append(" usage=");
        int i16 = this.f7372a;
        int i17 = AudioAttributesCompat.f7368b;
        switch (i16) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 15:
            default:
                str = "unknown usage " + i16;
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
        }
        sb6.append(str);
        sb6.append(" content=");
        sb6.append(this.f7373b);
        sb6.append(" flags=0x");
        sb6.append(Integer.toHexString(this.f7374c).toUpperCase());
        return sb6.toString();
    }
}
