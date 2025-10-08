package o55;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import tw4.n4;

/* loaded from: classes4.dex */
public class h implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n4 f316714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f316715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f316716f;

    public h(r rVar, n4 n4Var, View view) {
        this.f316716f = rVar;
        this.f316714d = n4Var;
        this.f316715e = view;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/menu/MMPopupMenu$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kk.e("MicroMsg.MMPopupMenu", "registerForPopupMenu normal view long click", new Object[0]);
        r rVar = this.f316716f;
        rVar.f316752z.clear();
        rVar.f316735f = view;
        this.f316714d.a(rVar.f316752z, view, null);
        int[] iArr = new int[2];
        this.f316715e.getLocationInWindow(iArr);
        int width = iArr[0] + ((int) (r2.getWidth() / 2.0f));
        int i16 = iArr[1];
        if (width == 0 && i16 == 0) {
            rVar.m();
        } else {
            rVar.n(width, i16);
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/menu/MMPopupMenu$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
