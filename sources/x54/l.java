package x54;

import bv4.n0;
import iw1.c0;
import iw1.e0;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import kotlin.jvm.internal.o;
import s44.r1;

/* loaded from: classes7.dex */
public final class l implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final l f420896d = new l();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        b64.f fVar = (b64.f) obj;
        b64.f fVar2 = (b64.f) obj2;
        float f16 = fVar != null ? fVar.field_contentScore : 0.0f;
        float f17 = fVar2 != null ? fVar2.field_contentScore : 0.0f;
        int i16 = fVar != null ? fVar.field_CreateTime : 0;
        int i17 = fVar2 != null ? fVar2.field_CreateTime : 0;
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        if (((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_text_state_square_sort_rule, true)) {
            return f16 == f17 ? o.i(i17, i16) : Float.compare(f17, f16);
        }
        return o.i(i17, i16);
    }
}
