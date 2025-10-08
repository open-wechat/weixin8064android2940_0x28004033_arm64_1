package eb3;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class w extends o9.i {

    /* renamed from: n, reason: collision with root package name */
    public final String f220139n;

    /* renamed from: o, reason: collision with root package name */
    public final List f220140o;

    /* renamed from: p, reason: collision with root package name */
    public final di5.p f220141p;

    /* renamed from: q, reason: collision with root package name */
    public final di5.l f220142q;

    /* renamed from: r, reason: collision with root package name */
    public String f220143r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f220144s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, String str, List pagInfoList, di5.p onPreview, di5.l onSelected) {
        super(context, 0);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pagInfoList, "pagInfoList");
        kotlin.jvm.internal.o.g(onPreview, "onPreview");
        kotlin.jvm.internal.o.g(onSelected, "onSelected");
        this.f220139n = str;
        this.f220140o = pagInfoList;
        this.f220141p = onPreview;
        this.f220142q = onSelected;
        this.f220143r = str;
        this.f220144s = oh5.h.a(new v(this));
        setContentView(R.layout.c4u);
    }

    @Override // o9.i, androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.d_4);
        kotlin.jvm.internal.o.d(viewFindViewById);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.setAdapter(new q(this));
        setOnCancelListener(new r(this));
        View viewFindViewById2 = findViewById(R.id.bz6);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        viewFindViewById2.setOnClickListener(new s(this));
        View viewFindViewById3 = findViewById(R.id.c_3);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        viewFindViewById3.setOnClickListener(new t(this));
        oh5.g gVar = this.f220144s;
        View view = (View) ((oh5.n) gVar).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((View) ((oh5.n) gVar).getValue()).setOnClickListener(new u(this));
    }

    public final void x(boolean z16) {
        View view = (View) ((oh5.n) this.f220144s).getValue();
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog", "setShowReplay", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog", "setShowReplay", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
