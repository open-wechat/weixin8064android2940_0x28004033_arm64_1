package h52;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class b implements o4 {

    /* renamed from: d */
    public final /* synthetic */ i f259117d;

    public b(i iVar) {
        this.f259117d = iVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        i iVar = this.f259117d;
        g4Var.g(2, iVar.f259125a.getString(R.string.i89), R.raw.icons_outlined_download);
        if (iVar.f259132h || ((Boolean) iVar.f259129e.invoke()).booleanValue()) {
            g4Var.g(4, iVar.f259125a.getString(R.string.b2f), R.raw.icons_outlined_translate);
        }
        if (((Boolean) iVar.f259130f.invoke()).booleanValue()) {
            g4Var.g(12, iVar.f259125a.getString(R.string.b2c), R.raw.icons_outlined_ocr);
        }
    }
}
