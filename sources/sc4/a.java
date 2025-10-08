package sc4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f354773a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final List f354774b = Collections.synchronizedList(new ArrayList());

    public final synchronized void a(String str) {
        m2.j("MicroMsg.RemuxBackgroundManager", "removeRunningWorkInList >> " + str, null);
        if (str != null) {
            f354774b.remove(str);
        }
    }
}
