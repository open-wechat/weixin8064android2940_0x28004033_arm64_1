package f74;

import com.tencent.pigeon.ting.TingCommonEvent;
import java.util.LinkedHashMap;

/* loaded from: classes9.dex */
public final class e4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e4 f226663d = new e4();

    public e4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Integer.valueOf(TingCommonEvent.CATEGORY_LIKE_STATUS_CHANGE.ordinal()), 1);
        linkedHashMap.put(Integer.valueOf(TingCommonEvent.CATEGORY_INFO_EDITED.ordinal()), 2);
        linkedHashMap.put(Integer.valueOf(TingCommonEvent.CATEGORY_PUBLIC_STATUS_CHANGE.ordinal()), 3);
        linkedHashMap.put(Integer.valueOf(TingCommonEvent.CATEGORY_DELETED.ordinal()), 4);
        linkedHashMap.put(Integer.valueOf(TingCommonEvent.CATEGORY_RELOAD.ordinal()), 5);
        return linkedHashMap;
    }
}
