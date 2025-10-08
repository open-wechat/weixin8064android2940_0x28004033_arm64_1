package ou1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f322484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zv4 f322485e;

    public e(g gVar, zv4 zv4Var) {
        this.f322484d = gVar;
        this.f322485e = zv4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog$updateDesignerRelativeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f322484d;
        nu1.a.b(gVar.f322489e, 4, gVar.f322507z, gVar.A, gVar.f322492h);
        ju1.a aVar = new ju1.a();
        zv4 zv4Var = this.f322485e;
        aVar.f383014f = x8.q1(Integer.valueOf(zv4Var.f416409d));
        String str = zv4Var.f416410e;
        if (str == null) {
            str = "";
        }
        aVar.f383017i = str;
        String str2 = zv4Var.f416411f;
        if (str2 == null) {
            str2 = "";
        }
        aVar.f383018j = str2;
        String str3 = zv4Var.f416412g;
        if (str3 == null) {
            str3 = "";
        }
        aVar.f383019k = str3;
        String str4 = zv4Var.f416415m;
        if (str4 == null) {
            str4 = "";
        }
        aVar.f383020l = str4;
        String str5 = zv4Var.f416414i;
        aVar.f383021m = str5 != null ? str5 : "";
        aVar.f383022n = true;
        aVar.f383170a = 67;
        ju1.d.f284299a.a(gVar.f322488d, aVar);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog$updateDesignerRelativeInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
