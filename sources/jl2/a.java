package jl2;

import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.b0;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f280866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f280867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f280868f;

    public a(b bVar, c cVar, int i16) {
        this.f280866d = bVar;
        this.f280867e = cVar;
        this.f280868f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/tools/DebugDialog$RvAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f280866d;
        DialogInterface.OnClickListener onClickListener = bVar.f280870e;
        if (onClickListener == null) {
            c cVar = this.f280867e;
            TextView textView = cVar.f280872d;
            CharSequence text = textView != null ? textView.getText() : null;
            if (text == null) {
                text = "";
            }
            b0.e(text);
            co.a.makeText(cVar.itemView.getContext(), "copy done", 0).show();
        } else {
            onClickListener.onClick(bVar.f280871f, this.f280868f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/tools/DebugDialog$RvAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
