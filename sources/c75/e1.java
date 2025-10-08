package c75;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class e1 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerAdapter f20343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20344e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f20345f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f20346g;

    public e1(WxRecyclerAdapter wxRecyclerAdapter, int i16, View view, c cVar) {
        this.f20343d = wxRecyclerAdapter;
        this.f20344e = i16;
        this.f20345f = view;
        this.f20346g = cVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zF;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        WxRecyclerAdapter wxRecyclerAdapter = this.f20343d;
        h3 h3VarL0 = wxRecyclerAdapter.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : this.f20344e;
        u uVar = wxRecyclerAdapter.A;
        if (uVar != null) {
            kotlin.jvm.internal.o.d(motionEvent);
            zF = uVar.F(this.f20345f, motionEvent, this.f20346g, adapterPosition);
        } else {
            zF = false;
        }
        ie0.a.i(zF, this, "com/tencent/mm/view/recyclerview/WxRecyclerAdapter$bindViewListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zF;
    }
}
