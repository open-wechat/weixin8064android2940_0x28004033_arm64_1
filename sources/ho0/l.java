package ho0;

import com.tencent.maas.moviecomposing.segments.CaptionItem;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f263555a;

    /* renamed from: b, reason: collision with root package name */
    public final CaptionItem f263556b;

    public l(ByteBuffer pcmData, CaptionItem captionItem) {
        kotlin.jvm.internal.o.g(pcmData, "pcmData");
        kotlin.jvm.internal.o.g(captionItem, "captionItem");
        this.f263555a = pcmData;
        this.f263556b = captionItem;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(this.f263555a, lVar.f263555a) && kotlin.jvm.internal.o.b(this.f263556b, lVar.f263556b);
    }

    public int hashCode() {
        return (this.f263555a.hashCode() * 31) + this.f263556b.hashCode();
    }

    public String toString() {
        return "CaptionItemWithPCM(pcmData=" + this.f263555a + ", captionItem=" + this.f263556b + ')';
    }
}
