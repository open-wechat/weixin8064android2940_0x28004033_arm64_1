package j43;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f276656d;

    /* renamed from: e, reason: collision with root package name */
    public final int f276657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k0 f276658f;

    public c0(k0 k0Var, String str, int i16) {
        this.f276658f = k0Var;
        this.f276656d = str;
        this.f276657e = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnImageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zF = n8.b().F();
        k0 k0Var = this.f276658f;
        if (!zF) {
            u7.k(k0Var.f276712t, null);
            ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnImageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String str = h43.f0.a() + this.f276656d;
        if (str == null || str.equals("") || !w6.k(str)) {
            ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnImageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("key_compress_type", this.f276657e);
        intent.putExtra("key_favorite", false);
        intent.putExtra("key_image_path", str);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.x(k0Var.f276712t, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnImageClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
