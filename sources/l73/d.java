package l73;

import com.tencent.mm.sdk.platformtools.a4;
import com.tencent.mm.sdk.platformtools.z3;

/* loaded from: classes7.dex */
public final class d extends z3 {

    /* renamed from: b, reason: collision with root package name */
    public final String f296393b;

    /* renamed from: c, reason: collision with root package name */
    public final ln4.a f296394c;

    /* renamed from: d, reason: collision with root package name */
    public final String f296395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a4 type, String talker, ln4.a aVar, String modifyFrom) {
        super(type, "");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(talker, "talker");
        kotlin.jvm.internal.o.g(modifyFrom, "modifyFrom");
        this.f296393b = talker;
        this.f296394c = aVar;
        this.f296395d = modifyFrom;
    }

    public String toString() {
        return "DraftChangeEvent(type=" + this.f182643a + ", talker='" + this.f296393b + "', newDraftInfo=" + this.f296394c + ", modifyFrom='" + this.f296395d + "')";
    }
}
