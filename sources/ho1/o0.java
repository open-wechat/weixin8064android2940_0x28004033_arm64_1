package ho1;

import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263707d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f263707d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f263707d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f263707d = m0Var;
                }
            }
        }
        return (m0) m0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n0.f263701a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, Integer.valueOf(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP)) || Objects.equals(obj, 109) || Objects.equals(obj, 150) || Objects.equals(obj, 128);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m0.class.getName());
    }
}
