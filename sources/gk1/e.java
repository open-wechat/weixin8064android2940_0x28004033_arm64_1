package gk1;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f247856d = new e();

    /* renamed from: a, reason: collision with root package name */
    public long f247857a;

    /* renamed from: b, reason: collision with root package name */
    public LinkedList f247858b;

    /* renamed from: c, reason: collision with root package name */
    public final int f247859c = hashCode();

    public final boolean a(int i16) {
        String strS = r4.H(rg0.m.i() + "_personal_center_draft_mmkv_name").s(i16 == 1 ? "article_draft_key" : "picture_draft_key");
        if (strS != null) {
            if (!(strS.length() == 0)) {
                return true;
            }
        }
        return false;
    }
}
