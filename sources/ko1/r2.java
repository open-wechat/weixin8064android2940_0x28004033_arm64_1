package ko1;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanChattingChooseConvUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r2 extends androidx.recyclerview.widget.h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f292404d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f292405e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f292406f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f292407g;

    /* renamed from: h, reason: collision with root package name */
    public final View f292408h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CleanChattingChooseConvUI f292409i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(CleanChattingChooseConvUI cleanChattingChooseConvUI, View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f292409i = cleanChattingChooseConvUI;
        View viewFindViewById = root.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f292404d = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.odf);
        kotlin.jvm.internal.o.d(viewFindViewById2);
        TextView textView = (TextView) viewFindViewById2;
        textView.setTextSize(0, is4.a.h(cleanChattingChooseConvUI, R.dimen.f36708ia));
        this.f292405e = textView;
        View viewFindViewById3 = root.findViewById(R.id.cut);
        kotlin.jvm.internal.o.d(viewFindViewById3);
        TextView textView2 = (TextView) viewFindViewById3;
        textView2.setTextSize(0, is4.a.h(cleanChattingChooseConvUI, R.dimen.f36665h2));
        this.f292406f = textView2;
        View viewFindViewById4 = root.findViewById(R.id.otg);
        kotlin.jvm.internal.o.d(viewFindViewById4);
        TextView textView3 = (TextView) viewFindViewById4;
        textView3.setTextSize(0, is4.a.h(cleanChattingChooseConvUI, R.dimen.f36742ja));
        this.f292407g = textView3;
        View viewFindViewById5 = root.findViewById(R.id.ofy);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f292408h = viewFindViewById5;
        root.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        oh5.l lVar = tag instanceof oh5.l ? (oh5.l) tag : null;
        if (lVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Object obj = lVar.f319907d;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Object obj2 = lVar.f319908e;
        Long l16 = obj2 instanceof Long ? (Long) obj2 : null;
        if (l16 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        long jLongValue = l16.longValue();
        CleanChattingChooseConvUI cleanChattingChooseConvUI = this.f292409i;
        Intent intentPutExtra = new Intent().setClassName(this.f292409i, "com.tencent.mm.ui.chatting.ChattingUI").putExtra("msg_local_id", jLongValue).putExtra("finish_direct", true).putExtra("show_search_chat_content_result", true).putExtra("need_hight_item", true).putExtra("Chat_User", str);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intentPutExtra);
        Collections.reverse(arrayList2);
        ie0.a.d(cleanChattingChooseConvUI, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        cleanChattingChooseConvUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(cleanChattingChooseConvUI, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanChattingChooseConvUI$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
