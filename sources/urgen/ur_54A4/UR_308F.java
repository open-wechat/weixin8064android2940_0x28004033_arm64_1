package urgen.ur_54A4;

import com.tencent.unit_rc.BaseObjectDef;
import kotlin.Metadata;
import n53.q1;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0087 J\b\u0010\r\u001a\u00020\u0004H\u0007\u00a8\u0006\u000e"}, d2 = {"Lurgen/ur_54A4/UR_308F;", "", "()V", "UR_BF67", "Lcom/tencent/unit_rc/BaseObjectDef;", "feed", "", "channel", "commentScene", "", "requestScene", "fromSessionId", "", "UR_C", "aff_biz_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class UR_308F {
    public static final UR_308F INSTANCE = new UR_308F();

    private UR_308F() {
    }

    public static final native BaseObjectDef UR_BF67(byte[] feed, byte[] channel, int commentScene, int requestScene, String fromSessionId);

    public static final BaseObjectDef UR_C() {
        return new q1();
    }
}
