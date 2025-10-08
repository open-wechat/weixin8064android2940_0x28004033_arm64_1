package ef2;

import android.content.res.Resources;
import android.util.Size;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final Size a(Resources resource, e type) {
        o.g(resource, "resource");
        o.g(type, "type");
        int iOrdinal = type.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? (iOrdinal == 3 || iOrdinal == 4) ? new Size(resource.getDimensionPixelOffset(R.dimen.f37315zo), resource.getDimensionPixelOffset(R.dimen.f37314zn)) : new Size(resource.getDimensionPixelOffset(R.dimen.f37317zq), resource.getDimensionPixelOffset(R.dimen.f37316zp)) : new Size(resource.getDimensionPixelOffset(R.dimen.f37318zr), resource.getDimensionPixelOffset(R.dimen.f37318zr)) : new Size(resource.getDimensionPixelOffset(R.dimen.f37313zm), resource.getDimensionPixelOffset(R.dimen.f37312zl));
    }
}
