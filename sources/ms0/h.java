package ms0;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f306487a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f306488b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f306489c;

    /* renamed from: d, reason: collision with root package name */
    public final List f306490d;

    public h(String templateId, boolean z16, Integer num, List behaviorIndex, int i16, kotlin.jvm.internal.i iVar) {
        templateId = (i16 & 1) != 0 ? "" : templateId;
        z16 = (i16 & 2) != 0 ? false : z16;
        num = (i16 & 4) != 0 ? null : num;
        behaviorIndex = (i16 & 8) != 0 ? new ArrayList() : behaviorIndex;
        o.g(templateId, "templateId");
        o.g(behaviorIndex, "behaviorIndex");
        this.f306487a = templateId;
        this.f306488b = z16;
        this.f306489c = num;
        this.f306490d = behaviorIndex;
    }
}
