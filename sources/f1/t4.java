package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class t4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final t4 f225310d = new t4();

    public t4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List restored = (List) obj;
        kotlin.jvm.internal.o.g(restored, "restored");
        return new u4(((Boolean) restored.get(1)).booleanValue() ? x0.y1.Vertical : x0.y1.Horizontal, ((Float) restored.get(0)).floatValue());
    }
}
