package qb2;

import com.tencent.rtmp.TXLiveConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.a55;
import wq4.z45;

/* loaded from: classes.dex */
public final class da {

    /* renamed from: a, reason: collision with root package name */
    public static final da f334269a = new da();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f334270b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f334271c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(TXLiveConstants.PLAY_ERR_NET_DISCONNECT));
        hashSet.add(-2304);
        hashSet.add(Integer.valueOf(TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL));
        hashSet.add(Integer.valueOf(TXLiveConstants.PLAY_WARNING_RECONNECT));
        f334270b = hashSet;
        f334271c = new HashMap();
    }

    public final String a(z45 z45Var) {
        kotlin.jvm.internal.o.g(z45Var, "<this>");
        StringBuilder sb6 = new StringBuilder("tagInfo = \n");
        LinkedList items = z45Var.f415734d;
        kotlin.jvm.internal.o.f(items, "items");
        int i16 = 0;
        for (Object obj : items) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            a55 a55Var = (a55) obj;
            sb6.append("[ tagItem index: " + a55Var.f394473d + " block: " + a55Var.f394474e + " ] \n");
            i16 = i17;
        }
        sb6.append("cacheBuffer: " + z45Var.f415735e);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
