package ap2;

import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f8536d;

    /* renamed from: e */
    public final /* synthetic */ int f8537e;

    /* renamed from: f */
    public final /* synthetic */ EditText f8538f;

    /* renamed from: g */
    public final /* synthetic */ View f8539g;

    public k(w wVar, int i16, EditText editText, View view) {
        this.f8536d = wVar;
        this.f8537e = i16;
        this.f8538f = editText;
        this.f8539g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$VoteEditViewHolder$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f8536d;
        List list = wVar.f8566e;
        int i16 = this.f8537e;
        if (((r) list.get(i16)).f8558c == 2) {
            Map map = wVar.f8577s;
            View view2 = this.f8539g;
            TextWatcher textWatcher = (TextWatcher) ((HashMap) map).get(Integer.valueOf(view2.hashCode()));
            EditText editText = this.f8538f;
            editText.removeTextChangedListener(textWatcher);
            ((HashMap) wVar.f8577s).remove(Integer.valueOf(view2.hashCode()));
            editText.setText("");
            wVar.notifyItemRemoved(i16);
            wVar.f8566e.remove(i16);
            wVar.notifyItemRangeChanged(i16, wVar.f8566e.size() - i16);
            wVar.v();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/adapter/FinderLiveAnchorVoteAdapter$VoteEditViewHolder$_onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
