package ss0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f358584a = new m();

    /* renamed from: b, reason: collision with root package name */
    public static final List f358585b = Collections.synchronizedList(new ArrayList());

    public final synchronized void a(String str) {
        m2.j("MicroMsg.TemplateBackgroundWorkManager", "removeRunningWorkInList >> " + str, null);
        if (str != null) {
            f358585b.remove(str);
        }
    }
}
